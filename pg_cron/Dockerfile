FROM postgres:13

RUN apt-get update && \
    apt-get install -y postgresql-13-cron && \
    rm -rf /var/lib/apt/lists/*

RUN echo "shared_preload_libraries = 'pg_cron'" >> /usr/share/postgresql/postgresql.conf.sample
