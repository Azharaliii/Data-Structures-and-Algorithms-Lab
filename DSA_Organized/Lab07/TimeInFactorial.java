class TimeInFactorial {
    public static void main(String args[]) {
        TimeInFactorial m1 = new TimeInFactorial();
        
        // LOOP
        long StartLoop = System.nanoTime();
        System.out.print("Factorial using Loop: ");
        int factLoop = m1.LoopInFactorial(5);
        long EndLoop = System.nanoTime();
        System.out.println(factLoop);
        System.out.println("Time (Loop): " + (EndLoop - StartLoop) + " ns");

        // RECURSION
        long StartRec = System.nanoTime();
        System.out.print("\nFactorial using Recursion: ");
        int factRec = m1.RecurrsionInFact(5);
        long EndRec = System.nanoTime();
        System.out.println(factRec);
        System.out.println("Time (Recursion): " + (EndRec - StartRec) + " ns");
    }

    // Recursive Factorial
    public int RecurrsionInFact(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return RecurrsionInFact(n - 1) * n;
    }

    // Loop Factorial
    public int LoopInFactorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        return fact;
    }
}
