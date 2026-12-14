import unittest
from team import Team

class TeamTest(unittest.TestCase):
    def test_perfect_team(self):
        self.assertEqual(Team("A", 5, 5, 5, 5, 5).enterprise, 100.0)

    def test_gap_positive_when_culture_lags(self):
        self.assertGreater(Team("B", 5, 1, 1, 1, 1).gap, 0)

if __name__ == "__main__":
    unittest.main()
