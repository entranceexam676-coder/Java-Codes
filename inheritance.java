class animal {
    void sound (){
        System.out.println("barkkkkk");
    }
}
    class type extends  animal{
        void ty(){
            System.out.println("animal");
        }
    }

public class inheritance {
    public static void main(String[] args) {
        type an=new type();
            an.sound();
            an.ty();
        
    }
    
}
