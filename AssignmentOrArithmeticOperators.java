class AssignmentOrArithmeticOperators
{
    public static void main(String args[])
    {
        int a = 7;
        int b = 5;
        int result = a + b;
        int result1 = a - b;
        int result2 = a * b;
        int result3 = a / b;
        int result4 = a % b;

       
        System.out.println(result + " " + result1 + " " + result2 + " " + result3 + " " + result4);

        result4 += 2;

        System.out.println(result4);
    }
}