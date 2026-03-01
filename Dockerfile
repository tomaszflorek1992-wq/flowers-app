FROM postgres

ENV POSTGRES_PASSWORD=tomek
ENV POSTGRES_DB=projekt_kwiaty

COPY init.sql /docker-entrypoint-initdb.d/
