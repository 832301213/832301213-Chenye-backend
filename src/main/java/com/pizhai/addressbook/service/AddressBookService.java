package com.pizhai.addressbook.service;

import com.pizhai.addressbook.po.AddressBook;
import com.baomidou.mybatisplus.extension.service.IService;

public interface AddressBookService extends IService<AddressBook> {

    void add(AddressBook addressBook);

    void updateAddressBook(AddressBook addressBook);
}
