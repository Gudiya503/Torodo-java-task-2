package coop.dhenugiri.pricing;

/**
 * Prices one slip by following docs/pricing_rules.md (rules R1 to R8, in that order).
 *
 * <p>Ground rules from the accounts team:
 * <ul>
 *   <li>Money and readings are {@link java.math.BigDecimal}. No float, no double, anywhere.</li>
 *   <li>{@link #price(RawSlip)} never throws for a bad slip. A slip it cannot read becomes
 *       REJECTED_BAD_DATA and still appears on the day sheet.</li>
 *   <li>Keep the rules readable: one small private method per rule is a good shape.</li>
 * </ul>
 */
public final class SlipPricer {

    private final RateChart cowChart;
    private final RateChart buffaloChart;

    public SlipPricer(RateChart cowChart, RateChart buffaloChart) {
        this.cowChart = cowChart;
        this.buffaloChart = buffaloChart;
    }

    /** Prices one slip. Duplicate slip numbers are handled by {@link DaySheet}, not here. */
    public PricedSlip price(RawSlip raw) {
        // TODO: implement rules R1 to R8 from docs/pricing_rules.md.
        throw new UnsupportedOperationException("TODO: implement SlipPricer.price");
    }
}
