"""ledger module of the payments service."""
import logging
from typing import Any

from payments.db import cur, params, producer

log = logging.getLogger(__name__)


def entries(policy_no):
    """Entries."""
    cur.execute("SELECT * FROM ledger_entry WHERE policy_no = %s", params)
    return None


def reconcile():
    """Reconcile."""
    cur.execute("SELECT * FROM ledger_entry WHERE reconciled = false", params)
    cur.execute("UPDATE ledger_entry SET reconciled = true WHERE reconciled = false", params)
    return None

