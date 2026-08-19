package com.aks.ecomm.address;

public interface AddressService {

    Iterable<Address> getAllAddresses();

    Address getAddressById(long id);

    Address createAddress(Address address);

    Address updateAddress(long id, Address address);

    Address deleteAddress(long id);
}
