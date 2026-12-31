package ch.guru.springframework.spring6restmvcapi.events.cloudevents;

import ch.guru.springframework.spring6restmvcapi.dto.BeerOrderDTO;
import io.cloudevents.CloudEvent;

import java.net.URI;
import java.time.OffsetDateTime;

/**
 * CloudEvents 1.0 factory and payload helper for the {@code order.placed} event.
 * <p>
 * The event uses {@code specversion=1.0}, {@code type=ch.guru.springmvc.order.placed} and
 * {@code datacontenttype=application/json}. The {@code data} attribute contains the
 * {@link BeerOrderDTO} JSON payload. The {@code source} is supplied by the producing
 * service; {@code id} defaults to a random UUID, {@code time} defaults to the current UTC
 * time and {@code subject} is set to the order id when present.
 */
public final class OrderPlacedCloudEvent {

    public static final String TYPE = "ch.guru.springmvc.order.placed";

    private OrderPlacedCloudEvent() {
    }

    public static CloudEvent create(BeerOrderDTO data, URI source) {
        return create(data, source, null, null);
    }

    public static CloudEvent create(BeerOrderDTO data, URI source, String id, OffsetDateTime time) {
        String subject = data != null && data.getId() != null ? data.getId().toString() : null;
        return CloudEventSupport.create(TYPE, data, source, subject, id, time);
    }

    public static BeerOrderDTO data(CloudEvent event) {
        return CloudEventSupport.data(event, TYPE, BeerOrderDTO.class);
    }

}
