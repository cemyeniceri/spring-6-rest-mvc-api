package guru.springframework.spring6restmvcapi.events;

import guru.springframework.spring6restmvcapi.models.BeerOrderLineDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DrinkPreparedEvent {
    private BeerOrderLineDTO beerOrderLine;
}
