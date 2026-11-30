# Score Evaluator

Chương trình Java minh họa một phương thức (`ScoreEvaluator.evaluateScores`) có sử dụng vòng lặp (`for`) và các lệnh rẽ nhánh (`if / else if / else`), kèm bộ kiểm thử JUnit 5 theo các mức độ bao phủ (statement coverage và path coverage).

## Chạy chương trình

```bash
mvn compile
java -cp target/classes com.example.ScoreEvaluator
```

## Chạy kiểm thử JUnit 5 & JaCoCo

```bash
mvn test
```

- **Issue #1 (Statement Coverage):** `ScoreEvaluatorStatementCoverageTest` — bao phủ 100% các câu lệnh thực thi.
- **Issue #2 (Path Coverage):** `ScoreEvaluatorPathCoverageTest` — bao phủ đầy đủ các đường đi khả thi (0, 1, 2 lần lặp, các tổ hợp nhánh trong và sau vòng lặp).
