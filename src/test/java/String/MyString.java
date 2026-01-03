package String;

public class MyString {
public static void main(String[] args) 
{
    
    String son = "Hello World";
    System.out.println(son);

    son.length();
    System.out.println(son.length());

    String s1="abc";
    String s2="cde";
    String s3="efg";

    System.out.println(s1+s2 );

//concat
    System.out.println(s1.concat(s2));
    System.out.println(s1.concat(s2).concat(s3));

    //conatins
    System.out.println(s2.contains("e"));
    System.out.println(s2.contains("z"));


//replace 
    String s4= "Welcome to Java Programming";
    System.out.println(s4.replace("Java", "Python") );


    //substring - extract a part of string

    String s5="Java is a programming language";
    System.out.println(s5.substring(8,9)    );


    //split method - divide the string into mutliple parts based on delimiter

    String s= "abc@xyz";
     //so basically this is a string array as we will divid ethis is parts 

       String a[]= s.split("@");
       System.out.println(a[0]); //abc
       System.out.println(a[1]);  //gmail.com

//real scenarios to use split 
//example 3

String amount= "$15,20,50";      //required output is 152050

amount.replace("$","").replace(",","");

//15,20,50






     //upper case to lower case

     s="my snooker cue dimension is 57 mm";

     System.out.println(s.toUpperCase());

     System.out.println(s.toLowerCase());


     //EXample 4 

     s="abc,123@xyz";
//case we want to extract abc, 123, xyz separately

  



     












}
    
}
