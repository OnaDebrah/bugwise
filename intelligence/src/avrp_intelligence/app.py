"""Minimal process health endpoints for the Python service boundary."""

from fastapi import FastAPI
from pydantic import BaseModel


class HealthStatus(BaseModel):
    status: str


app = FastAPI(
    title="AVRP Intelligence Service",
    version="0.1.0",
    description="Foundation shell only; no analysis workflows are implemented.",
)


@app.get("/health/live", response_model=HealthStatus, include_in_schema=False)
def live() -> HealthStatus:
    """Report that the process is serving requests."""
    return HealthStatus(status="ok")
