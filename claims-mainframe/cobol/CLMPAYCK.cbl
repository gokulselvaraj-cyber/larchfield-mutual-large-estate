      *****************************************************************
      * CLMPAYCK shared routine
      * Application A1 Claims, Larchfield Mutual.
      * Maintained by the claims platform team.
      *****************************************************************
       IDENTIFICATION DIVISION.
       PROGRAM-ID. CLMPAYCK.
       AUTHOR. CLAIMS PLATFORM.
       DATE-WRITTEN. 2019-03-04.
       ENVIRONMENT DIVISION.
       DATA DIVISION.
       WORKING-STORAGE SECTION.
       01  WS-FIELDS.
           05  WS-RETURN-CODE         PIC 9(2) VALUE 0.
           05  WS-MSG-ID              PIC X(5).
           05  WS-MSG-TEXT            PIC X(60).
           05  WS-COUNT               PIC 9(7) VALUE 0.
           05  WS-EOF                 PIC X VALUE 'N'.
               88  AT-END             VALUE 'Y'.
       COPY PAYREC.
       COPY CLMREC.
       COPY CLMRC.
       LINKAGE SECTION.
       01  LS-CLAIM                   PIC X(200).
       01  LS-RETURN-CODE             PIC 9(2).
       PROCEDURE DIVISION USING LS-CLAIM LS-RETURN-CODE.
       0000-MAIN.
           EXEC CICS READ FILE('PAYREQ') INTO(CLM-RECORD) RIDFLD(COM-CLAIM-NO) END-EXEC
           PERFORM 2000-EDIT-ALL
           MOVE WS-RETURN-CODE TO LS-RETURN-CODE
           GOBACK.
       2000-EDIT-ALL.
           PERFORM 2100-EDIT-CLAIMANT-NAME
           PERFORM 2101-EDIT-LOSS-DATE
           PERFORM 2102-EDIT-DEDUCTIBLE
           PERFORM 2103-EDIT-BRANCH-CODE
           PERFORM 2104-EDIT-PHONE-NO
           PERFORM 2105-EDIT-POLICE-REF
           PERFORM 2106-EDIT-THIRD-PARTY-FLAG
           PERFORM 2107-EDIT-PAID-AMT
           PERFORM 2108-EDIT-SEVERITY
           PERFORM 2109-EDIT-POLICY-NO
           PERFORM 2110-EDIT-AMOUNT
           .
       2900-RULE-PAYAPPR.
      *    Rule R-PAYAPPR: A payment over 10,000 needs a second approver.
           IF PAY-AMOUNT > 10000
               MOVE 'LC180' TO MSG-ID
               MOVE 'Second approver needed' TO MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
       2100-EDIT-CLAIMANT-NAME.
           IF CLM-CLAIMANT-NAME = SPACES OR CLM-CLAIMANT-NAME = LOW-VALUES
               MOVE 'LC100' TO WS-MSG-ID
               MOVE 'Claimant Name is required' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
       2101-EDIT-LOSS-DATE.
           IF CLM-LOSS-DATE = SPACES OR CLM-LOSS-DATE = LOW-VALUES
               MOVE 'LC101' TO WS-MSG-ID
               MOVE 'Loss Date is not numeric' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
       2102-EDIT-DEDUCTIBLE.
           IF CLM-DEDUCTIBLE = SPACES OR CLM-DEDUCTIBLE = LOW-VALUES
               MOVE 'LC102' TO WS-MSG-ID
               MOVE 'Deductible is out of range' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
       2103-EDIT-BRANCH-CODE.
           IF CLM-BRANCH-CODE = SPACES OR CLM-BRANCH-CODE = LOW-VALUES
               MOVE 'LC103' TO WS-MSG-ID
               MOVE 'Branch Code is not on file' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
       2104-EDIT-PHONE-NO.
           IF CLM-PHONE-NO = SPACES OR CLM-PHONE-NO = LOW-VALUES
               MOVE 'LC104' TO WS-MSG-ID
               MOVE 'Phone No does not match the policy' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
       2105-EDIT-POLICE-REF.
           IF CLM-POLICE-REF = SPACES OR CLM-POLICE-REF = LOW-VALUES
               MOVE 'LC105' TO WS-MSG-ID
               MOVE 'Police Ref is required' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
       2106-EDIT-THIRD-PARTY-FLAG.
           IF CLM-THIRD-PARTY-FLAG = SPACES OR CLM-THIRD-PARTY-FLAG = LOW-VALUES
               MOVE 'LC106' TO WS-MSG-ID
               MOVE 'Third Party Flag is not numeric' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
       2107-EDIT-PAID-AMT.
           IF CLM-PAID-AMT = SPACES OR CLM-PAID-AMT = LOW-VALUES
               MOVE 'LC107' TO WS-MSG-ID
               MOVE 'Paid Amt is out of range' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
       2108-EDIT-SEVERITY.
           IF CLM-SEVERITY = SPACES OR CLM-SEVERITY = LOW-VALUES
               MOVE 'LC108' TO WS-MSG-ID
               MOVE 'Severity is not on file' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
       2109-EDIT-POLICY-NO.
           IF CLM-POLICY-NO = SPACES OR CLM-POLICY-NO = LOW-VALUES
               MOVE 'LC109' TO WS-MSG-ID
               MOVE 'Policy No does not match the policy' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
       2110-EDIT-AMOUNT.
           IF CLM-AMOUNT = SPACES OR CLM-AMOUNT = LOW-VALUES
               MOVE 'LC110' TO WS-MSG-ID
               MOVE 'Amount is required' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
