import java.util.*;
public class sw{
	public static void main(String []args){
	Scanner sc=new Scanner(System.in);
	int frame[]=new int[50];
	System.out.println("Enter the window size:");
	int w=sc.nextInt();
	
	System.out.println("Enter the numbers of frames:");
	int n=sc.nextInt();
	
	System.out.println("Enter frames:");
	for(int i=0;i<n;i++){
	frame[i]=sc.nextInt();
	}
	
	System.out.println("Sending frames:");
	for(int i=0;i<n;i+=w){
	System.out.print(" frames sent:");
	for(int j=i;j<i+w && j<n;j++){
	System.out.println(frame[j]);
	}
	System.out.println("ACK recevied");
	}
	System.out.println("All frames sent");
	sc.close();
	}
	}
	
