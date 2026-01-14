# PostgreSQL – Developer Commands

Шпаргалка для локальной работы с PostgreSQL (Docker + Spring Boot).

---

## 🐳 Docker / PostgreSQL

### Запуск всех сервисов (PostgreSQL)
docker compose up -d

### Проверка, что контейнер жив
docker ps

### Остановка сервисов (данные сохраняются)
docker compose stop

### Полная остановка (контейнеры удаляются, данные сохраняются через volume)
docker compose down

### Проверить запущенные контейнеры
docker ps

### Посмотреть логи контейнера PostgreSQL
docker logs corp-employee-postgres

### Параметры подключения (DB Viewer / DBeaver)
Host: localhost
Port: 5433 
Database: corp_employee_mirror 
Username: app 
Password: app 

