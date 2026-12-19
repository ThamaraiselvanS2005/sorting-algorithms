# Sorting and index placement in Java

College exercises comparing two general sorting methods with a faster approach for a restricted set of values.

## Run an example

From the repository root with JDK 21, run `java SetMismatch.java`. The built-in input `[1, 2, 2, 4]` produces `[2, 3]`. The first number is repeated and the second is absent.

| Program | Input assumption or purpose |
| --- | --- |
| [BubbleSort](BubbleSort.java) | Exchange adjacent values that are out of order. |
| [SelectionSort](SelectionSort.java) | Select an extreme value for each remaining position. |
| [CyclicSort](CyclicSort.java) | Use a permutation of 1 through n. Value k belongs at index k − 1. |
| [FindDuplicate](FindDuplicate.java) | Find a repeated value in the built-in example. |
| [FindMissing](FindMissing.java) | Find one absent value from 0 through n. Here k belongs at index k. |
| [SetMismatch](SetMismatch.java) | Identify one duplicate and one missing value from 1 through n. |

Each example uses a small hard-coded array. Edit the array in `main` to experiment. Keep the stated ranges for the index placement exercises because they use values as indexes and modify the input in place.

## Choose the right algorithm

Try sorting `[3, -1, 3, 0]`. Bubble sort and selection sort both produce `[-1, 0, 3, 3]`. Cyclic sort expects each number from 1 through n exactly once. A zero would point to index −1.

For `[3, 1, 2]`, place 3 in the last slot to get `[2, 1, 3]`. Place 2 in the middle to finish. Each swap puts at least one value in its final slot.

## Automated checks

Run `python3 check.py` with Python 3.9+ and JDK 21 on your PATH. The script compiles all Java sources in a temporary directory and runs [boundary checks](tests/BoundaryChecks.java) with assertions enabled and compares selected console runs with expected results. GitHub Actions runs the same checks on pushes and pull requests.

The later revisions, documentation and checks were prepared with AI assistance.
