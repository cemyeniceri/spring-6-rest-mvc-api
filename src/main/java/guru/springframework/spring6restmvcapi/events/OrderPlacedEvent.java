package guru.springframework.spring6restmvcapi.events;

import guru.springframework.spring6restmvcapi.models.BeerOrderDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderPlacedEvent {
    private BeerOrderDTO beerOrderDTO;
}
