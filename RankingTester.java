// REQ 03: answer after REQ 02
/*
 * 1. A call a.compareTo(b) returns -3. Which record comes first in
 *    the natural order? Why should your code test the result with
 *    < 0 and not with == -1?
 *    Answer: a comes before b. compareTo can return any negative number, not
 *    only -1, so the correct test is whether the result is less than 0.
 *
 * 2. Two students have final averages of 92.5 and 92.33333333333333.
 *    What does (int) (92.5 - 92.33333333333333) give? Why is that
 *    the wrong result for compareTo to return for these two
 *    students?
 *    Answer: It gives 0 because the positive decimal difference is less than 1.
 *    That is wrong because the averages are not equal, so compareTo must return
 *    a negative or positive value rather than 0.
 */
public class RankingTester {
    public static void main(String[] args) {
        StudentRecord charlie = new StudentRecord("Charlie Brown", new int[] { 93, 95, 97 });
        StudentRecord eva = new StudentRecord("Eva White", new int[] { 92, 94, 91 });
        System.out.println("charlie.compareTo(eva) (expect negative): " + charlie.compareTo(eva));
        System.out.println("eva.compareTo(charlie) (expect positive): " + eva.compareTo(charlie));
    }
}