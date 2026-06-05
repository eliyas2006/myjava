public class Mobile{
    String brand,model;
    long price;
    Mobile(String brand,String model,long price ){
        this.brand=brand;
        this.model=model;
        this.price=price;
    }
    public void display(){
        System.out.println("Brand Name:"+ brand);
        System.out.println("Model Name:"+model);
        System.out.println("Price:"+price);
    }
public static void main(String[] args){
    Mobile mob= new Mobile("Iphone","17 pro max",110000);
    mob.display();

}
}


