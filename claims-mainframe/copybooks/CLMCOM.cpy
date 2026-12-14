      *****************************************************************
      * CLMCOM   Communication area between transactions
      * Larchfield Mutual claims, copybook, kept in step with DB2/VSAM.
      *****************************************************************
       01  COM-AREA.
           05  COM-CLAIM-NO             PIC X(10).
           05  COM-LAST-TRANS           PIC X(4).
           05  COM-USER-ID              PIC X(8).
           05  COM-RETURN-CODE          PIC 9(2).
           05  COM-MSG-ID               PIC X(5).
           05  COM-FLAGS                PIC X(8).
