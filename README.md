# Telefonbuch mit Exceptions und Sortierung

Ein Telefonbuch in Java, das Einträge aus einer Textdatei einliest, alphabetisch sortiert ausgibt und Telefonnummern über die Konsole nachschlägt. Fehler wie ein volles Telefonbuch oder ein unbekannter Name werden über eigene Exceptions gemeldet.

Entstanden als **Übung 05** in der Lehrveranstaltung *Objektorientiertes Softwaredesign (OOS)* an der FH Hagenberg, WS 2026/27. Thema der Übung: **Ausnahmebehandlung und Interfaces**.

## Worum es geht

Die Übung baut auf einer vorgegebenen Telefonbuch-Klasse auf, die in zwei Schritten erweitert wurde:

1. **Fehlerbehandlung mit Exceptions:** Fehlerfälle werden über zwei eigene Exception-Klassen gemeldet. Das Testprogramm fängt sie ab und gibt verständliche Meldungen aus.
2. **Sortierfunktion:** Die Einträge lassen sich alphabetisch nach Namen sortieren. Dafür implementiert `Entry` das Interface `Comparable`.

## Fehlerbehandlung

| Situation                               | Reaktion |
|-----------------------------------------|----------|
| Eintragen in ein volles Telefonbuch     | `enter()` wirft eine `OverflowException`. Die Meldung enthält die maximale Kapazität. |
| Eintragen eines schon vorhandenen Namens | `enter()` liefert `false`, der bestehende Eintrag bleibt unverändert. |
| Nachschlagen eines unbekannten Namens   | `lookup()` wirft eine `NameNotFoundException` mit dem gesuchten Namen. |
| Datei `phonebook.txt` fehlt             | `PhoneBookSample` fängt die `FileNotFoundException` ab und meldet es auf der Konsole. |

Beide eigenen Exceptions erben von `Exception` und sind damit **geprüfte Ausnahmen** (checked exceptions). Der Compiler erzwingt, dass jeder Aufrufer von `enter()` und `lookup()` sie entweder abfängt oder mit `throws` weitergibt. Ein Fehlerfall kann so nicht unbemerkt übergangen werden.

## Sortierung

`Entry` implementiert `Comparable`. Die Methode `compareTo()` vergleicht zwei Einträge über ihren Namen mit `String.compareTo()`.

`sortEntries()` sortiert mit `Arrays.sort(entries, 0, nEntries)` nur den belegten Teil des Arrays. Die restlichen Plätze sind `null`, und ein Vergleich mit `null` würde eine `NullPointerException` auslösen.

`String.compareTo()` vergleicht die Unicode-Werte der Zeichen. Umlaute landen deshalb hinter allen Buchstaben ohne Umlaut: Ein Name wie „Müller“ würde nach „Mz…“ einsortiert. Für eine Sortierung nach deutschen Regeln wäre `java.text.Collator` nötig.

## Beispiel

Inhalt von `phonebook.txt` (Name und Nummer, durch Leerzeichen getrennt):

```
Maier 8768878
Maier 5432343
Meier 6562332
Fischer 8586905
Weber 6726621
Müller 8289622
Schmidt 8091644
Schneider 9015095
```

Konsolenausgabe von `PhoneBookSample`. Der doppelte Name „Maier“ wird abgelehnt, die übrigen Einträge erscheinen sortiert:

```
Maier´s name is already inside the phonebook!
Fischer 8586905
Maier 8768878
Meier 6562332
Müller 8289622
Schmidt 8091644
Schneider 9015095
Weber 6726621

Name (or 'X' to quit): Maier
Phone number = 8768878
Name (or 'X' to quit): Huber
Huber can´t be found!
Name (or 'X' to quit): X
```

## Aufbau

```mermaid
classDiagram
    class PhoneBook {
        -Entry[] entries
        -int nEntries
        PhoneBook(size)
        enter(name, phone) boolean
        lookup(name) int
        sortEntries()
        toString() String
    }
    class Entry {
        -String name
        -int phone
        Entry(name, phone)
        +getName() String
        +getPhone() int
        +compareTo(Object) int
        +toString() String
    }
    class Comparable {
        <<interface>>
        compareTo(Object) int
    }
    class OverflowException {
        -int stackSize
        +getStackSize() int
    }
    class NameNotFoundException
    class Exception
    class PhoneBookSample {
        main()
    }

    PhoneBook o-- Entry : entries
    Comparable <|.. Entry
    Exception <|-- OverflowException
    Exception <|-- NameNotFoundException
    PhoneBook ..> OverflowException : wirft
    PhoneBook ..> NameNotFoundException : wirft
    PhoneBookSample ..> PhoneBook : verwendet
```

**Information Hiding:** Die Felder von `Entry` sind `private final`, ein Eintrag lässt sich nach dem Erzeugen also nicht mehr ändern. Gelesen werden Name und Nummer nur über Getter. Auch die Felder von `PhoneBook` sind privat. Die Klassen selbst sind paketsichtbar (ohne `public`) und nur innerhalb des Pakets `phonebook` verwendbar.

## Projektstruktur

```
PhoneBook/
├── src/at/fhooe/sail/oos/ex05/
│   ├── io/
│   │   ├── In.java                    vorgegebene Ein-/Ausgabeklassen, nicht mehr verwendet
│   │   └── Out.java
│   └── phonebook/
│       ├── Entry.java
│       ├── PhoneBook.java
│       ├── OverflowException.java
│       ├── NameNotFoundException.java
│       ├── PhoneBookSample.java       Testprogramm
│       └── PhoneBookTest.java         JUnit-Tests
└── phonebook.txt                      Beispieldaten
```

## Voraussetzungen

- **JDK 25** oder neuer. `PhoneBookSample` nutzt die vereinfachte `main`-Methode ohne `String[] args` und die Klasse `IO`. Beides ist erst ab Java 25 final.
- **JUnit 5** für die Tests. Die Bibliothek ist in der Projektdatei eingetragen, aber nicht im Repository enthalten. Meldet IntelliJ nach dem Klonen, dass JUnit fehlt, auf **Add JUnit 5 to classpath** bzw. **Fix** klicken.
- IntelliJ IDEA (empfohlen, die Projektdatei ist enthalten)

## Ausführen

Das Programm liest `phonebook.txt` aus dem aktuellen Arbeitsverzeichnis. Es muss deshalb aus dem Projektordner gestartet werden.

**In IntelliJ IDEA:** Projekt öffnen, `PhoneBookSample` öffnen und über den grünen Pfeil neben `main` starten. IntelliJ verwendet den Projektordner standardmäßig als Arbeitsverzeichnis.

**Über die Kommandozeile** (im Projektordner, ohne die Testklasse):

```bash
# macOS / Linux
javac -d out $(find src -name "*.java" ! -name "*Test.java")
java -cp out at.fhooe.sail.oos.ex05.phonebook.PhoneBookSample
```

```powershell
# Windows PowerShell
javac -d out (Get-ChildItem -Recurse src -Filter *.java | Where-Object Name -notlike "*Test.java").FullName
java -cp out at.fhooe.sail.oos.ex05.phonebook.PhoneBookSample
```

**Bedienung:** Einen Namen eingeben und mit **Enter** bestätigen. **X** und **Enter** beendet das Programm.

## Tests

`PhoneBookTest` prüft `enter()`, `lookup()` und `sortEntries()` mit JUnit 5, insgesamt 5 Tests. Jeder Test startet mit einem leeren Telefonbuch der Kapazität 3.

| Test                                           | geprüft wird |
|------------------------------------------------|--------------|
| `enterAndLookup`                               | Eintragen und anschließendes Nachschlagen eines Namens |
| `enterDuplicateReturnsFalse`                   | Ein doppelter Name wird abgelehnt, die ursprüngliche Nummer bleibt erhalten |
| `enterIntoFullBookThrowsOverflowException`     | Überlauf beim Eintragen in ein volles Telefonbuch |
| `lookupMissingNameThrowsNameNotFoundException` | Suche nach einem nicht vorhandenen Namen |
| `sortEntriesSortsByName`                       | alphabetische Sortierung, geprüft über `toString()` |

**Ausführen in IntelliJ:** `PhoneBookTest` öffnen und über den grünen Pfeil neben der Klasse starten.

## Dokumentation

Alle Klassen im Paket `phonebook` außer der Testklasse sind mit Javadoc dokumentiert.

## Eigene Arbeit und Vorgaben

Von der Lehrveranstaltung bereitgestellt wurden:
- die Klassen `PhoneBook` und `Entry` sowie das Testprogramm `PhoneBookSample` in einer Ausgangsversion ohne Exceptions und ohne Sortierung
- die Ein-/Ausgabeklassen `In` und `Out` (Hanspeter Mössenböck, Universität Linz)

Selbst umgesetzt wurden:
- die Exception-Klassen `OverflowException` und `NameNotFoundException`
- die Fehlerbehandlung mit Exceptions in `enter()` und `lookup()`
- die Umstellung von `PhoneBookSample` auf `Scanner` und `IO` statt `In` und `Out`, inklusive Abfangen aller Fehlerfälle
- `toString()` in `PhoneBook` und `Entry` sowie die Sichtbarkeiten (Information Hiding)
- das Interface `Comparable` in `Entry` und die Methode `sortEntries()`
- die Testklasse `PhoneBookTest`
- die Javadoc-Dokumentation

## Autor

Eric Keplinger, FH Hagenberg
