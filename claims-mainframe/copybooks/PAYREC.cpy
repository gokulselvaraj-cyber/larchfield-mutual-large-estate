      *****************************************************************
      * PAYREC   Payment request record
      * Larchfield Mutual claims, copybook, kept in step with DB2/VSAM.
      *****************************************************************
       01  PAY-RECORD.
           05  PAY-CLAIM-NO             PIC X(10).
           05  PAY-PAYEE                PIC X(30).
           05  PAY-AMOUNT               PIC S9(9)V99 COMP-3.
           05  PAY-METHOD               PIC X(2).
           05  PAY-STATUS               PIC X(2).
           05  PAY-REQ-DATE             PIC 9(8).
