#!/usr/bin/env bash
# ─────────────────────────────────────────────────────────────────
#  ReqSpec — local startup script
#  Starts MySQL in Docker (if not already running), then runs the app.
# ─────────────────────────────────────────────────────────────────
set -e

CONTAINER_NAME="reqspec-mysql"
MYSQL_ROOT_PASSWORD="root"
MYSQL_PORT="3306"

APP_DIR="$(cd "$(dirname "$0")/reqspec" && pwd)"

# ── 1. Ensure MySQL container is running ─────────────────────────
if docker ps --format '{{.Names}}' | grep -q "^${CONTAINER_NAME}$"; then
    echo "[INFO] MySQL container '${CONTAINER_NAME}' is already running."
else
    if docker ps -a --format '{{.Names}}' | grep -q "^${CONTAINER_NAME}$"; then
        echo "[INFO] Starting existing MySQL container '${CONTAINER_NAME}'..."
        docker start "${CONTAINER_NAME}"
    else
        echo "[INFO] Creating and starting MySQL container '${CONTAINER_NAME}'..."
        docker run -d \
            --name "${CONTAINER_NAME}" \
            -e MYSQL_ROOT_PASSWORD="${MYSQL_ROOT_PASSWORD}" \
            -e MYSQL_DATABASE=reqspec_db \
            -p "${MYSQL_PORT}:3306" \
            mysql:8
    fi

    # ── 2. Wait for MySQL to be ready ────────────────────────────
    echo "[INFO] Waiting for MySQL to be ready..."
    for i in $(seq 1 30); do
        if docker exec "${CONTAINER_NAME}" mysqladmin ping -uroot -p"${MYSQL_ROOT_PASSWORD}" --silent 2>/dev/null; then
            echo "[INFO] MySQL is ready."
            break
        fi
        if [ "$i" -eq 30 ]; then
            echo "[ERROR] MySQL did not become ready in time. Check: docker logs ${CONTAINER_NAME}"
            exit 1
        fi
        sleep 2
    done
fi

# ── 3. Start the Spring Boot application ─────────────────────────
echo "[INFO] Starting ReqSpec at http://localhost:8080 ..."
echo "[INFO] Press Ctrl+C to stop."
cd "${APP_DIR}"
./mvnw spring-boot:run
