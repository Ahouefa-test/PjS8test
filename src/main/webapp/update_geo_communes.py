import csv
import sys
import mysql.connector
import os

# Augmenter la limite de taille des champs CSV
csv.field_size_limit(10000000)

# Connexion à MySQL via Docker
conn = mysql.connector.connect(
    host="127.0.0.1",
    port=3307,
    user="clubuser",
    password="clubpass",
    database="clubsport_db",
    charset="utf8mb4"
)
cursor = conn.cursor()

# Ajouter les colonnes latitude et longitude si elles n'existent pas
try:
    cursor.execute("ALTER TABLE geographies ADD COLUMN latitude DOUBLE DEFAULT NULL")
    print("Colonne latitude ajoutée")
except:
    print("Colonne latitude existe déjà")

try:
    cursor.execute("ALTER TABLE geographies ADD COLUMN longitude DOUBLE DEFAULT NULL")
    print("Colonne longitude existe déjà")
except:
    print("Colonne longitude existe déjà")

conn.commit()

# Chemin du fichier CSV
csv_path = os.path.join(os.path.dirname(__file__), '..', '..', '..', 'sql', 'geo_communes.csv')
csv_path = os.path.normpath(csv_path)

print(f"Lecture du fichier : {csv_path}")

count = 0
errors = 0

with open(csv_path, encoding='utf-8') as f:
    reader = csv.DictReader(f, delimiter=',')
    for row in reader:
        try:
            code = row['code_commune'].strip().zfill(5)
            lat  = float(row['commune_latitude'])
            lon  = float(row['commune_longitude'])

            cursor.execute(
                "UPDATE geographies SET latitude = %s, longitude = %s WHERE code_commune = %s",
                (lat, lon, code)
            )
            count += 1

            if count % 1000 == 0:
                conn.commit()
                print(f"{count} communes mises à jour...")

        except Exception as e:
            errors += 1

conn.commit()
cursor.close()
conn.close()

print(f"Terminé ! {count} communes mises à jour, {errors} erreurs.")
