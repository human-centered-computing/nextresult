# NextResult — Gemeinsame Mensch–KI-Entwicklung der Wirkungsbewertung (Entwurf)

[English](EVALUATION_ALGORITHM.md) · [Türkçe](EVALUATION_ALGORITHM.tr.md) · [Deutsch](EVALUATION_ALGORITHM.de.md)

**Status:** Vorgeschlagenes, schrittweise verbessertes Bewertungsverfahren, **weder implementiert noch anhand realer Daten validiert**. [NextResult](README.de.md) · [Forschungsentwurf](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/article/participatory-governance-to-institutional-transformation/research-design.md) · [Datenschutzgerechte Veröffentlichung](PUBLICATION_POLICY.de.md)

## Ziel und Evidenzquellen

Prüfen, wie stark Antworten, Aufgaben, Projekte und rechtmäßig zustande gekommene Entscheidungen **das Leben von Menschen tatsächlich verbessern oder beeinträchtigen**. Fertiggestellte Verwaltungsprozesse und KI-Scores sind für sich allein keine Beweise.

| Quelle | Vorgeschlagener Inhalt | Zweck |
| --- | --- | --- |
| **NextVoice** | Einzelne Anliegen und Vorschläge sowie **individuelle menschenzentrierte Messdaten vor und nach Maßnahmen**, Erfahrungen und Einwände | Individuelle Wirkungen, Nachteile und Unterschiede |
| **NextVote — Gruppeninformation** | Befragungen definierter Gruppen, gemeinsame Fragen, Ausgangs- und Folgemessungen | Muster und Verteilung im Kollektiv, **keine verbindliche Wahl** |
| **NextVote — Entscheidung** | Berechtigung, Frage, Verfahren und rechtmäßig offenbarbares Ergebnis | Legitimation; **keine Zusammenführung geheimer individueller Stimmabgaben mit persönlichen Daten** |
| **NextTask / NextProject / institutionelle Daten** | Nachprüfbare Umsetzung, Fristen, Leistungsindikatoren, Wiederholungen und Kosten | Nachweis der Maßnahme, noch kein menschlicher Nutzen |
| **Unabhängige Prüfung und Betroffene** | Vor-Ort-Belege, Rechte, Zugänglichkeit, Gegenbelege, Beschwerden | Kritische Überprüfung der Bewertung |

## Prüfablauf

1. **Forschungsfrage gemeinsam definieren:** Betroffene Menschen, gewünschte Verbesserungen, mögliche Schäden, Rechtsgrenzen, verantwortliche Stelle und Messzeitpunkte bestimmen.
2. **Rechtmäßige, getrennte Datenerfassung:** Individuelle Angaben, Gruppenbefragungen, geheime Stimmabgaben und Verwaltungsdaten nur für zulässige Zwecke und mit entsprechenden Schutzmaßnahmen verwenden.
3. **Qualität und Herkunft:** Fragebogenversion, Stichprobe, Nichtantworten, fehlende Angaben, Auswahlverzerrung, widersprüchliche Quellen prüfen. Geheime Stimmen **niemals** mit identifizierbaren Erfahrungen verknüpfen.
4. **Ausgangslage und Vergleich:** Werte vor dem Eingriff erfassen, nach Möglichkeit Vergleichsgruppe oder Zeitreihe planen; **Vorher-Nachher-Unterschied ist kein automatischer Kausalnachweis**.
5. **KI-gestützte Analyse:** Übersetzung, qualitative Kodierung, Themenbündelung, Ausreißer und Unsicherheiten. KI unterstützt die Interpretation, entscheidet aber nicht abschließend über Grundrechte oder Wirkung.
6. **Menschliche Überprüfung:** Betroffene, Fachleute sowie Rechts-/Menschenrechtsexperten prüfen Benachteiligung, widersprechende Befunde, alternative Ursachen und Schäden; verantwortlich entscheiden Menschen.
7. **Mehrdimensionale Ergebnisse:** Zugang, Zeitaufwand, Kosten, Sicherheit, Lebensqualität, Fairness, Rechte und Dauerhaftigkeit einzeln dokumentieren. Schwere Rechteverletzungen dürfen nicht in einem Gesamtscore verschwinden.
8. **Korrektur und erneute Prüfung:** Fortsetzen, anpassen, umgestalten, pausieren oder beenden auf Grundlage berechtigter menschlicher Entscheidungen.
9. **Sichere Freigabe:** Nach [Veröffentlichungsregeln](PUBLICATION_POLICY.de.md) nur rechtmäßige, ausreichend anonymisierte/aggregierte und von Menschen genehmigte Berichte veröffentlichen.

## Vorgesehenes Daten- und Versionsmodell

- Fall-ID, Intervention, betroffene Menschen, Ausgangsdaten, Zeitraum und Ziele;
- `voice_measurement_refs`, `vote_group_survey_refs`, rechtmäßig verfügbares `vote_decision_ref`, Umsetzungs- und unabhängige Nachweise;
- `algorithm_version`, Fragebogenversion, Modell/Regel, Tests und Unsicherheit;
- menschlich geprüfte Ergebnisse je Wirkungsbereich, Schäden, Gegenpositionen, Beschwerden, Korrekturen;
- separate öffentliche Berichtskennung mit dokumentierter Datenschutzprüfung und Freigabe.

## Fortlaufende Mensch–KI-Verbesserung

1. **Auslöser:** Menschen melden neue Bedürfnisse, Fehler, Benachteiligung oder rechtliche Änderungen.
2. **Änderung beschreiben:** Ziel, Daten, erwartete Vorteile/Risiken und Versionsunterschiede dokumentieren.
3. **Unabhängig testen:** Neue Version gegen bestehendes Modell, geeignete bisher ungesehene Fälle und verschiedene betroffene Gruppen prüfen.
4. **Menschen genehmigen:** Technische Fachleute, Betroffene und Rechtsexperten entscheiden; **keine selbst genehmigte KI-Aktualisierung**.
5. **Versionieren und zurückrollen:** Umfang, Freigabe, Überwachung, Rücknahme und mögliche Neubewertung alter Ergebnisse festlegen.
6. **Erkenntnisse verantwortungsvoll teilen:** Methoden und aggregierte Prüfresultate nur soweit rechtmäßig und ohne unangemessenes Identifikationsrisiko veröffentlichen.

## Illustrativer Ablauf (keine Implementierung)

```text
Für jeden berechtigten Fall:
  Ziele und Rechte mit Betroffenen definieren
  Individuelle NextVoice-Daten und NextVote-Gruppenmessungen zulässig erheben
  Ausgangslage, Folgedaten und institutionelle Nachweise prüfen
  KI erstellt evidenzbezogene vorläufige Interpretation mit Unsicherheit
  Menschen prüfen Ursachen, Widersprüche, Verteilung und Rechte
  Bei unzureichender Evidenz keine Wirkung behaupten
  Sonst begründete, mehrdimensionale Ergebnisse und Grenzen dokumentieren
  Korrektur und Nachprüfung durch verantwortliche Personen veranlassen
  Veröffentlichung nur nach gesonderter Datenschutz- und Freigabeprüfung
```

**Grundsatz:** Ein Verfahren kann belegbare menschliche Wirkungen beurteilen helfen; es **beweist nicht automatisch einen exakten kausalen Wirkungsprozentsatz**. Verantwortung und Freigabe bleiben bei Menschen.
