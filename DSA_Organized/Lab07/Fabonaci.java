class Fabonaci {
    
    public void FabSeries(int a, int b, int n) {
        System.out.print(a + " " + b + " ");
        
        for (int i = 2; i < n; i++) {
            int temp = a + b;
            System.out.print(temp + " ");
            a = b;
            b = temp;
        }
    }
    
    public static void main(String args[]) {
        Fabonaci m1 = new Fabonaci();
        m1.FabSeries(0, 1, 8); // first 8 Fibonacci numbers
    }
}
