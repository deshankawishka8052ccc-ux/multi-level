class Vehicle{
    void sound(){
        System.out.println("this is a vehicle sound");
    }
}
class Car extends Vehicle{
    void carsound(){
        System.out.println("mmmm sss");
    }
}
class Bus extends Car{
    void bussound(){
        System.out.println("brum brum");
    }
}
class multilevelinheritance{
    public static void main(String[] args) {
        Bus b1= new Bus();
        //Car c1= new Car();
        b1.carsound();
        //c1.sound();
    }
}