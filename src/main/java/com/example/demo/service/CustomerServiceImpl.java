package com.example.demo.service;

import com.example.demo.model.Customer;

import java.util.ArrayList;
import java.util.List;

public class CustomerServiceImpl implements CustomerService {

    @Override
    public List<Customer> getAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        // Mock data đúng theo yêu cầu từ hình ảnh
        customers.add(new Customer("Mai Văn Hoàn", "1983-08-20", "Hà Nội", "assets/images/hoan.jpg"));
        customers.add(new Customer("Nguyễn Văn Nam", "1983-08-21", "Bắc Giang", "assets/images/nam.jpg"));
        customers.add(new Customer("Nguyễn Thái Hòa", "1983-08-22", "Nam Định", "assets/images/hoa.jpg"));
        customers.add(new Customer("Trần Đăng Khoa", "1983-08-17", "Hà Tây", "assets/images/khoa.jpg"));
        customers.add(new Customer("Nguyễn Đình Thi", "1983-08-19", "Hà Nội", "assets/images/thi.jpg"));
        return customers;
    }
}
