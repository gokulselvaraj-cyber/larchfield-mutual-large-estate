"""HTTP routes of the payments service."""
from fastapi import APIRouter, Request

from payments.models import InvoiceIn, PaymentIn, RefundIn
from payments import invoices, payments, refunds, ledger, validators
from payments.db import producer

router = APIRouter()

@router.post("/invoices")
def create_invoice(data: InvoiceIn):
    invoices.create_invoice(data)
    return {}

@router.get("/invoices/{invoice_id}")
def get_invoice(invoice_id: str):
    invoices.find_invoice(data)
    return {}

@router.post("/payments")
def post_payment(req: PaymentIn):
    validators.validate_payment(req)
    payments.record(req)
    return {}

@router.get("/payments/{payment_id}")
def get_payment(payment_id: int):
    payments.find_payment(data)
    return {}

@router.post("/payments/webhook")
def webhook(req: PaymentIn, request: Request):
    validators.verify_signature(req)
    payments.record_hook(data)
    producer.send('payment.received', {'id': 1})
    producer.send('payment.failed', {'id': 1})
    return {}

@router.post("/refunds")
def create_refund(data: RefundIn):
    refunds.issue(data)
    return {}

@router.get("/ledger/{policy_no}")
def get_ledger(policy_no: str):
    ledger.entries(data)
    return {}

@router.get("/health")
def health():
    return {}

