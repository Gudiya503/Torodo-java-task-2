# Task 2: Milk Slip Pricing Engine

> **For your certificate you only need the steps in START-HERE.md.** This file describes the full version. It is optional.

**Field:** Java Development · **Level:** Foundation · **Time:** about 11 hours
**Organisation:** Dhenugiri Milk Producers' Co-operative (fictional)

> Data notice: all data is synthetic and created for Torodo. Dhenugiri, its centres, farmers and rates are made up.

---

## The situation

Dhenugiri Milk Producers' Co-operative (fictional) collects milk from about 2,400 member farmers in 30 villages in north Karnataka. Every time a farmer pours milk, the village centre prints a **slip** with the litres and two quality readings from the milk analyser: **FAT %** and **SNF %** (solids-not-fat). The price per litre comes from a **rate chart** that the board publishes.

Farmers check their payments carefully. Last month the old spreadsheet paid some of them a few paise less than their own sums. The cause was rounding with floating-point numbers and copy-pasted chart values. The board has now written down the exact rules in `docs/pricing_rules.md`.

The accounts team started a small Java program and left it half done. **Your job is to finish it.** It must price every slip exactly as the rules say, never crash on a damaged line, and produce the day sheet and totals for a centre.

## What is in this kit

Copy everything inside `starter/` into a new GitHub repository. That is your project.

| File | What it is |
| --- | --- |
| `starter/docs/pricing_rules.md` | The board's rulebook, rules R1 to R10. Read it fully before you code. |
| `starter/pom.xml` | Maven build file. Java 17, JUnit 5. Nothing to change. |
| `starter/.github/workflows/ci.yml` | GitHub Actions: runs all tests and prices the K11 file on every push. |
| `starter/data/rate_chart_cow.csv` | Cow chart: FAT 3.0–5.0 by SNF 7.5–9.0, rupees per litre. |
| `starter/data/rate_chart_buffalo.csv` | Buffalo chart: FAT 5.0–9.0 by SNF 8.0–9.5. Rows are listed highest FAT first. |
| `starter/data/golden_cases.csv` | 36 slips the accounts team priced by hand and signed off, with a short reason for each. |
| `starter/data/slips_K04_2026-11-18.csv` | One day at centre K04 (133 slip lines, real-world mess included). |
| `starter/data/slips_K11_2026-04-07.csv` | One lean-season day at centre K11. You run this one; the reviewer checks your result. |
| `starter/src/main/java/coop/dhenugiri/pricing/` | The half-done program (see below). |
| `starter/src/test/java/coop/dhenugiri/pricing/` | Provided tests, plus `MyRulesTest.java` for your own tests. |

### The Java classes

| Class | State |
| --- | --- |
| `Shift`, `RawSlip`, `SlipStatus`, `PricedSlip`, `DaySheetApp` | Complete. Read them; do not change their public methods. |
| `MilkType` | Works only for exact names. Crashes on `cow`, `Buf`, `mix`. Fix it (R1). |
| `RateChart` | Loads the chart, but some lookups return nothing. Find out why and fix it. Then write the four limit methods. |
| `SlipCsvReader` | Crashes on the K04 file. Fix it (R9). |
| `SlipPricer` | Empty. Write rules R1 to R8 here. |
| `DaySheet` | Empty. Write duplicates (R9), the summary line and farmer totals (R10). |

### The provided tests

| Test class | What it checks |
| --- | --- |
| `RateChartTest` | Chart loading, limits and a few exact cells. |
| `GoldenCasesTest` | All 36 signed-off slips: status, final rate and amount. |
| `DaySheetTest` | The reader, duplicates, the summary format, farmer totals and the full K04 day. |
| `MyRulesTest` | Empty. You write at least six tests here. |

At the start almost every test fails. That is expected. When you finish, all of them pass.

## What you need (all free)

- JDK 17 or newer (for example Eclipse Temurin).
- Maven 3.9 or newer, or IntelliJ IDEA Community Edition (it includes Maven).
- Git and a free GitHub account.

## Steps

1. **Set up.** Create a public GitHub repository. Copy the contents of `starter/` into it (including the hidden `.github` folder). Run `mvn test` once and look at the failures.
2. **Read the rules.** Read `docs/pricing_rules.md` from top to bottom. Then open `golden_cases.csv` and match five cases to the rule that decides them.
3. **Fix the chart loader.** Run `RateChartTest`. Open the chart files in a plain text editor and compare them with what the loader expects. Fix `RateChart` so every cell can be found, then write `minFat`, `maxFat`, `minSnf` and `maxSnf`.
4. **Fix the reader and milk types.** Make `SlipCsvReader` keep every non-blank line, even short ones. Make `MilkType.parse` accept every spelling in R1 and return `Optional.empty()` for anything else.
5. **Write the pricer.** Write `SlipPricer.price` rule by rule, in the order of the rulebook. Use `BigDecimal` for every reading and every rupee. Run `GoldenCasesTest` after each rule.
6. **Write the day sheet.** Write `DaySheet.build`, `summaryLine` and `farmerTotals`. Make `DaySheetTest` pass, including the full K04 day.
7. **Write your own tests.** Add at least six tests to `MyRulesTest`, covering the rules listed in that file. Work out every expected number by hand in a comment.
8. **Run the tool on both days.**
   `mvn -q compile exec:java -Dexec.args="data/slips_K04_2026-11-18.csv data output"`
   `mvn -q compile exec:java -Dexec.args="data/slips_K11_2026-04-07.csv data output"`
   Commit the `output/` folder.
9. **Write `NOTES.md`** (under 300 words): each bug you found in the starter code (what went wrong, why, and your fix), and one thing you learned about `BigDecimal`.

## Deliverables

- A public GitHub repository with:
  - your finished code, with all provided tests passing and a green **tests** run on the latest commit;
  - `MyRulesTest.java` with at least six of your own tests;
  - the `output/` folder with the summary, day sheet and farmer totals for **K04** and **K11**;
  - `NOTES.md`.

## How to submit

Submit **one link**: your public GitHub repository, for example `https://github.com/your-name/dhenugiri-slip-pricer`. Check that it opens in a private browser window without logging in. Do not upload files anywhere; Torodo only takes links.

## Acceptance criteria (what the reviewer checks)

1. The repository is public and the latest commit on the default branch has a green **tests** workflow run.
2. `GoldenCasesTest.java`, `RateChartTest.java`, `DaySheetTest.java` and everything in `data/` are unchanged from the kit.
3. `output/summary_K11_2026-04-07.txt` matches the reviewer's answer exactly, and the same line appears in the workflow log.
4. `MyRulesTest.java` has at least six real tests that cover the rules named in that file, each with a hand-worked comment.
5. There is no `double` or `float` anywhere in `src/main`.
6. `NOTES.md` explains the chart-lookup bug, the reader crash and the milk-type crash, with the fix for each.

## Check yourself before you submit

- Does your K04 run print exactly `centre=K04 date=2026-11-18 slips=133 paid=119 rejected=12 duplicates=2 litres=785.7 amount=30809.35`?
- Why does `new BigDecimal("6").equals(new BigDecimal("6.0"))` return `false`, and where did that matter in this task?
- What does `new BigDecimal(8.35)` hold, and why does rule R3 tell you to round the text instead?
- If a slip fails COB **and** has FAT below the chart, which status does it get, and why?
- Could a slip with FAT `5.04` on the cow chart be `ACCEPTED`, `CAPPED` or rejected? Work it out.
- Is your repository public, and does the green tick show on the latest commit?
## How to Run and Why BigDecimal Was Used

To start the program, open the project in VS Code (or any Java IDE with JDK 17+) and run the `GoldenCasesRunner.java` file located in `starter/src/main/java`. The program automatically reads the delivery records from `starter/data/golden_cases.csv` and prints the calculated results to the console. For all 20 accepted deliveries, it rounds the litres to one decimal place, multiplies by the rate, and rounds the final amount to two decimal places using `HALF_UP`. We used `BigDecimal` instead of `double` because binary floating-point types (`double`) cannot accurately represent exact decimal fractions like `0.1` or `0.05`. Using `double` in financial calculations can introduce tiny rounding errors that accumulate over multiple transactions. `BigDecimal` ensures exact decimal precision and strict control over rounding rules, which is essential for accurate dairy payment calculations.