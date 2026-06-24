# Interpolation Search Implementation (Java)

This repository contains a clean, documented Java implementation of the **Interpolation Search** algorithm. 

## What is Interpolation Search?
Interpolation search is an algorithm for searching for a key in an array that has been ordered by numerical values. Unlike Binary Search, which always checks the middle element, Interpolation Search calculates the probable position of the target value based on the values at the edges of the search space. It mimics how a human might search a dictionary or telephone book.

## Time Complexity
* **Best Case:** O(1)
* **Average Case:** O(log(log n)) - for uniformly distributed data.
* **Worst Case:** O(n) - when data is exponentially distributed.

## The Formula
The algorithm calculates the probe position (`pos`) using the following mathematical logic:

$$pos = lo + \left( \frac{target - arr[lo]}{arr[hi] - arr[lo]} \right) \times (hi - lo)$$

## How to Run
1. Clone this repository to your local machine.
2. Compile the Java file:
   `javac InterpolationSearch.java`
3. Run the compiled class:
   `java InterpolationSearch`