

import java.util.Scanner;

public class lab01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
int sum=0;
int num;

System.out.println("enter  number");
num = sc.nextInt();
while(num!=-1){
    sum=sum+num;
    num= sc.nextInt();


}
System.out.println("Total sum = " + sum);
sc.close();

    }
        }

