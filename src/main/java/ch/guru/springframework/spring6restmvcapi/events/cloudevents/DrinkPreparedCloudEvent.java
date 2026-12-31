package ch.guru.springframework.spring6restmvcapi.events.cloudevents;

import ch.guru.springframework.spring6restmvcapi.dto.BeerOrderLineDTO;
import io.cloudevents.CloudEvent;

import java.net.URI;
import java.time.OffsetDateTime;

/**
 * CloudEvents 1.0 factory and payload helper for the {@code drink.prepared} event.
 * <p>
 * The event uses {@code specversion=1.0}, {@code type=ch.guru.springmvc.drink.prepared}
 * and {@code datacontenttype=application/json}. The {@code data} attribute contains the
 * {@link BeerOrderLineDTO} JSON payload. The {@code source} is supplied by the producing
 * service; {@code id} defaults to a random UUID, {@code time} defaults to the current UTC
 * time and {@code subject} is set to the order line id when present.
 */
public final class DrinkPreparedCloudEvent {

    public static final String TYPE = "ch.guru.springmvc.drink.prepared";

    private DrinkPreparedCloudEvent() {
    }

    public static CloudEvent create(BeerOrderLineDTO data, URI source) {
        return create(data, source, null, null);
    }

    public static CloudEvent create(BeerOrderLineDTO data, URI source, String id, OffsetDateTime time) {
        String subject = data != null && data.getId() != null ? data.getId().toString() : null;
        return CloudEventSupport.create(TYPE, data, source, subject, id, time);
    }

    public static BeerOrderLineDTO data(CloudEvent event) {
        return CloudEventSupport.data(event, TYPE, BeerOrderLineDTO.class);
    }

}
