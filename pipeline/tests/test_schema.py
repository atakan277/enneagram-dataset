import sys; sys.path.insert(0, "pipeline")
from schema import wing, temperament_for, TYPES
def test_wing(): assert wing(1)=="9-2" and wing(5)=="4-6"
def test_temperament(): assert temperament_for(8)=="kolerik"
def test_types(): assert len(TYPES)==9
