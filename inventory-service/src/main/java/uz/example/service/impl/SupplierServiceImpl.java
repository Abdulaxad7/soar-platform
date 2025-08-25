package uz.example.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.example.entity.Supplier;
import uz.example.repository.SupplierRepository;
import uz.example.service.SupplierService;

@Service
@RequiredArgsConstructor
public class SupplierServiceImpl implements SupplierService {

    private final SupplierRepository supplierRepository;

    @Override
    @Transactional
    public Supplier findSupplierByUsername(String username) {
        return supplierRepository.findByUsername(username)
                .orElseGet(() -> {
                    Supplier newSupplier = Supplier.builder()
                            .username(username)
                            .build();
                    return supplierRepository.save(newSupplier);
                });
    }
}
