package com.example.mapper;


import com.example.dto.request_dto.RegisterCustomerRequestDTO;
import com.example.dto.response_dto.RegisterCustomerResponseDTO;
import com.example.dto.response_dto.UpdateCustomerProfileResponseDTO;
import com.example.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    CustomerMapper INSTANCE = Mappers.getMapper(CustomerMapper.class);

    @Named("toCustomer")
    @Mappings({
            @Mapping(source = "phoneNumber", target = "phoneNumber"),
            @Mapping(source = "address", target = "address"),
            @Mapping(source = "dateOfBirth", target = "dateOfBirth"),
            @Mapping(source = "user.firstName", target = "user.firstName"),
            @Mapping(source = "user.lastName", target = "user.lastName"),
            @Mapping(source = "user.email", target = "user.email"),
    })
    Customer toCustomer(RegisterCustomerRequestDTO request);

    @Named("toResponseDTO")
    @Mappings({
            @Mapping(source = "id", target = "customerId"),
            @Mapping(source = "phoneNumber", target = "phoneNumber"),
            @Mapping(source = "address", target = "address"),
            @Mapping(source = "dateOfBirth", target = "dateOfBirth"),
            @Mapping(source = "user.id", target = "response.userId"),
            @Mapping(source = "user.username", target = "response.username"),
            @Mapping(source = "user.email", target = "response.email"),
            @Mapping(source = "user.firstName", target = "response.firstName"),
            @Mapping(source = "user.lastName", target = "response.lastName"),
    })
    RegisterCustomerResponseDTO toResponseDTO(Customer customer);


    @Named("toUpdateCustomerResponseDTO")
    @Mappings({
            @Mapping(source = "phoneNumber", target = "phoneNumber"),
            @Mapping(source = "dateOfBirth", target = "dateOfBirth"),
            @Mapping(source = "address", target = "address"),
            @Mapping(source = "user.id", target = "user.userId"),
            @Mapping(source = "user.firstName", target = "user.firstName"),
            @Mapping(source = "user.lastName", target = "user.lastName"),
            @Mapping(source = "user.username", target = "user.username"),
            @Mapping(source = "user.email", target = "user.email")
    })
    UpdateCustomerProfileResponseDTO toUpdateCustomerResponseDTO(Customer saved);
}
