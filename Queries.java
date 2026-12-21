import java.util.Scanner;
class db
{
private static final int VIEW_FLAG = 1;
private static final int EDIT_FLAG = 2;
private static final int DELETE_FLAG = 4;

public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.print("Permission Code:");

int code = sc.nextInt();
String viewStatus = hasFlag(code, VIEW_FLAG) ? "Yes" : "NO";
String editStatus = hasFlag(code, EDIT_FLAG) ? "Yes" : "NO";
String deleteStatus = hasFlag(code, DELETE_FLAG) ? "Yes" : "NO";

System.out.println("Code "+ code + "->View:"+viewStatus+ " | Edit:" + editStatus+ "|Delete: "+deleteStatus);
sc.close();
}
private static Boolean hasFlag(int code, int flag)
{
return (code & flag)==flag;
}
}