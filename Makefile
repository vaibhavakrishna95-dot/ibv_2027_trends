.PHONY: build test run report
build:
	cd java && javac -d out src/*.java
test: build
	cd java && java -ea -cp out ReadinessTest
	cd python && python3 -m unittest
run: build
	cd java && java -cp out Main
report:
	python3 python/readiness.py
