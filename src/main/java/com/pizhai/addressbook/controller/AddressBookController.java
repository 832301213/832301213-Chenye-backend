package com.pizhai.addressbook.controller;

import com.pizhai.addressbook.po.AddressBook;
import com.pizhai.addressbook.service.AddressBookService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("addressbook")
@RestController
@RequiredArgsConstructor
@Slf4j
public class AddressBookController {

    private final AddressBookService addressBookService;

    @GetMapping
    public ResponseEntity<List<AddressBook>> list() {
        List<AddressBook> addressBooks = addressBookService.list();
        return ResponseEntity.ok(addressBooks);
    }

    @PostMapping
    public ResponseEntity<AddressBook> add(@RequestBody AddressBook addressBook) {
        addressBookService.add(addressBook);
        return ResponseEntity.ok(addressBook);
    }

    @PutMapping
    public ResponseEntity<AddressBook> update(@RequestBody AddressBook addressBook) {
        if (addressBook.getId() == null) {
            return ResponseEntity.badRequest().build();
        }
        addressBookService.updateAddressBook(addressBook);
        return ResponseEntity.ok(addressBook);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        addressBookService.removeById(id);
        return ResponseEntity.ok().build();
    }
}
