[English](README.md) · [Türkçe](README.tr.md) · [Deutsch](README.de.md) · [العربية](README.ar.md) · [Kurmancî](README.ku.md) · [Español](README.es.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md)

# NextResult — Menschenzentrierte Ergebnisse und Wirkungsnachweis

[Ablauf und Algorithmus (Englisch)](docs/WORKFLOW.md)

**NextLife-Modul.**

![NextResult: Bewertet Nutzen und Schäden](assets/module-cover.webp)

## Rolle in NextLife

Bewertet anhand von Rückmeldungen und weiteren Nachweisen, welchen Nutzen und welche Schäden Menschen erfahren.

### Umfang und Schutzmaßnahmen

Vergleicht Ausgangslage und spätere Ergebnisse und berücksichtigt Nachteile und Unsicherheit. Der Abschluss einer Arbeit ist für sich genommen kein Nachweis des Nutzens.

## Zugehörige Module

- [NextReport](https://github.com/human-centered-computing/nextreport/blob/main/README.de.md) · Berichtet über freigegebene Erkenntnisse, ohne vertrauliche Details offenzulegen.
- [NextAudit](https://github.com/human-centered-computing/nextaudit/blob/main/README.de.md) · Prüft Nachweise und die jeweils konkrete Fassung unabhängig. Es trifft keine Freigabeentscheidungen.
- [NextApproval](https://github.com/human-centered-computing/nextapproval/blob/main/README.de.md) · Dokumentiert die Entscheidung der befugten Person zur geprüften Projektfassung.
- [NextVoice](https://github.com/human-centered-computing/nextvoice/blob/main/README.de.md) · Sammelt individuelle Rückmeldungen und persönliche Erfahrungen und verfolgt sie weiter.

## Vorhandene Dokumentation

> Dieses private Repository wurde anhand der Framework-Spezifikation eingerichtet. Implementierung, Veröffentlichung und Betriebsreife erfordern eine gesonderte Prüfung. Originalmaterial und Historie bleiben im Framework erhalten.
>
> [Quellspezifikation](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextResult/README.de.md) · [Planung und Analyse](https://github.com/human-centered-computing/nextroadmap/tree/main/NextResult)

> **Lokalisierungsstandard:** Englisch ist die maßgebliche Standard- und Ausweichsprache; Deutsch, Türkisch und Arabisch sind obligatorische auswählbare Übersetzungen. Bestehende zusätzliche Sprachen können beibehalten werden. Siehe [HCC-Richtlinie](https://github.com/human-centered-computing/.github/blob/main/POLICIES.md#10-multilingual-and-universal-design).

**Zweck:** NextResult ist ein geplantes NextLife-Anwendungsmodul, das die **tatsächlichen Auswirkungen** von Rückmeldungen, Entscheidungen, Aufgaben, Projekten und partizipativen Abstimmungen auf Menschen untersucht, evidenzbasiert dokumentiert und die verantwortliche Überprüfung unterstützt. Entscheidend ist nicht nur „Wurde die Maßnahme erledigt?“, sondern **„Was hat sich für die Betroffenen verbessert, wurden Rechte geschützt und wer könnte Schaden erlitten haben?“**

**Status:** Bisher nur Konzept und Dokumentation; noch kein laufender Dienst, keine Datenbank, API oder automatische Integration.

## Modulbeziehungen

![NextResult: Bewertet Nutzen und Schäden. Freigegebene Befunde.](assets/module-relationships.de.svg)

## Repository und Modulabhängigkeiten

- **Eigenständiges Produkt-Repository:** [NextResult](https://github.com/human-centered-computing/nextresult)
- [Framework-Repository-Katalog](https://github.com/human-centered-computing/nextlife-framework/blob/main/README.de.md)

**Verbundene Module und Repositories (Entwurfsreferenzen, kein Nachweis laufender Integrationen):**

- [NextVoice](https://github.com/human-centered-computing/nextvoice) · [Framework-Spezifikation](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVoice/README.de.md)
- [NextVote](https://github.com/human-centered-computing/nextvote) · [Framework-Spezifikation](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVote/README.de.md)
- [NextProject](https://github.com/human-centered-computing/nextproject) · [Framework-Spezifikation](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextProject/README.de.md)
- [NextAudit](https://github.com/human-centered-computing/nextaudit) · [Framework-Spezifikation](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAudit/README.de.md)

## Tätigkeiten sind keine nachgewiesenen Wirkungen

- **Tätigkeit:** Antworten, abstimmen, Aufgaben verteilen oder Projekte starten.
- **Output:** Antwort zugestellt, Aufgabe abgeschlossen, Produkt oder Maßnahme bereitgestellt.
- **Menschliches Ergebnis:** Probleme werden nachweislich verringert, Menschen erhalten gerechteren Zugang, Belastungen sinken oder Rechte werden besser geschützt.
- **Mögliche negative Folgen:** Ausschluss von Gruppen, Datenschutzverletzungen, Ungleichheit oder neue Belastungen.

**Zahlen abgeschlossener Aufgaben, Projekte oder Abstimmungen belegen allein keinen menschlichen Nutzen.** Fehlende Ausgangsdaten, Messgrenzen und alternative Erklärungen sind offen zu benennen.

## Stellung im NextLife-System

```text
NextVoice: individuelle Rückmeldungen + menschenzentrierte Messungen
  └─ Drei getrennte Bewertungen tatsächlicher Rückmeldungen:
       1. Antwort / Information
       2. Bei Bedarf NextTask-Aufgabe
       3. Bei Bedarf genehmigtes NextProject-Vorhaben

NextVote (separat): Gruppenbefragung + zulässige Abstimmung
NextTask / NextProject: überprüfbare Umsetzungsbelege
                       ↓
NextResult: rechtmäßige, methodisch begründete Evidenzverknüpfung
  individuelle Erfahrungen + Gruppenwerte + Verwaltungsdaten
  KI-gestützte Analyse → menschliche Prüfung von Nutzen/Rechten/Schäden
  genehmigte Algorithmusversion → Unsicherheit und Nachprüfung
                       ↓
Geschützter Fallbericht → Datenschutzprüfung → sicherer öffentlicher Bericht
                       ↘ Rückmeldung an Betroffene und Institutionen
```

**NextResult ist keine automatisch für jede Rückmeldung erzeugte vierte Maßnahme.** Die ursprünglichen drei Wirkungsdimensionen (Antwort, gegebenenfalls Aufgabe, gegebenenfalls Projekt) bleiben bestehen. NextResult bewertet die daraus entstandenen Resultate abhängig von Bedeutung, Risiken und verfügbarer Evidenz.

## Mensch–KI-Verfahren mit NextVoice- und NextVote-Evidenz

**NextVoice erfasst zwei Arten individueller Daten:** Anliegen und Lösungsvorschläge **sowie menschenzentrierte Ausgangs- und Folgemessungen**, Erfahrungen, Belastungen, Zugänglichkeit, Rechte und Schäden. **NextVote arbeitet in zwei Modi:** gemeinsame Informationen von definierten Gruppen erheben **oder** unter rechtlicher und institutioneller Befugnis Stimmen beziehungsweise Entscheidungen einholen. Nachprüfbare Nachweise von NextTask, NextProject und zuständigen Stellen ergänzen die Daten.

NextResult prüft diese Quellen **nur soweit rechtmäßig und methodisch sinnvoll**. Gruppenbefragungen sind keine automatisch bindenden Wahlen, geheime Einzelstimmen dürfen nicht mit identifizierbaren Erfahrungen verbunden werden. Auswahlverzerrungen und fehlende Antworten sind offenzulegen.

Das vorgeschlagene [gemeinsam von Menschen und KI verbesserte Bewertungsverfahren](EVALUATION_ALGORITHM.de.md) sieht vor: mit Betroffenen Ziele festlegen → Evidenz zulässig erheben und prüfen → KI-gestützte vorläufige Analyse → unabhängige menschliche Rechte-/Schadensprüfung → mehrdimensionale Ergebnisse und Unsicherheit → Korrekturen und Nachprüfung → Versionsvergleich, Tests, **menschliche Freigabe** und Rollback. **Keine autonom durch KI genehmigten Änderungen.**

Ein KI-Score beweist keinen Nutzen. Ausgangslage, geeignete Vergleiche, Erfahrungsberichte, abweichende Ergebnisse, Schäden und unabhängige Überprüfung sind maßgeblich. Öffentliche Resultate unterliegen zusätzlich einer eigenständigen Anonymisierungs- und Rechtsprüfung.

## Vorgeschlagener Prüfablauf

1. **Ursprung verknüpfen:** Rückmeldung, Abstimmung, Aufgabe oder Projekt und die rechtlich verantwortliche Stelle erfassen.
2. **Menschliche Ziele bestimmen:** Betroffene Gruppen, Verbesserungsbedarf, erwartete Ergebnisse und mögliche Schäden definieren.
3. **Ausgangslage belegen:** Bedingungen **vor** der Maßnahme nachvollziehbar und rechtmäßig dokumentieren; fehlende Daten offenlegen.
4. **Belege sammeln:** Geeignete Verwaltungsdaten und freiwillige, zugängliche Erfahrungen betroffener Menschen unter Datenschutz- und Einwilligungsbedingungen auswerten.
5. **Überprüfen:** Nutzen, Vergleichsdaten, Verteilungseffekte, Grundrechte, alternative Ursachen, Schäden und Unsicherheit durch verantwortliche Menschen beurteilen lassen.
6. **Zurückmelden:** Begründete Entscheidung dokumentieren: **fortsetzen, korrigieren, neu gestalten, pausieren oder beenden**; Zuständigkeit und erneuten Prüftermin bestimmen.

**Menschenrechte sind verbindliche Grenzen, keine Punkte, die ein hoher Gesamtnutzen ausgleichen kann.** KI darf unterstützend analysieren, aber nicht abschließend über Rechte oder institutionelle Befugnisse entscheiden.

## Vorgeschlagenes Ergebnismodell

- `result_id`, `source_type`, `source_id` und Verknüpfungen zu Rückmeldung, Abstimmung, Aufgabe oder Projekt;
- zuständige Institution, verantwortliche Person, betroffene Gruppen und Berechtigungen;
- Zielzustand, Ausgangsdaten, Indikatoren und Prüfzeitraum;
- nachvollziehbare Datenquellen, Methoden, Erfahrungen, Einschränkungen und Unsicherheit;
- Menschenrechts-, Barrierefreiheits- und Gleichbehandlungsprüfung sowie dokumentierte Schäden und Widersprüche;
- menschliche Bewertung, Begründung, Korrekturmaßnahmen und erneuter Prüftermin;
- Datenschutz, Aufbewahrung, Audit-Verlauf und zulässige Veröffentlichung.

Mögliche Zustände sind **nicht geprüft**, **Prüfung geplant**, **in Prüfung**, **unzureichende Belege**, **Verbesserung gestützt**, **gemischte Ergebnisse**, **Schaden gestützt** und **erneute Prüfung erforderlich**.

## Öffentliche, anonymisierte menschliche Ergebnisse

NextResult soll **zwei technisch getrennte Datenbereiche** verwalten: (1) vertrauliche Fallbewertungen, personenbezogene Daten und Belege mit beschränktem Zugang; (2) rechtmäßig freigegebene **hinreichend anonymisierte oder sicher aggregierte Berichte**. Öffentliche Kennungen dürfen weder auf interne Feedback-/Projektkennungen noch auf Personen oder geheime Einzelstimmen schließen lassen.

**Freigabeprozess:** Rechtlicher Zweck und Zuständigkeit → Datenminimierung → Re-Identifizierungs- und Verknüpfungsrisiko prüfen (auch kleine Gruppen und verschiedene Berichtsversionen) → Aggregation/Verallgemeinerung/Unterdrückung → fachliche und menschenrechtliche Prüfung → **verantwortliche menschliche Freigabe** → versionierte Veröffentlichung und Einspruch/Korrektur. Wenn hinreichende Anonymität nicht erreicht werden kann, **keinen Einzelfall öffentlich machen**. Die Entfernung von Namen oder Hashes allein genügt nicht.

**Regeln:** [PUBLICATION_POLICY.de.md](PUBLICATION_POLICY.de.md) · [EN](PUBLICATION_POLICY.de.md) · [TR](PUBLICATION_POLICY.tr.md). Eine tatsächliche Veröffentlichungsfunktion existiert noch nicht.

## Zuständigkeiten und mögliche Integrationen

| Modul | Aufgabe |
| --- | --- |
| Geplantes **NextVoice** | Rückmeldungen erfassen und zulässige Ergebnisse an die Beteiligten zurückmelden |
| [NextVote](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVote/README.de.md) | Konsultation und zulässige Abstimmungen bei Wahrung des Wahlgeheimnisses |
| [NextTask](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextTask/README.de.md) | Einzelaufgaben und Nachweis ihrer Durchführung |
| [NextProject](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextProject/README.de.md) | Institutionelle Transformationsprojekte planen und steuern |
| **NextResult** | Menschliche Wirkungen, Belege, Schäden und die verantwortliche Überprüfung zusammenführen |
| [NextReport](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextReport/README.de.md), [NextLog](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextLog/README.de.md), [NextApproval](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextApproval/README.de.md) | Künftig Berichte, Audit-Trail und formale Freigaben unterstützen |

## Wissenschaftlicher Kontext

Grundsatzfragen und Vorlagen werden im Diskussionsthema [Menschenzentrierte Wirkungsbewertung](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/discussions/human-centered-impact-assessment/README.de.md) und in dessen [Fallvorlage](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/discussions/human-centered-impact-assessment/ASSESSMENT_TEMPLATE.de.md) entwickelt. Der [geplante gemeinsame Artikel von Murat und İbrahim](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/article/participatory-governance-to-institutional-transformation/README.de.md) kann diese Architektur untersuchen, ohne eine bereits validierte Software oder Wirkung zu behaupten.

Wissenschaftliche Diskussionen verbleiben in NextAgora; die operative Implementierung wird hier dokumentiert. Neue Unterordner benötigen eine eigene erklärende README und einen Verweis in der übergeordneten Dokumentation. Datenschutz, Teilnahme, Einspruch und menschliche Aufsicht bleiben verbindlich.

**Nächster Schritt:** Gemeinsam mit Betroffenen, Institutionen und Rechtsexperten ein Ergebnismodell, eine zulässige Evaluationsmethodik und Verantwortlichkeiten entwickeln, bevor eine begrenzte Pilotimplementierung begonnen wird.

[NextLife](https://github.com/human-centered-computing/nextlife-framework/blob/main/README.de.md) · [Wirkungsbewertung in NextAgora](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/discussions/human-centered-impact-assessment/README.de.md)

## 2026-12-01 local pilot

Local pilot receives invitation/owner self-report events from the designated nextvoice-result-writer client only, with institution/audience/operation checks. It provides transparent distributions and response coverage. Self-report is not independently verified human benefit. Raw owner identity and internal notes are excluded. See [implementation boundary and Docker commands](IMPLEMENTATION.md). Earlier framework planning remains historical; independent production review is pending.
