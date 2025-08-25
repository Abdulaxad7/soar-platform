package uz.example.mapper;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import uz.example.dto.OrderReportEvent;
import uz.example.entity.OrderReport;

@Mapper(componentModel = "spring")
public interface OrderReportMapper {

    @Mappings({
        @Mapping(source = "orderId", target = "orderId"),
            @Mapping(source = "username", target = "username"),
            @Mapping(source = "paymentMethod", target = "paymentMethod"),
            @Mapping(source = "orderDate", target = "orderDate"),
            @Mapping(source = "location", target = "location"),
            @Mapping(source = "orderStatus", target = "orderStatus")
    })
    OrderReport toOrderReport(OrderReportEvent orderReportEvent);

}
