FROM mysql/mysql-server:latest
LABEL authors="ZinMinHtet7"
COPY test_db.sql /docker-entrypoint-initdb.d
COPY user.sql /docker-entrypoint-initdb.d
WORKDIR /tmp
ENV MYSQL_ROOT_PASSWORD root