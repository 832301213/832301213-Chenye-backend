package com.pizhai.addressbook.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pizhai.addressbook.mapper.AddressBookMapper;
import com.pizhai.addressbook.po.AddressBook;
import com.pizhai.addressbook.service.AddressBookService;

@Service
public class AddressBookServiceImpl extends ServiceImpl<AddressBookMapper, AddressBook> implements AddressBookService {

    @Override
    public void add(AddressBook addressBook) {

        if (exists(new LambdaQueryWrapper<AddressBook>()
                .eq(AddressBook::getPhone, addressBook.getPhone()))) {
            throw new IllegalArgumentException("Phone number already exists");
        }
        save(addressBook);
    }

    @Override
    public void updateAddressBook(AddressBook addressBook) {
        if (!exists(new LambdaQueryWrapper<AddressBook>()
                .eq(AddressBook::getId, addressBook.getId()))) {
            throw new IllegalArgumentException("Address book does not exist");
        }
        if (exists(new LambdaQueryWrapper<AddressBook>()
                .ne(AddressBook::getId, addressBook.getId())
                .eq(AddressBook::getPhone, addressBook.getPhone()))) {
            throw new IllegalArgumentException("Phone number already exists");
        }
        updateById(addressBook);
    }
}
