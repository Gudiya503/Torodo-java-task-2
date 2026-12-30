package coop.dhenugiri.pricing;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Reads a centre's day file (for example data/slips_K04_2026-11-18.csv) into RawSlip objects.
 *
 * <p>Reported problem: "the program crashes on the K04 file with ArrayIndexOutOfBoundsException".
 * Rule R9 says every non-blank line must reach the day sheet, even a damaged one.
 */
public final class SlipCsvReader {

    private SlipCsvReader() {
    }

    public static List<RawSlip> read(Path file) throws IOException {
        List<RawSlip> slips = new ArrayList<>();
        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        for (int i = 1; i < lines.size(); i++) { // line 0 is the header
            String[] p = lines.get(i).split(",");
            slips.add(new RawSlip(p[0], p[1], p[2], p[3], p[4], p[5], p[6], p[7], p[8], p[9]));
        }
        return slips;
    }
}
