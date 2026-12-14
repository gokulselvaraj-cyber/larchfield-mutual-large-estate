      *****************************************************************
      * CLMFNOL  File a new claim
      * Application A1 Claims, Larchfield Mutual.
      * Maintained by the claims platform team.
      *****************************************************************
       IDENTIFICATION DIVISION.
       PROGRAM-ID. CLMFNOL.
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
       COPY CLMREC.
       COPY CLMLIM.
       COPY CLMRC.
       COPY CLMMSG.
       COPY CLMCOM.
       COPY DFHAID.
       01  WS-MAPSET                  PIC X(8) VALUE 'CLMFNOL'.
       LINKAGE SECTION.
       01  DFHCOMMAREA                PIC X(60).
       PROCEDURE DIVISION.
       0000-MAIN.
           EXEC CICS HANDLE ABEND LABEL(9900-ABEND) END-EXEC
           IF EIBCALEN = 0
               EXEC CICS SEND MAP('CLMFNO1') MAPSET('CLMFNOL') ERASE END-EXEC
               EXEC CICS RETURN TRANSID('LFNL') COMMAREA(COM-AREA) END-EXEC
           END-IF
           EXEC CICS RECEIVE MAP('CLMFNO1') MAPSET('CLMFNOL') END-EXEC
           CALL 'VALCLM' USING CLM-RECORD WS-RETURN-CODE
           CALL 'CLMPOLCK' USING CLM-RECORD WS-RETURN-CODE
           CALL 'CLMDUPCK' USING CLM-RECORD WS-RETURN-CODE
           CALL 'CLMNUMGN' USING CLM-RECORD WS-RETURN-CODE
           CALL 'CLMFRAUD' USING CLM-RECORD WS-RETURN-CODE
           CALL 'CLMRSVCL' USING CLM-RECORD WS-RETURN-CODE
           EXEC CICS WRITE FILE('CLMMAST') FROM(CLM-RECORD) RIDFLD(COM-CLAIM-NO) END-EXEC
           CALL 'CLMAUDIT' USING CLM-RECORD WS-RETURN-CODE
           EXEC CICS XCTL PROGRAM('CLMINQ') COMMAREA(COM-AREA) END-EXEC
           EXEC CICS SEND MAP('CLMFNO1') MAPSET('CLMFNOL') FROM(CLM-RECORD) END-EXEC
           EXEC CICS RETURN TRANSID('LFNL') COMMAREA(COM-AREA) END-EXEC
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
           PERFORM 2117-EDIT-CLAIMANT-ADDR
           PERFORM 2118-EDIT-LOSS-CODE
           PERFORM 2119-EDIT-CURRENCY
           PERFORM 2120-EDIT-REPORT-DATE
           PERFORM 2121-EDIT-VEHICLE-VIN
           PERFORM 2122-EDIT-REPAIR-SHOP
           PERFORM 2123-EDIT-COVER-CODE
           PERFORM 2124-EDIT-NOTE-COUNT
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
       2117-EDIT-CLAIMANT-ADDR.
           IF CLM-CLAIMANT-ADDR = SPACES OR CLM-CLAIMANT-ADDR = LOW-VALUES
               MOVE 'LC117' TO WS-MSG-ID
               MOVE 'Claimant Addr is out of range' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
       2118-EDIT-LOSS-CODE.
           IF CLM-LOSS-CODE = SPACES OR CLM-LOSS-CODE = LOW-VALUES
               MOVE 'LC118' TO WS-MSG-ID
               MOVE 'Loss Code is not on file' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
       2119-EDIT-CURRENCY.
           IF CLM-CURRENCY = SPACES OR CLM-CURRENCY = LOW-VALUES
               MOVE 'LC119' TO WS-MSG-ID
               MOVE 'Currency does not match the policy' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
       2120-EDIT-REPORT-DATE.
           IF CLM-REPORT-DATE = SPACES OR CLM-REPORT-DATE = LOW-VALUES
               MOVE 'LC120' TO WS-MSG-ID
               MOVE 'Report Date is required' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
       2121-EDIT-VEHICLE-VIN.
           IF CLM-VEHICLE-VIN = SPACES OR CLM-VEHICLE-VIN = LOW-VALUES
               MOVE 'LC121' TO WS-MSG-ID
               MOVE 'Vehicle Vin is not numeric' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
       2122-EDIT-REPAIR-SHOP.
           IF CLM-REPAIR-SHOP = SPACES OR CLM-REPAIR-SHOP = LOW-VALUES
               MOVE 'LC122' TO WS-MSG-ID
               MOVE 'Repair Shop is out of range' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
       2123-EDIT-COVER-CODE.
           IF CLM-COVER-CODE = SPACES OR CLM-COVER-CODE = LOW-VALUES
               MOVE 'LC123' TO WS-MSG-ID
               MOVE 'Cover Code is not on file' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
       2124-EDIT-NOTE-COUNT.
           IF CLM-NOTE-COUNT = SPACES OR CLM-NOTE-COUNT = LOW-VALUES
               MOVE 'LC124' TO WS-MSG-ID
               MOVE 'Note Count does not match the policy' TO WS-MSG-TEXT
               MOVE 8 TO WS-RETURN-CODE
           END-IF.
       9900-ABEND.
           EXEC CICS ABEND ABCODE('LCAB') END-EXEC.
