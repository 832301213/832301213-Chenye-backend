package com.pizhai.addressbook.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pizhai.addressbook.po.AddressBook;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AddressBookMapper extends BaseMapper<AddressBook> {
}