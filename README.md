# Red-Nosed Reports

Safety check for reactor level reports. Determines which reports are safe based on monotonic levels with controlled differences.

## Rules
- Levels must be strictly increasing OR strictly decreasing
- Adjacent levels must differ by 1-3 units

## Run
```bash
javac Check.java
java Check
