#!/bin/bash
# Script de preparación para Pruebas Cruzadas (CO-01 - Responsable I3)
# 1. Actualizar rama main
git checkout main
git pull origin main

# 2. Reiniciar base de datos libreria_db con los scripts oficiales
mysql -u libreria -plibreria123 < sql/01_esquema.sql
mysql -u libreria -plibreria123 < sql/02_datos.sql
mysql -u libreria -plibreria123 < sql/03_procedimientos.sql

echo "Base de datos reiniciada y rama main actualizada. Listo para probar /venta."
