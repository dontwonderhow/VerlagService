# Programmieraufgabe

Es soll ein Prototyp einer Verlagsverwaltung mit IntelliJ erstellt werden. Bei Bedarf bitte um Präzisierung der Anforderungen.

Die Lösung sollte folgende Kriterien erfüllen:

- Sauberer Code
- Relevante Dokumentation
- Robustheit
- Modularität

Die Lösung soll abschließend kurz präsentiert werden.

## Kundenanforderungen

Ein Verlag hat mehrere Bücher, jedem Buch ist ein Autor zugeordnet. Der Prototyp soll die folgenden Funktionen bieten:

- Auflisten aller Verlage
- Auflisten aller Bücher
- Auflisten aller Autoren
- Auflisten eines Verlags mit allen Büchern und zugehörigen Autoren

Die Daten werden vorerst in Textdateien gespeichert und folgen folgendem Aufbau:

**Verlag.txt**
```
verlagID;Verlagname
```

**Buch.txt**
```
buchID;Titel;Preis;ISBN;verlagID
```

**Autor.txt**
```
autorID; Vorname;Name;buchID
```

**Da die künftige Speichertechnologie noch unbekannt ist, besteht die Hauptanforderung darin, die Textdateien zu importieren und sie innerhalb der Software zu verwenden, anstatt Datenbankverbindungen zu nutzen.**

Weitere Hinweise:
- Die Anwendung soll als Microservice mit dem Spring Boot Framework implementiert werden.
- Die *spätere* Implementierung soll nicht mehr auf Textdateien, sondern auf einer Datenbank basieren.
- Es soll sichergestellt sein, dass durch spätere Anpassungen keine Fehler eingeschleust werden.