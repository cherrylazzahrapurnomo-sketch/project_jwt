
package com.group5.controller;

import com.group5.entity.Address;
import com.group5.repository.AddressRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/addresses")
@CrossOrigin
public class AddressController {

    private final AddressRepository addressRepository;

    public AddressController(AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
    }

    // GET: Menampilkan semua alamat
    @GetMapping
    public List<Address> getAllAddresses() {
        return addressRepository.findAll();
    }

    // GET BY ID: Menampilkan alamat berdasarkan ID
    @GetMapping("/{id}")
    public ResponseEntity<Address> getAddressById(@PathVariable Integer id) {
        return addressRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Menambahkan alamat baru
    @PostMapping
    public Address createAddress(@RequestBody Address address) {
        address.setId(null);
        return addressRepository.save(address);
    }

    // PUT: Mengubah data alamat
    @PutMapping("/{id}")
    public ResponseEntity<Address> updateAddress(
            @PathVariable Integer id,
            @RequestBody Address request) {

        return addressRepository.findById(id).map(address -> {
            address.setUserId(request.getUserId());
            address.setRecipientName(request.getRecipientName());
            address.setPhone(request.getPhone());
            address.setFullAddress(request.getFullAddress());
            address.setCity(request.getCity());
            address.setNotes(request.getNotes());

            return ResponseEntity.ok(addressRepository.save(address));
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE: Menghapus alamat
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAddress(@PathVariable Integer id) {
        if (!addressRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        addressRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
