package day8;
import java.util.*;

public class Demo{
String name;
int age;
int salary;
static String college="ABC College";

Demo(String name,int age,int salary){
this.name=name;
this.age=age;
this.salary=salary;
}

void display(){
System.out.println("Name: "+name);
System.out.println("Age: "+age);
System.out.println("Salary: "+salary);
System.out.println("College: "+college);
System.out.println();
}

public static void main(String[]args){
Scanner sc=new Scanner(System.in);

System.out.print("Enter number of students: ");
int n=sc.nextInt();
sc.nextLine();

ArrayList<Demo> list=new ArrayList<>();

for(int i=1;i<=n;i++){
System.out.println("Enter Student "+i+" Details:");

System.out.print("Enter name: ");
String name=sc.nextLine();

System.out.print("Enter age: ");
int age=sc.nextInt();

System.out.print("Enter salary: ");
int salary=sc.nextInt();
sc.nextLine();

Demo s=new Demo(name,age,salary);
list.add(s);
}

list.sort(new Comparator<Demo>(){
public int compare(Demo s1,Demo s2){
return Integer.compare(s1.salary,s2.salary);
}
});

System.out.println("\nSorted by Salary:");

for(Demo s:list){
s.display();
}

sc.close();
}
}