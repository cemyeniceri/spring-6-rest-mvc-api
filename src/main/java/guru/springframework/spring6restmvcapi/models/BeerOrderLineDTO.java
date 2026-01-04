package guru.springframework.spring6restmvcapi.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.util.UUID;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BeerOrderLineDTO {

    private UUID id;

    private Long version;

    private Timestamp createDate;

    private Timestamp updateDate;

    private Integer orderQuantity;

    private Integer quantityAllocated;

    private BeerOrderLineStatus orderLineStatus;

    private BeerDTO beer;
}
