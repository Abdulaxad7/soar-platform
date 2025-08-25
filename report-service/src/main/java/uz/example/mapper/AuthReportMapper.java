package uz.example.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import uz.example.dto.UserEventDTO;
import uz.example.entity.AuthReport;

@Mapper(componentModel = "spring")
public interface AuthReportMapper {

    @Mappings({
            @Mapping(ignore = true, target = "id"),
            @Mapping(source = "id", target = "authId"),
            @Mapping(source = "address", target = "address"),
            @Mapping(source = "userId", target = "userId"),
            @Mapping(source = "phoneNumber", target = "phoneNumber"),
            @Mapping(source = "dateOfBirth", target = "dateOfBirth"),
            @Mapping(source = "eventType", target = "eventType")

    })
    AuthReport toAuthReport(UserEventDTO userEventDTO);
}
