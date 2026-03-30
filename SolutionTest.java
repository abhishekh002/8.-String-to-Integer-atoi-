public class SolutionTest {
    static int passed = 0;
    static int failed = 0;

    public static void main(String[] args) {
        Solution sol = new Solution();

        // Basic cases
        test("42",                    42,           sol.myAtoi("42"));
        test("   -42",               -42,           sol.myAtoi("   -42"));
        test("4193 with words",       4193,          sol.myAtoi("4193 with words"));
        test("words and 987",         0,             sol.myAtoi("words and 987"));

        // Sign edge cases
        test("+1",                    1,             sol.myAtoi("+1"));
        test("+-12",                  0,             sol.myAtoi("+-12"));
        test("-+12",                  0,             sol.myAtoi("-+12"));
        test("",                      0,             sol.myAtoi(""));
        test("   ",                   0,             sol.myAtoi("   "));

        // Overflow cases
        test("2147483648",            Integer.MAX_VALUE, sol.myAtoi("2147483648"));
        test("-2147483649",           Integer.MIN_VALUE, sol.myAtoi("-2147483649"));
        test("99999999999999",        Integer.MAX_VALUE, sol.myAtoi("99999999999999"));
        test("-99999999999999",       Integer.MIN_VALUE, sol.myAtoi("-99999999999999"));

        // Exact boundary
        test("2147483647",            Integer.MAX_VALUE, sol.myAtoi("2147483647"));
        test("-2147483648",           Integer.MIN_VALUE, sol.myAtoi("-2147483648"));

        // Leading zeros
        test("0032",                  32,            sol.myAtoi("0032"));
        test("-0",                    0,             sol.myAtoi("-0"));

        System.out.println("\n=== Results: " + passed + " passed, " + failed + " failed ===");
    }

    static void test(String label, int expected, int actual) {
        if (expected == actual) {
            System.out.println("✅ PASS | \"" + label + "\" => " + actual);
            passed++;
        } else {
            System.out.println("❌ FAIL | \"" + label + "\" => expected " + expected + ", got " + actual);
            failed++;
        }
    }
}