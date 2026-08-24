package com.aks.ecomm.api;

import com.aks.ecomm.address.Address;
import com.aks.ecomm.address.AddressService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AddressController {

    private final AddressService addressService;

    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    @GetMapping("/api/public/address")
    public Iterable<Address> getAddresses() {
        return addressService.getAllAddresses();
    }

    @GetMapping("/api/public/address/{id}")
    public Address getAddress(@PathVariable long id) {
        return addressService.getAddressById(id);
    }

    @PostMapping("/api/admin/address")
    public Address createAddress(@Valid @RequestBody Address address) {
        return addressService.createAddress(address);
    }

    @PutMapping("/api/admin/address/{id}")
    public Address updateAddress(@PathVariable long id, @Valid @RequestBody Address address) {
        return addressService.updateAddress(id, address);
    }

    @DeleteMapping("/api/admin/address/{id}")
    public Address deleteAddress(@PathVariable long id) {
        return addressService.deleteAddress(id);
    }
}
