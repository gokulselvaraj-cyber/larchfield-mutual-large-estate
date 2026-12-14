"""Celery tasks and their beat schedule."""
from celery import Celery
from celery.schedules import crontab

from payments import ledger, payments

app = Celery("payments", broker="redis://redis:6379/0")


@app.task
def reconcile_ledger():
    ledger.reconcile()
    payments.sweep()
    return None

@app.task
def nightly_task_1():
    payments.sweep()
    return None

@app.task
def nightly_task_2():
    payments.sweep()
    return None


app.conf.beat_schedule = {
    "reconcile_ledger": {"task": "payments.tasks.reconcile_ledger", "schedule": crontab(hour=3, minute=15)},
    "nightly_task_1": {"task": "payments.tasks.nightly_task_1", "schedule": crontab(hour=4, minute=0)},
    "nightly_task_2": {"task": "payments.tasks.nightly_task_2", "schedule": crontab(hour=5, minute=5)},
}
