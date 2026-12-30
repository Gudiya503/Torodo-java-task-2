package coop.dhenugiri.pricing;

import java.util.Optional;

/** The three kinds of milk a collection centre accepts. */
public enum MilkType {
    COW,
    BUFFALO,
    MIXED;

    /**
     * Turns the text printed on a slip into a MilkType.
     *
     * <p>TODO (rule R1 in docs/pricing_rules.md): slips also say "cow", "Buf", "B", "mix", " COW" and so on.
     * This first version was written in a hurry. It only understands the exact enum names and it
     * throws an exception for anything else, which crashes the whole day sheet.
     * Return {@code Optional.empty()} for text that is not a milk type.
     */
    public static Optional<MilkType> parse(String raw) {
        return Optional.of(MilkType.valueOf(raw));
    }
}
