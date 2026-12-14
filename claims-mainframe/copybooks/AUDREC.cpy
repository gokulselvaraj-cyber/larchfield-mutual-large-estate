      *****************************************************************
      * AUDREC   Audit log record
      * Larchfield Mutual claims, copybook, kept in step with DB2/VSAM.
      *****************************************************************
       01  AUD-RECORD.
           05  AUD-CLAIM-NO             PIC X(10).
           05  AUD-USER-ID              PIC X(8).
           05  AUD-ACTION               PIC X(8).
           05  AUD-STAMP                PIC X(26).
           05  AUD-DETAIL               PIC X(40).
