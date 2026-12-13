public class AirConditioner {
    public static void main(String[] args) {


    }


    String indicatorLight = "";
    boolean isSoundHeard = false;
    String display = "";
    //int defaultTemperature = 24;
    boolean openAirCanal = false;
    int temperature = 0; //default temperature
    boolean isOn = false;


    public void setIndicatorLight(String indicatorLight){
        this.indicatorLight = indicatorLight;
    }

    public void setSound(boolean sound){
        this.isSoundHeard = sound;
    }

    public void setDisplay(String display){
        this.display = display;
    }

    public void setOpenAirCanal(boolean openAirCanal){
        this.openAirCanal = openAirCanal;
    }

    public void setTemperature(int temperature){
        this.temperature = temperature;
    }

    //public void set



    public String getIndicatorLight(){
        return indicatorLight;
    }

    public String getDisplay(){
        return display;
    }

    public boolean getSound(){
        return isSoundHeard;
    }

    public int getTemperature(){
        return temperature;
    }

    public boolean getOpenAirCanal(){
        return openAirCanal;

    }




    public boolean powerSwitch(String choice){
        if(choice == "on") {
            isOn = true;
            turnOnAirConditioner();
        } else if (choice == "off") {
          isOn = false;
          turnOffAirConditioner();
        }
        return isOn;
    }


        public void turnOnAirConditioner(){

        setIndicatorLight("green");
        setSound(true);
        setOpenAirCanal(true);
        setTemperature(24);
        setDisplay(""+temperature);

    }

    public void turnOffAirConditioner(){

        setIndicatorLight("");
        setSound(false);
        setOpenAirCanal(false);
        setTemperature(temperature);
        setDisplay("");

    }

    public int increaseTemperature(){

        temperature += 1;
        if(temperature > 30) temperature = 30;

       return temperature;
    }

    public int decreaseTemperature(){
        temperature -= 1;
        if(temperature < 16) temperature = 16;

        return temperature;
    }






}