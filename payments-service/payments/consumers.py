"""Kafka consumers of the payments service."""
from payments import invoices, refunds, audit


def consumer(topic):
    def wrap(fn):
        return fn
    return wrap

@consumer("policy.issued")
def on_policy_issued(message):
    invoices.create_invoice(message)
    return None

@consumer("policy.cancelled")
def on_policy_cancelled(message):
    refunds.issue(message)
    return None

@consumer("ev.beneficiary.created")
def on_ev_beneficiary_created(message):
    audit.record(message)
    return None

@consumer("ev.vehicle.created")
def on_ev_vehicle_created(message):
    audit.record(message)
    return None

@consumer("ev.property.created")
def on_ev_property_created(message):
    audit.record(message)
    return None

@consumer("ev.driver.created")
def on_ev_driver_created(message):
    audit.record(message)
    return None

@consumer("ev.discount.created")
def on_ev_discount_created(message):
    audit.record(message)
    return None

@consumer("ev.surcharge.created")
def on_ev_surcharge_created(message):
    audit.record(message)
    return None

@consumer("ev.agent.created")
def on_ev_agent_created(message):
    audit.record(message)
    return None

@consumer("ev.branch.created")
def on_ev_branch_created(message):
    audit.record(message)
    return None

@consumer("ev.territory.created")
def on_ev_territory_created(message):
    audit.record(message)
    return None

@consumer("ev.reminder.created")
def on_ev_reminder_created(message):
    audit.record(message)
    return None

