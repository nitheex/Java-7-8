class notification{
    void sendNotification(){
        System.out.println("...Delivery Status...");
    }
}
class email extends notification{
    @Override
    void sendNotification(){
        System.out.println("Email notification send successfully...");
    }
}
class sms extends notification{
    @Override
    void sendNotification(){
        System.out.println("SMS notification send successfully...");
    }

}
class push extends notification{
    @Override
    void sendNotification(){
        System.out.println("Push notification send successfully...");
    }

}

public class Notification_Delivery_System {
    public static void main(String[] args){
        notification n =new notification();
         n.sendNotification();
        email e=new email();
        e.sendNotification();
        sms s=new sms();
        s.sendNotification();
        push p=new push();
        p.sendNotification();
    }

}
