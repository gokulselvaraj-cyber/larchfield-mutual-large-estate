      *****************************************************************
      * CLMSETTL batch program
      * Application A1 Claims, Larchfield Mutual.
      * Maintained by the claims platform team.
      *****************************************************************
       IDENTIFICATION DIVISION.
       PROGRAM-ID. CLMSETTL.
       AUTHOR. CLAIMS PLATFORM.
       DATE-WRITTEN. 2019-03-04.
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT CLMMAST-FILE ASSIGN TO CLMMAST
               ORGANIZATION IS INDEXED
               ACCESS MODE IS DYNAMIC
               RECORD KEY IS CLMMAST-KEY
               FILE STATUS IS WS-CLMMAST-STATUS.
           SELECT PAYREQ-FILE ASSIGN TO PAYREQ
               ORGANIZATION IS INDEXED
               ACCESS MODE IS DYNAMIC
               RECORD KEY IS PAYREQ-KEY
               FILE STATUS IS WS-PAYREQ-STATUS.
       DATA DIVISION.
       FILE SECTION.
       FD  CLMMAST-FILE.
       01  CLMMAST-REC.
           05  CLMMAST-KEY               PIC X(10).
           05  CLMMAST-BODY              PIC X(190).
       FD  PAYREQ-FILE.
       01  PAYREQ-REC.
           05  PAYREQ-KEY               PIC X(10).
           05  PAYREQ-BODY              PIC X(190).
       WORKING-STORAGE SECTION.
       01  WS-FIELDS.
           05  WS-RETURN-CODE         PIC 9(2) VALUE 0.
           05  WS-MSG-ID              PIC X(5).
           05  WS-MSG-TEXT            PIC X(60).
           05  WS-COUNT               PIC 9(7) VALUE 0.
           05  WS-EOF                 PIC X VALUE 'N'.
               88  AT-END             VALUE 'Y'.
       01  WS-CLMMAST-STATUS      PIC XX.
       01  WS-PAYREQ-STATUS      PIC XX.
       COPY CLMREC.
       COPY PAYREC.
       PROCEDURE DIVISION.
       0000-MAIN.
           OPEN INPUT CLMMAST-FILE
           READ CLMMAST-FILE NEXT RECORD
               AT END MOVE 'Y' TO WS-EOF
           END-READ
           CALL 'CLMPAYCK' USING CLM-RECORD WS-RETURN-CODE
           WRITE PAYREQ-REC
           CALL 'CLMAUDIT' USING CLM-RECORD WS-RETURN-CODE
           PERFORM 2000-EDIT-ALL
           MOVE WS-RETURN-CODE TO RETURN-CODE
           STOP RUN.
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
           PERFORM 2111-EDIT-ADJUSTER-ID
           PERFORM 2112-EDIT-STATUS-CODE
           PERFORM 2113-EDIT-WITNESS-COUNT
           PERFORM 2114-EDIT-INJURY-FLAG
           PERFORM 2115-EDIT-RESERVE-AMT
           PERFORM 2116-EDIT-LOCATION-CODE
           .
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
       2111-EDIT-ADJUSTER-ID.
           IF CLM-ADJUSTER-ID = SPACES OR CLM-ADJUSTER-ID = LOW-VALUES
               MOVE 'LC111' TO WS-MSG-ID
               MOVE 'Adjuster Id is not numeric' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
       2112-EDIT-STATUS-CODE.
           IF CLM-STATUS-CODE = SPACES OR CLM-STATUS-CODE = LOW-VALUES
               MOVE 'LC112' TO WS-MSG-ID
               MOVE 'Status Code is out of range' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
       2113-EDIT-WITNESS-COUNT.
           IF CLM-WITNESS-COUNT = SPACES OR CLM-WITNESS-COUNT = LOW-VALUES
               MOVE 'LC113' TO WS-MSG-ID
               MOVE 'Witness Count is not on file' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
       2114-EDIT-INJURY-FLAG.
           IF CLM-INJURY-FLAG = SPACES OR CLM-INJURY-FLAG = LOW-VALUES
               MOVE 'LC114' TO WS-MSG-ID
               MOVE 'Injury Flag does not match the policy' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
       2115-EDIT-RESERVE-AMT.
           IF CLM-RESERVE-AMT = SPACES OR CLM-RESERVE-AMT = LOW-VALUES
               MOVE 'LC115' TO WS-MSG-ID
               MOVE 'Reserve Amt is required' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
       2116-EDIT-LOCATION-CODE.
           IF CLM-LOCATION-CODE = SPACES OR CLM-LOCATION-CODE = LOW-VALUES
               MOVE 'LC116' TO WS-MSG-ID
               MOVE 'Location Code is not numeric' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
