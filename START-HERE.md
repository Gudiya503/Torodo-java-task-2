# Start here: Task 2, Milk Slip Pricing Engine

This is all you need for your certificate. `README.md` describes the full version. It is optional, for those who want to do more.

## Steps

1. **Look at one milk delivery.** Open starter/data/golden_cases.csv. Each row is one delivery. In row G01 a farmer brings 5.0 litres at 35.60 rupees, so the amount is 178.00.
2. **Read the file.** Write a Java program that reads this file line by line. Keep only the rows with the status ACCEPTED. There are 20.
3. **Work out the amount.** Use BigDecimal and not double. First round the litres to one decimal, then multiply by expected_rate, then round to two decimals (HALF_UP).
4. **Compare.** Print your amount next to expected_amount with OK or WRONG. All 20 must be OK.
5. **Show refused milk.** Print the rows that were not accepted, with their status and the text in the column "why".
6. **Explain your program.** Print the total of the 20 amounts. In 5 to 8 sentences: how do you start it, and why did you not use double?

## What you submit

- One public GitHub link with the Java code, the printed result and a README

Write this title at the top of your work: **Task 2: Milk Slip Pricing Engine**

Paste one link that opens without signing in into Task 2 on your Torodo dashboard. More links go into the note for your reviewer.

## What your reviewer looks for

- All 20 amounts are right.
- The amounts use BigDecimal.
- The README says how to start the program.
