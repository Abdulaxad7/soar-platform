package uz.example.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import uz.example.dto.ProductReportEvent;
import uz.example.entity.ProductReport;

@Mapper(componentModel = "spring")
public interface ProductReportMapper {

    @Mappings({
            @Mapping(source = "eventId", target = "eventId"),
            @Mapping(source = "productId", target = "productId"),
            @Mapping(source = "orderId", target = "orderId"),
            @Mapping(source = "eventType", target = "eventType"),
            @Mapping(source = "quantityChange", target = "quantityChange"),
            @Mapping(source = "timestamp", target = "timestamp")

    })
    ProductReport toProductReport(ProductReportEvent productReportEvent);
}
