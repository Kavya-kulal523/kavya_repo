class exception2
{
 public static void main(String args[])
 {
   int a[]={5,5};
   int x,y;
   try
   {
     x=(a[1]+a[2])/(a[0]-a[1]);
   }
   catch(ArithmeticException e)
   {
     System.out.println("Divide-BY-Zero-Error");
   }
   catch(ArrayIndexOutOfBoundsException e)
   {
     System.out.println("ArrayIndex out of range...!");
   }
   y=(a[0]+a[1])/(a[0]+a[1]);
   System.out.println("y="+y);
 }
}