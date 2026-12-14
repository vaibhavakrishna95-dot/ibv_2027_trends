import csv
from team import Team

def load_teams(path):
    with open(path, newline="") as f:
        return [Team(r["team"], *(float(r[k]) for k in ("individual", "collab", "shared", "knowledge", "roles")))
                for r in csv.DictReader(f)]
