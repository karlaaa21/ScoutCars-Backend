CREATE DATABASE IF NOT EXISTS scoutcars_auth_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS scoutcars_ventas_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

GRANT ALL PRIVILEGES ON scoutcars_auth_db.* TO 'root'@'%';
GRANT ALL PRIVILEGES ON scoutcars_ventas_db.* TO 'root'@'%';
FLUSH PRIVILEGES;