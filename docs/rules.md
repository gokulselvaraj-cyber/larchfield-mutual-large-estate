# Business rules

| Rule | Statement | Where the code states it |
|---|---|---|
| R-DEDUCT | A claim amount at or below the deductible is rejected, because nothing would be payable | `claims-mainframe/cobol/VALCLM.cbl` line 62 |
| R-AUTOLIM | A claim over the auto limit needs an adjuster referral | `claims-mainframe/cobol/CLMLIMIT.cbl` line 46 |
| R-NOTICE | A loss reported more than 60 days after it happened is not covered | `claims-mainframe/cobol/CLMPOLCK.cbl` line 55 |
| R-FRAUD | A fraud score above 700 sends the claim to the special investigation team | `claims-mainframe/cobol/CLMFRAUD.cbl` line 55 |
| R-RESERVE | The first reserve is the claim amount less the deductible, never below zero | `claims-mainframe/cobol/CLMRSVCL.cbl` line 55 |
| R-PAYAPPR | A payment over 10,000 needs a second approver | `claims-mainframe/cobol/CLMPAYCK.cbl` line 47 |
| R-AGE | A policy holder must be at least 18 years old on the start date | `policy-service/src/main/java/com/larchfield/policy/rules/PolicyValidator.java` line 23 |
| R-AGE | A policy holder must be at least 18 years old on the start date | `policy-service/src/main/java/com/larchfield/policy/rules/PolicyValidator.java` line 30 |
| R-AGE | A policy holder must be at least 18 years old on the start date | `policy-service/src/main/java/com/larchfield/policy/rules/PolicyValidator.java` line 37 |
| R-SUMCAP | The sum insured on one policy is capped at 2,000,000 | `policy-service/src/main/java/com/larchfield/policy/rules/CoverageRules.java` line 22 |
| R-FLOOD | A home policy in a flood zone needs an underwriter referral | `policy-service/src/main/java/com/larchfield/policy/rules/WeatherRiskRule.java` line 17 |
| R-AMOUNT | A payment amount must be above zero and below 1,000,000 | `payments-service/payments/validators.py` line 13 |
| R-GOODWILL | A goodwill payment under 250 may skip the second approval | not stated in code |
| R-CATASTROPHE | During a declared catastrophe the notice period doubles | not stated in code |
