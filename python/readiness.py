"""Compare teams on individual productivity vs enterprise readiness.

Usage: python python/readiness.py [data/teams.csv]
"""
import sys
from statistics import mean
from loader import load_teams

def main(path="data/teams.csv"):
    teams = load_teams(path)
    print(f"{'Team':<12}{'Indiv%':>8}{'Enterprise':>12}{'Gap':>8}")
    for t in sorted(teams, key=lambda t: -t.gap):
        print(f"{t.name:<12}{t.individual / 5 * 100:>8.1f}{t.enterprise:>12}{t.gap:>8}")
    print(f"\nAverage enterprise readiness: {mean(t.enterprise for t in teams):.1f}")
    print("Largest gap = fast individuals, weak shared outcomes -> culture is the speed limit.")

if __name__ == "__main__":
    main(*sys.argv[1:2])
