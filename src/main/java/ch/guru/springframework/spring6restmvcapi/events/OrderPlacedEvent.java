package ch.guru.springframework.spring6restmvcapi.events;

import ch.guru.springframework.spring6restmvcapi.dto.BeerOrderDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Legacy {@code order.placed} event payload.
 *
 * @deprecated Use
 * {@link ch.guru.springframework.spring6restmvcapi.events.cloudevents.OrderPlacedCloudEvent}
 * with CloudEvents binary mode instead.
 */
@Deprecated(since = "0.0.5", forRemoval = true)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderPlacedEvent {

    private BeerOrderDTO beerOrderDTO;

}
