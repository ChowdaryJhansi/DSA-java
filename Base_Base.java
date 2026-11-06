
import java.util.*;

class Base_Base
{
public static void main(String args[])
{

Scanner scn = new Scanner(System.in);

int n = scn.nextInt();
int b1 = scn.nextInt();
int b2 = scn.nextInt();
int result = getBaseInBase(n, b1, b2);
System.out.println(result);    

}

public static int getValueInDecimal(int n, int b1)
{
int rv1 = 0;
int p1 = 1;

while(n > 0)
{
int dig1 = n % 10;
n = n / 10;

rv1 = rv1 + dig1 * p1;
p1 = p1 * b1;

}
return rv1;
}

public static int getValueInBase(int n, int b2)    
{
int rv2 = 0;        
int p2 = 1;        

while(n > 0)        
{
int dig2 = n % b2;
n = n / b2;

rv2 = rv2 + dig2 * p2;
p2 = p2 * 10;

}

return rv2;
}

public static int getBaseInBase(int n, int b1, int b2)
{
int a = getValueInDecimal(n, b1);
int b = getValueInBase(a, b2);

return b;
}
}
