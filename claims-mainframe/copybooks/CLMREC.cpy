      *****************************************************************
      * CLMREC   Claim master record
      * Larchfield Mutual claims, copybook, kept in step with DB2/VSAM.
      *****************************************************************
       01  CLM-RECORD.
           05  CLM-CLAIM-NO             PIC X(10).
           05  CLM-POLICY-NO            PIC X(12).
           05  CLM-CLAIMANT-NAME        PIC X(30).
           05  CLM-CLAIMANT-ADDR        PIC X(40).
           05  CLM-LOSS-DATE            PIC 9(8).
           05  CLM-LOSS-CODE            PIC X(3).
           05  CLM-AMOUNT               PIC S9(9)V99 COMP-3.
           05  CLM-DEDUCTIBLE           PIC S9(7)V99 COMP-3.
           05  CLM-CURRENCY             PIC X(3).
           05  CLM-ADJUSTER-ID          PIC X(6).
           05  CLM-BRANCH-CODE          PIC X(4).
           05  CLM-REPORT-DATE          PIC 9(8).
           05  CLM-STATUS-CODE          PIC X(2).
           05  CLM-PHONE-NO             PIC X(15).
           05  CLM-RESERVE-AMT          PIC S9(9)V99 COMP-3.
           05  CLM-PAID-AMT             PIC S9(9)V99 COMP-3.
           05  CLM-NOTE-COUNT           PIC 9(3).
           05  CLM-SEVERITY             PIC 9(1).
