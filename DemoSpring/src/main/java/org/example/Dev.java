package org.example;


public class Dev {

    private Computer com;


    public Dev()
    {
        System.out.println("Dev Constructor..");
    }

//    public Dev(int age){
//        this.age = age;
//        System.out.println("This is parameterized constructor..");
//    }


    //Getter and setter for age variable
    //getter and setter for laptop

    public Computer getCom() {
        return com;
    }

    public void setCom(Computer com) {
        this.com = com;
    }

    public void build(){
        System.out.println("Working on Awesome project -printing from dev class method");
        com.compile();
    }

}
