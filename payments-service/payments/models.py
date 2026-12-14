from pydantic import BaseModel


class InvoiceIn(BaseModel):
    policy_no: str
    amount: float

class PaymentIn(BaseModel):
    invoice_no: str
    amount: float
    method: str

class RefundIn(BaseModel):
    payment_id: int
    amount: float
    reason: str
