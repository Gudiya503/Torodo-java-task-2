package coop.dhenugiri.pricing;

import java.math.BigDecimal;
import java.util.List;
import java.util.SortedMap;

/**
 * All slips of one centre for one day, priced, plus the totals the accounts team needs.
 * See rules R9 and R10 in docs/pricing_rules.md.
 */
public final class DaySheet {

    /** One line of farmer_totals_*.csv. */
    public record FarmerTotal(String farmerId, BigDecimal paidLitres, BigDecimal amount) {
    }

    private final String centreId;
    private final String date;
    private final List<PricedSlip> lines;

    private DaySheet(String centreId, String date, List<PricedSlip> lines) {
        this.centreId = centreId;
        this.date = date;
        this.lines = List.copyOf(lines);
    }

    /**
     * Prices every slip in file order. A slip number that was already seen earlier in the list is
     * listed as DUPLICATE and not priced (rule R9).
     */
    public static DaySheet build(String centreId, String date, List<RawSlip> slips, SlipPricer pricer) {
        // TODO: rule R9
        throw new UnsupportedOperationException("TODO: DaySheet.build");
    }

    public String centreId() {
        return centreId;
    }

    public String date() {
        return date;
    }

    /** Every slip in file order, including rejected and duplicate ones. */
    public List<PricedSlip> lines() {
        return lines;
    }

    /**
     * One line, exactly in this format (rule R10):
     * {@code centre=K04 date=2026-11-18 slips=133 paid=119 rejected=12 duplicates=2 litres=785.7 amount=30809.35}
     */
    public String summaryLine() {
        // TODO: rule R10
        throw new UnsupportedOperationException("TODO: DaySheet.summaryLine");
    }

    /** Totals per farmer, sorted by farmer ID (rule R10). */
    public SortedMap<String, FarmerTotal> farmerTotals() {
        // TODO: rule R10
        throw new UnsupportedOperationException("TODO: DaySheet.farmerTotals");
    }
}
