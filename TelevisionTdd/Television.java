public class Television {



    public static void main(String[] args) {


    }


    String indicatorLight = "";
    boolean isSoundHeard = false;
    boolean isScreenOn = false;
    int volume = 0;
    int channel = 0;
    boolean isOn = false;


    public void setIndicatorLight(String indicatorLight){
        this.indicatorLight = indicatorLight;
    }

    public void setSound(boolean isSoundHeard){
        this.isSoundHeard = isSoundHeard;
    }

    public void setScreen(boolean isScreenOn){
        this.isScreenOn = isScreenOn;
    }

    public void setVolume(int volume){
        this.volume = volume;
    }

    public void setChannel(int channel){
        this.channel = channel;
    }



    public String getIndicatorLight(){
        return indicatorLight;
    }

    public boolean getSound(){
        return isSoundHeard;
    }

    public boolean getScreen(){
        return isScreenOn;
    }

    public int getVolume(){
        return volume;
    }

    public int getChannel(){
        return channel;
    }




    public boolean powerSwitch(String choice){
        if(choice.equals("on")) {
            isOn = true;
            turnOnTV();
        } else if (choice.equals("off")) {
            isOn = false;
            turnOffTV();
        }
        return isOn;
    }


    public void turnOnTV(){

        setIndicatorLight("green");
        setSound(true);
        setScreen(true);
        setVolume(10);
        setChannel(1);

    }

    public void turnOffTV(){

        setIndicatorLight("");
        setSound(false);
        setScreen(false);
        setVolume(0);
        setChannel(0);

    }

    public int volume(String move){

        if(isOn && move.equals("up")){

            volumeUp();

        } else if(isOn && move.equals("down")){

            volumeDown();

        }

        return volume;
    }

    public void volumeUp(){
        if(volume < 100) setVolume(volume + 1);
    }

    public void volumeDown(){
        if(volume > 0) setVolume(volume - 1);
    }

    public int channel(String move){

        if(isOn && move.equals("up")){

            changeChannelUp();

        } else if(isOn && move.equals("down")){

            changeChannelDown();

        }

        return channel;
    }

    public void changeChannelUp(){
        setChannel(channel + 1);
    }

    public void changeChannelDown(){
        if(channel > 1) setChannel(channel - 1);
    }




}