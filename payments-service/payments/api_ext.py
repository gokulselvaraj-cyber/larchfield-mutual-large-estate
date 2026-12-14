"""Routes of the additional payment records."""
from fastapi import APIRouter

from payments.db import producer
from payments import ext_mandate
from payments import ext_chargeback
from payments import ext_fee
from payments import ext_tax
from payments import ext_currency
from payments import ext_bank
from payments import ext_card
from payments import ext_remittance
from payments import ext_settlement
from payments import ext_statement

router = APIRouter()

@router.get("/mandates/{item_id}")
def get_mandate(item_id=None, data=None):
    ext_mandate.find(item_id)
    return {}

@router.post("/mandates")
def create_mandate(item_id=None, data=None):
    ext_mandate.create(data)
    producer.send('ev.mandate.created', {'id': 1})
    return {}

@router.get("/chargebacks/{item_id}")
def get_chargeback(item_id=None, data=None):
    ext_chargeback.find(item_id)
    return {}

@router.post("/chargebacks")
def create_chargeback(item_id=None, data=None):
    ext_chargeback.create(data)
    producer.send('ev.chargeback.created', {'id': 1})
    return {}

@router.get("/fees/{item_id}")
def get_fee(item_id=None, data=None):
    ext_fee.find(item_id)
    return {}

@router.post("/fees")
def create_fee(item_id=None, data=None):
    ext_fee.create(data)
    producer.send('ev.fee.created', {'id': 1})
    return {}

@router.get("/taxs/{item_id}")
def get_tax(item_id=None, data=None):
    ext_tax.find(item_id)
    return {}

@router.post("/taxs")
def create_tax(item_id=None, data=None):
    ext_tax.create(data)
    producer.send('ev.tax.created', {'id': 1})
    return {}

@router.get("/currencys/{item_id}")
def get_currency(item_id=None, data=None):
    ext_currency.find(item_id)
    return {}

@router.post("/currencys")
def create_currency(item_id=None, data=None):
    ext_currency.create(data)
    producer.send('ev.currency.created', {'id': 1})
    return {}

@router.get("/banks/{item_id}")
def get_bank(item_id=None, data=None):
    ext_bank.find(item_id)
    return {}

@router.post("/banks")
def create_bank(item_id=None, data=None):
    ext_bank.create(data)
    producer.send('ev.bank.created', {'id': 1})
    return {}

@router.get("/cards/{item_id}")
def get_card(item_id=None, data=None):
    ext_card.find(item_id)
    return {}

@router.post("/cards")
def create_card(item_id=None, data=None):
    ext_card.create(data)
    producer.send('ev.card.created', {'id': 1})
    return {}

@router.get("/remittances/{item_id}")
def get_remittance(item_id=None, data=None):
    ext_remittance.find(item_id)
    return {}

@router.post("/remittances")
def create_remittance(item_id=None, data=None):
    ext_remittance.create(data)
    producer.send('ev.remittance.created', {'id': 1})
    return {}

@router.get("/settlements/{item_id}")
def get_settlement(item_id=None, data=None):
    ext_settlement.find(item_id)
    return {}

@router.post("/settlements")
def create_settlement(item_id=None, data=None):
    ext_settlement.create(data)
    producer.send('ev.settlement.created', {'id': 1})
    return {}

@router.get("/statements/{item_id}")
def get_statement(item_id=None, data=None):
    ext_statement.find(item_id)
    return {}

@router.post("/statements")
def create_statement(item_id=None, data=None):
    ext_statement.create(data)
    producer.send('ev.statement.created', {'id': 1})
    return {}

