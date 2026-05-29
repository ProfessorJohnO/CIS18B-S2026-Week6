# Week 6 Mini Assignments – Generics and Pattern-Driven API Design

## Overview
This project consists of 7 mini-assignments demonstrating Java generics, wildcard usage, type inference, type erasure, and pattern-based API design (Observer and Abstract Factory).

---

## Status
All mini assignments (mini01–mini07):
- Compile successfully
- Run successfully
- Produce expected output where applicable

---

## How to Run

### Compile
javac edu/norcocollege/cis18b/week6/mini0*/\*.java

### Run each mini demo

java edu.norcocollege.cis18b.week6.mini01.GenericBoxDemo  
java edu.norcocollege.cis18b.week6.mini02.TypeInferenceUtilitiesDemo  
java edu.norcocollege.cis18b.week6.mini03.WildcardsPecsClinic  
java edu.norcocollege.cis18b.week6.mini04.TypeErasureLab  
java edu.norcocollege.cis18b.week6.mini05.RestrictionsWorkaroundsDemo  
java edu.norcocollege.cis18b.week6.mini06.GenericObserverDemo  
java edu.norcocollege.cis18b.week6.mini07.GenericAbstractFactoryDemo  

---

## Notes
- No raw types were used (except where required by design constraints).
- All generics follow type-safe design principles.
- Wildcards follow PECS (Producer Extends, Consumer Super).
- Mini07 includes JUnit tests for validation.

---

## Summary of Concepts Covered
- Generic classes and methods
- Type inference
- Wildcards and PECS
- Type erasure behavior
- Generic constraints and workarounds
- Observer pattern with generics
- Abstract factory with generic product families