from fastapi.testclient import TestClient

from avrp_intelligence.app import app


def test_liveness_endpoint_reports_process_health() -> None:
    response = TestClient(app).get("/health/live")

    assert response.status_code == 200
    assert response.json() == {"status": "ok"}
