import requests
import time
import mysql.connector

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

# Vide la table avant de réinsérer
cursor.execute("DELETE FROM regions")

regions = [
    "Auvergne-Rhône-Alpes",
    "Bourgogne-Franche-Comté",
    "Bretagne",
    "Centre-Val de Loire",
    "Corse",
    "Grand Est",
    "Hauts-de-France",
    "Île-de-France",
    "Normandie",
    "Nouvelle-Aquitaine",
    "Occitanie",
    "Pays de la Loire",
    "Provence-Alpes-Côte d'Azur",
    "Guadeloupe",
    "Guyane",
    "La Réunion",
    "Martinique",
    "Mayotte"
]

for region in regions:
    url = f"https://nominatim.openstreetmap.org/search?q={region},France&format=json"
    response = requests.get(url, headers={"User-Agent": "ESIGELEC-PROJECT"})
    data = response.json()

    if data:
        lat = float(data[0]["lat"])
        lon = float(data[0]["lon"])
        cursor.execute(
            "INSERT INTO regions (nom, latitude, longitude) VALUES (%s, %s, %s)",
            (region, lat, lon)
        )
        print(f"✅ {region} → {lat}, {lon}")
    else:
        print(f"❌ ERREUR pour {region}")

    time.sleep(1)

conn.commit()
cursor.close()
conn.close()
print("✅ Table regions peuplée avec succès !")