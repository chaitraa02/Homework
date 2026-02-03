class Mobile{
    String brand;
    int batteryPercentage;
            void charge(int percent){
                batteryPercentage=batteryPercentage + percent;
                while(batteryPercentage>100){
                    batteryPercentage=100;
                }

            }
            void usebattery(int percent){
                batteryPercentage=batteryPercentage - percent;
                while(batteryPercentage<0){
                    batteryPercentage=0;
                }
            }
            void checkBattery(){
                System.out.println("Battery level: "+batteryPercentage+"%");
            }
        }

public class code9 {
    public static void main(String[] args) {
        Mobile mb=new Mobile();
        mb.brand="samsung";
        mb.batteryPercentage=80;
        mb.checkBattery();
        mb.charge(30);
        mb.checkBattery();
        mb.usebattery(40);
        mb.checkBattery();
    }
    
}
