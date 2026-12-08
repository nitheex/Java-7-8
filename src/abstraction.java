abstract class Appliance{
    void plugIn(){
        System.out.println("Appliance plugged into power");
    }
    abstract void turnOn();
}
interface SmartControl{
    void connectToWifi();
}
class SmartTV extends Appliance implements SmartControl{
    @Override
    void turnOn(){
        System.out.println("Turn on successfully...");
    }
    @Override
    public void connectToWifi(){
        System.out.println("Wifi connected successfully...");
    }
}
public class abstraction {
    public static void main(String[] args){
        SmartTV tv=new SmartTV();
        tv.plugIn();
        tv.turnOn();
        tv.connectToWifi();
    }
}
