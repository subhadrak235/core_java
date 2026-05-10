class Casting
{
    public static void main(String args[])
    {
        byte b = 127;
        int a = 257;
        b = (byte)a;
        System.out.printf("Converted value of Int to byte : %d \n", b);

        float f = 5.689f;
        int i = (int)f;
        System.out.println("Converted value of float to Int : " + i);

    }
}