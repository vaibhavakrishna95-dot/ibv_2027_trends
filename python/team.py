from dataclasses import dataclass

@dataclass(frozen=True)
class Team:
    name: str
    individual: float   # 0-5 individual productivity
    collab: float
    shared: float
    knowledge: float
    roles: float

    @property
    def enterprise(self) -> float:
        """Mirrors the weighting in Readiness.java."""
        return round((self.collab * .3 + self.shared * .3 + self.knowledge * .25 + self.roles * .15) / 5 * 100, 1)

    @property
    def gap(self) -> float:
        """Individual productivity minus enterprise readiness (higher = culture is the bottleneck)."""
        return round(self.individual / 5 * 100 - self.enterprise, 1)
