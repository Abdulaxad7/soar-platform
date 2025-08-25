package uz.example.service;

import uz.example.entity.Supplier;

public interface SupplierService {
    Supplier findSupplierByUsername(String username);
}
