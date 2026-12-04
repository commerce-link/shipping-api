package pl.commercelink.shipping.api;

import java.util.List;

/**
 * Outcome of a courier pickup command for one or more packages of the same carrier. externalIds: the packages the
 * provider booked, set only when SUCCEEDED; an empty list on SUCCEEDED means every package of the command was ordered
 * (a provider that booked only some of them must list those, so the caller can order the rest again). bookedWindow:
 * the window the carrier set for a pickup ordered without one (see {@link ShippingProvider#ordersPickupWithoutWindow}),
 * when the provider knows it; the token is null.
 */
public record PickupOrder(
        String commandId,
        CommandStatus status,
        String pickupId,
        List<String> externalIds,
        String error,
        PickupWindow bookedWindow
) {

    public PickupOrder {
        externalIds = externalIds == null ? List.of() : List.copyOf(externalIds);
    }

    /** The shape from before 0.7.0, kept for adapters built against it. */
    public PickupOrder(String commandId, CommandStatus status, String pickupId, List<String> externalIds,
                       String error) {
        this(commandId, status, pickupId, externalIds, error, null);
    }

    public static PickupOrder pending(String commandId) {
        return new PickupOrder(commandId, CommandStatus.PENDING, null, List.of(), null);
    }

    public static PickupOrder succeeded(String commandId, String pickupId, List<String> externalIds) {
        return succeeded(commandId, pickupId, externalIds, null);
    }

    public static PickupOrder succeeded(String commandId, String pickupId, List<String> externalIds,
                                        PickupWindow bookedWindow) {
        return new PickupOrder(commandId, CommandStatus.SUCCEEDED, pickupId, externalIds, null, bookedWindow);
    }

    public static PickupOrder failed(String commandId, String error) {
        return new PickupOrder(commandId, CommandStatus.FAILED, null, List.of(), error);
    }
}
