FROM eloymatos/sql-server:2022

USER root
COPY --chown=mssql:root database/init.sh /docker-init/init.sh
COPY --chown=mssql:root sources/database/sql/sqlhackathon.sql /docker-init/sql/sqlhackathon.sql
COPY --chown=mssql:root sources/database/sql/INSERT.SQL /docker-init/sql/INSERT.SQL
RUN chmod 755 /docker-init/init.sh
USER mssql
