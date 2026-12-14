"""audit module of the payments service."""
import logging
from typing import Any

from payments.db import cur, params, producer

log = logging.getLogger(__name__)


def record(event):
    """Record."""
    cur.execute("INSERT INTO audit_log (event) VALUES (%s)", params)
    return None

