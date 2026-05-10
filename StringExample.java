class StringExample
{
    public static void main(String args[])
    {
        String str = "Supraja";
        int addressId = System.identityHashCode(str);
        System.out.println(addressId);
        

        str = str +  "Kotha";   
        addressId = System.identityHashCode(str);
        System.out.println(addressId);

        // Once String manipulation happens Address of the String will change 
        // but it will not replace on the same address object instead it creates a new address and assigns the value there.

        String s1 = "SK";
        addressId = System.identityHashCode(s1);
        System.out.println(addressId);

        String s2 = "SK";
        addressId = System.identityHashCode(s2);
        System.out.println(addressId);

        //So, when two strings have same vlaue only one memory address gets allocated for both of them

    }
}