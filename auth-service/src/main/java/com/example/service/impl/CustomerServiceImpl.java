package com.example.service.impl;

import com.example.dto.request_dto.RegisterCustomerRequestDTO;
import com.example.dto.request_dto.UpdateCustomerProfileRequestDTO;
import com.example.dto.response_dto.RegisterCustomerResponseDTO;
import com.example.dto.response_dto.UpdateCustomerProfileResponseDTO;
import com.example.entity.Customer;
import com.example.entity.UserPrincipal;
import com.example.enums.Role;
import com.example.handlers.exceptions.CustomerNotFoundException;
import com.example.handlers.exceptions.UserHasAccountException;
import com.example.handlers.exceptions.UserNotFoundException;
import com.example.mapper.CustomerMapper;
import com.example.repository.CustomerRepository;
import com.example.service.AuthenticationService;
import com.example.service.CustomerService;
import com.example.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    private final UserService userService;
    private final AuthenticationService authenticationService;


    @Override
    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public RegisterCustomerResponseDTO create(RegisterCustomerRequestDTO registerCustomerRequestDTO) {

        if (!authenticationService.existsUserByEmail(registerCustomerRequestDTO.getUser().getEmail())) {
            var plainPassword = authenticationService.generatePassword();
            var password = authenticationService.encode(plainPassword);

            registerCustomerRequestDTO.getUser().setPassword(password);
            RegisterCustomerResponseDTO responseDTO = registerCustomer(registerCustomerRequestDTO);
            responseDTO.getResponse().setPassword(plainPassword);
            return responseDTO;
        }
        throw new UserHasAccountException("Oppps, you are in the wrong place, request to authenticate");
    }

    @Transactional
    public RegisterCustomerResponseDTO registerCustomer(RegisterCustomerRequestDTO registerCustomerRequestDTO) {
        var customer = customerMapper.toCustomer(registerCustomerRequestDTO);
        customer.getUser().setRole(Role.CUSTOMER);
        var save = customerRepository.save(customer);
        return customerMapper.toResponseDTO(save);
    }

    @Override
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public UpdateCustomerProfileResponseDTO updateCustomerProfile(
            UpdateCustomerProfileRequestDTO request,
            Authentication authentication) {

        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();


        if (customerRepository.existsCustomerByUser_Username(userPrincipal.getUsername())) {

            Integer out = customerRepository.updateCustomerInfo(
                    request.getPhoneNumber(),
                    request.getAddress(),
                    request.getDateOfBirth(),
                    userPrincipal.getUsername()
            );

            userService.updateUserProfile(
                    request.getFirstName(),
                    request.getLastName(),
                    userPrincipal.getUsername());

            if (out != 0) {
                Customer saved = customerRepository.findCustomerByUser_Username(userPrincipal.getUsername());
                return customerMapper.toUpdateCustomerResponseDTO(saved);
            }
        }

        throw new UserNotFoundException("Customer not found");
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void removeCustomer(UUID customerId, HttpServletRequest request) {
        if (customerRepository.existsById(customerId)) {
//            authenticationService.removeToken(request);
            customerRepository.deleteById(customerId);
            return;
        }
        throw new CustomerNotFoundException("Customer not found");
    }


}
