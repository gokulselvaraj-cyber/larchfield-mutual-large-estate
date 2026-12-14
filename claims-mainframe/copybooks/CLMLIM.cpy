      *****************************************************************
      * CLMLIM   Claim limits by cover code
      * Larchfield Mutual claims, copybook, kept in step with DB2/VSAM.
      *****************************************************************
       01  LIM-TABLE.
           05  LIM-AUTO-LIMIT           PIC S9(9)V99 COMP-3 VALUE 25000.00.
           05  LIM-HOME-LIMIT           PIC S9(9)V99 COMP-3 VALUE 150000.00.
           05  LIM-NOTICE-DAYS          PIC 9(3) VALUE 60.
           05  LIM-FRAUD-CUTOFF         PIC 9(3) VALUE 700.
