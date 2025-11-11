
# DU Pair Table (BinarySearch.indexOf)

| № | Var      | Definition (line) | Use (line) | Use type | Def-clear path (sketch) | Test ID(s) | Coverage |
|---|----------|-------------------|------------|----------|--------------------------|------------|----------|
| 1 | low      | 15                | 17         | p-use    | 15 → 17                  | emptyArray, multipleIterations左右 | ✅ |
| 2 | high     | 16                | 17         | p-use    | 16 → 17                  | emptyArray, multipleIterations左右 | ✅ |
| 3 | low      | 15/23             | 18         | c-use    | 15 → 18 (1st iter); 23 → 18 (next iters) | multipleIterations左右, boundaries | ✅ |
| 4 | high     | 16/25             | 18         | c-use    | 16 → 18; 25 → 18         | multipleIterations左右, boundaries | ✅ |
| 5 | mid      | 18                | 19         | c-use    | 18 → 19                  | all tests with loop≥1             | ✅ |
| 6 | a        | param             | 16,19      | c-use    | entry → 16 → 19          | all tests                         | ✅ |
| 7 | midVal   | 19                | 20,22      | p-use    | 19 → 20/22               | singleElementFound, multipleIterations左右, notFound | ✅ |
| 8 | target   | param             | 20,22      | p-use    | entry → 20/22            | all except emptyArray (no loop)   | ✅ |
| 9 | mid      | 18                | 21         | c-use    | 18 → 21                  | singleElementFound, boundaries    | ✅ |
|10 | mid      | 18                | 23,25      | c-use    | 18 → 23/25               | multipleIterations左右, boundaries | ✅ |
|11 | low      | 23                | 17         | p-use    | 23 → 17 (next iter)      | multipleIterations左右            | ✅ |
|12 | high     | 25                | 17         | p-use    | 25 → 17 (next iter)      | multipleIterations左右            | ✅ |
|13 | return   | -                 | 28         | c-use    | -                        | notFound                          | ✅ |

**Note:** Line numbers refer to `src/main/java/lab9/BinarySearch.java` comments.
