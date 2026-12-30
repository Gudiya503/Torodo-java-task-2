package coop.dhenugiri.pricing;

/**
 * YOUR tests. Add at least six {@code @Test} methods here.
 *
 * <p>Rules for this file:
 * <ul>
 *   <li>Name each test after the rule it checks, for example {@code r4_truncatesTwoDecimalFatBeforeLookup}.</li>
 *   <li>Build your own slips with {@code new RawSlip(...)}. Do not read golden_cases.csv here.</li>
 *   <li>Cover at least: R1 (a spelling not in the golden cases), R3 (rounding of litres),
 *       R5 (a reading exactly on the lower limit), R6 (capping both FAT and SNF at once),
 *       R7 (deduction rounding) and R9 (three copies of one slip number).</li>
 *   <li>Every expected number must be worked out by hand in a comment above the assert.</li>
 * </ul>
 *
 * <p>Delete this comment block's example once your own tests are in.
 *
 * <pre>
 * &#64;Test
 * void r3_roundsLitresHalfUp() {
 *     // 2.25 litres -> 2.3 litres (HALF_UP). Cow 4.1 x 8.6 = 35.60/litre. 2.3 x 35.60 = 81.88
 *     ...
 * }
 * </pre>
 */
class MyRulesTest {
}
