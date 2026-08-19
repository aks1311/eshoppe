package com.aks.ecomm.address;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.aks.ecomm.ResourceNotFoundException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class AddressServiceImplTest {

    @Mock
    private AddressRepository addressRepository;

    @InjectMocks
    private AddressServiceImpl addressService;

    private Address address;

    @BeforeEach
    void setUp() {
        address = new Address();
        address.setId(1L);
        address.setStreet("123 Main St");
        address.setCity("Springfield");
        address.setState("IL");
        address.setZipCode("62701");
    }

    @Test
    void shouldGetAllAddresses() {
        Address address2 = new Address();
        address2.setId(2L);
        address2.setStreet("456 Oak Ave");
        address2.setCity("Portland");
        address2.setState("OR");
        address2.setZipCode("97201");

        when(addressRepository.findAll()).thenReturn(List.of(address, address2));

        Iterable<Address> result = addressService.getAllAddresses();

        assertNotNull(result);
        assertEquals(2, ((List<?>) result).size());
        verify(addressRepository, times(1)).findAll();
    }

    @Test
    void shouldReturnEmptyListWhenNoAddressesExist() {
        when(addressRepository.findAll()).thenReturn(List.of());

        Iterable<Address> result = addressService.getAllAddresses();

        assertNotNull(result);
        assertTrue(((List<?>) result).isEmpty());
        verify(addressRepository, times(1)).findAll();
    }

    @Test
    void shouldGetAddressById() {
        when(addressRepository.findById(1L)).thenReturn(Optional.of(address));

        Address result = addressService.getAddressById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("123 Main St", result.getStreet());
        assertEquals("Springfield", result.getCity());
        assertEquals("IL", result.getState());
        assertEquals("62701", result.getZipCode());
        verify(addressRepository, times(1)).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenAddressNotFoundById() {
        when(addressRepository.findById(99L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> addressService.getAddressById(99L));

        assertEquals("Address not found with id 99", exception.getMessage());
        verify(addressRepository, times(1)).findById(99L);
    }

    @Test
    void shouldCreateAddress() {
        Address newAddress = new Address();
        newAddress.setStreet("789 Pine Rd");
        newAddress.setCity("Seattle");
        newAddress.setState("WA");
        newAddress.setZipCode("98101");

        Address savedAddress = new Address();
        savedAddress.setId(3L);
        savedAddress.setStreet("789 Pine Rd");
        savedAddress.setCity("Seattle");
        savedAddress.setState("WA");
        savedAddress.setZipCode("98101");

        when(addressRepository.save(any(Address.class))).thenReturn(savedAddress);

        Address result = addressService.createAddress(newAddress);

        assertNotNull(result);
        assertEquals(3L, result.getId());
        assertEquals("789 Pine Rd", result.getStreet());
        verify(addressRepository, times(1)).save(newAddress);
    }

    @Test
    void shouldUpdateAddress() {
        Address updatedAddress = new Address();
        updatedAddress.setStreet("321 Elm St");
        updatedAddress.setCity("Chicago");
        updatedAddress.setState("IL");
        updatedAddress.setZipCode("60601");

        Address savedAddress = new Address();
        savedAddress.setId(1L);
        savedAddress.setStreet("321 Elm St");
        savedAddress.setCity("Chicago");
        savedAddress.setState("IL");
        savedAddress.setZipCode("60601");

        when(addressRepository.save(any(Address.class))).thenReturn(savedAddress);

        Address result = addressService.updateAddress(1L, updatedAddress);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("321 Elm St", result.getStreet());
        verify(addressRepository, times(1)).save(updatedAddress);
    }

    @Test
    void shouldDeleteAddress() {
        when(addressRepository.findById(1L)).thenReturn(Optional.of(address));

        Address result = addressService.deleteAddress(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("123 Main St", result.getStreet());
        verify(addressRepository, times(1)).findById(1L);
        verify(addressRepository, times(1)).deleteById(1L);
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistentAddress() {
        when(addressRepository.findById(99L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> addressService.deleteAddress(99L));

        assertEquals("No address found with this id 99", exception.getMessage());
        verify(addressRepository, times(1)).findById(99L);
        verify(addressRepository, never()).deleteById(anyLong());
    }
}
