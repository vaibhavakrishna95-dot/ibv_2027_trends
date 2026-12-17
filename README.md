# IBV 2027 Trends Explorery

#A small multi-language project based on the IBM IBV report *"5 trends for 2027: When momentum will compound"*.

| Part | Tech | Purpose |
|------|------|---------|
| `java/` | Java 21 (records, sealed / types, pattern-matching switch, virtual threads) | Dependency-free REST backend |
| `web/` | JavaScript, HTML, CSS | Trend explorer UI and culture readiness quiz |
| `python/` | Python 3 | Offline team analysis (individual productivity vs enterprise readiness) |

## Quick start
```bash
make test     # build + run Java and Python tests
make run      # http://localhost:8080
make report   # Python analysis on data/teams.csv
```

## API
- `GET /api/trends` – all trends
- `GET /api/trends/{id}` – one trend
- `GET /api/readiness?collab=&shared=&knowledge=&roles=` – score 0-100 (inputs 0-5)

## Status
Trend 1 has full insights; trends 2-5 have summaries only. Contributions welcome.
