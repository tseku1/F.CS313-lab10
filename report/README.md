
# Lab 09 — Dataflow Testing (DU Pairs) — Binary Search (Java, JUnit 5, JaCoCo)

## 1) Introduction
We apply dataflow testing to the classic iterative binary search. We identify **definition (D)** and **use (U)** points, distinguish **c-use** and **p-use**, extract **DU chains** via def-clear paths, derive **All-Defs** and **All-Uses** coverage requirements, then implement JUnit tests and verify statement/branch coverage via JaCoCo. We also seed five data-flow faults.

## 2) Control Flow Graph (CFG)
Mermaid (render in GitHub or VS Code):
```mermaid
flowchart TD
  A([start]) --> B{a==null?}
  B -- yes --> E([throw])
  B -- no --> C[low=0; high=a.length-1]
  C --> D{low<=high}
  D -- no --> Z([return -1])
  D -- yes --> F[mid=low+(high-low)/2]
  F --> G[midVal=a[mid]]
  G --> H{midVal==target?}
  H -- yes --> I([return mid])
  H -- no --> J{midVal<target?}
  J -- yes --> K[low=mid+1]
  J -- no --> L[high=mid-1]
  K --> D
  L --> D
```

## 3) Dataflow Analysis
See **report/DU_Table.md**. The key variables: `low, high, mid, midVal, a, target`.  
Def-clear paths ensure no redefinition of the variable between D and U.

- **All-Defs requirement**: For each variable definition of `low` (L15, L23), `high` (L16, L25), `mid` (L18), `midVal` (L19), there is at least one use reached by a def-clear path.
- **All-Uses requirement**: For each DU pair (D,U) for these vars (incl. p-uses in `while`/`if`), select tests that exercise at least one def-clear path.

## 4) Test Design
We target **Statement**, **Branch**, and **All-Uses** coverage. Loop touring: **0, 1, ≥2** iterations.

- **emptyArray** → 0 iterations; `low<=high` is false initially (p-use of `low`, `high`).
- **singleElementFound** → 1 iteration; hits `midVal==target` true.
- **boundaries** → finds first and last elements; exercises both update branches and c-uses of `mid` in return.
- **multipleIterations左右** → target in the middle after multiple steps; exercises `low=mid+1` and `high=mid-1` on different passes (All-Uses for `low/high`).
- **notFound** → explores both update branches then returns -1.

Each test names which DU it covers via `@DisplayName`.

## 5) How to Run
```bash
# In project root
./gradlew clean test jacocoTestReport
# or on Windows (if wrapper is created) .\gradlew.bat clean test jacocoTestReport
# If Gradle is installed system-wide:
gradle clean test jacocoTestReport
```

## 6) Coverage
- Expect **~100% statement** and **~100% branch** on `BinarySearch` with the provided tests.
- Dataflow coverage is evidenced in **report/DU_Table.md**, mapping tests ↔ DU pairs.

## 7) Fault Seeding & Detection
Five faulty variants live in `src/main/java/lab9/faults/`:

1. **UseWithoutDefinition** — uses `midVal` in a predicate before defining it → expected to **fail** compilation or tests.
2. **WrongVariable** — updates `high = mid + 1` when going right → tests like `multipleIterations左右`/`boundaries` should fail.
3. **MissingUpdate** — omits `low = mid + 1` → may loop or miscompute; tests for right-move should fail / hang (infinite loop). Guard with timeout if you add tests.
4. **DefinitionOvershadowing** — introduces `target_shadow` to change predicates subtly → wrong indices or -1; tests should fail.
5. **DeadDefinition** — writes `mid = 0` then overwrites immediately → generally benign but demonstrates dead def (no use after def). Static analyzers can flag this; coverage still passes but **dataflow smell** is present.

## 8) DU Chains (examples)
- `low@15 → p-use@17` via path `[15,17]` (no redefinition).
- `low@23 → p-use@17(next)` via loop backedge `[23,17]`.
- `high@16 → c-use@18` via `[16,18]`; `high@25 → c-use@18` via `[25,18]`.
- `mid@18 → c-use@return(21)` when `midVal==target` true.
- `midVal@19 → p-use@if(20)` or `(22)`.

## 9) Windows quick start
Use `run_tests.bat` for one‑click execution if Gradle is installed, or see `README_WINDOWS.md` for installing Gradle and running commands.

— Prepared for “Lab 09: Dataflow Testing — DU Pairs”
