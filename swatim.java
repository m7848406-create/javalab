import java.util.Scanner;
public class swatim
{
public static void main(String[] args)

{
Scanner sc=new Scanner(System.in);
System.out.println("Enter the marks in subject 1:");
String s1=sc.nextLine();
System.out.println("Enter the marks in subject 2:");
String s2=sc.nextLine();
System.out.println("Enter the marks in subject 3:");
String s3=sc.nextLine();
Integer mark1= Integer.valueOf(s1);
Integer mark2= Integer.valueOf(s2);
Integer mark3= Integer.valueOf(s3); 
int total=mark1+mark2+mark3;
double average=total/3.0;
System.out.println("\n------MARKS RESULT-------");
System.out.println("Subject 1:"+mark1);
System.out.println("subject 2:"+mark2);
System.out.println("subject 3:"+mark3);
System.out.println("total:"+total);
System.out.println("Average:"+average);
sc.close();
}
}
