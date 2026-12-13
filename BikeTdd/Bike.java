public class Bike {



        public static void main(String[] args) {


        }


        String indicatorLight = "";
        boolean isSoundHeard = false;
        boolean isVibrating = false;
        int speed = 0;
        int gear = 0;
        static boolean isOn = false;


        public void setIndicatorLight(String indicatorLight){
            this.indicatorLight = indicatorLight;
        }

        public void setSound(boolean isSoundHeard){
            this.isSoundHeard = isSoundHeard;
        }

        public void setVibration(boolean isVibrating){
            this.isVibrating = isVibrating;
        }

        public void setSpeed(int speed){
            this.speed = speed;
        }

        public void setGear(int gear){
            this.gear = gear;
        }



        public String getIndicatorLight(){
            return indicatorLight;
        }

        public boolean getSound(){
            return isSoundHeard;
        }

        public boolean getVibration(){
            return isVibrating;
        }

        public int getSpeed(){
            return speed;
        }

        public int getGear(){
            return gear;
        }




        public boolean powerSwitch(String choice){
            if(choice == "on") {
                isOn = true;
                turnOnBike();
            } else if (choice == "off") {
                isOn = false;
                turnOffBike();
            }
            return isOn;
        }


        public void turnOnBike(){

            setIndicatorLight("green");
            setSound(true);
            setVibration(true);

        }

        public void turnOffBike(){

            setIndicatorLight("");
            setSound(false);
            setVibration(false);
            setSpeed(0);
            setGear(0);

        }

        public int throttle(String move){

            if(Bike.isOn && move == "move"){

                if(speed > 20) gearTwo();
                else gearOne();

            }

            return speed;
        }

        public void gearOne(){
            setGear(1);
            speed += 1;
        }

        public void gearTwo(){
            setGear(2);
            speed += 2;
        }




}
