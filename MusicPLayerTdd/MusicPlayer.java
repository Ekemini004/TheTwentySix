public class MusicPlayer {



    public static void main(String[] args) {


    }


    String indicatorLight = "";
    boolean isPlaying = false;
    int currentTrack = 0;
    int totalTracks = 5;
    int volume = 0;
    boolean isOn = false;


    public void setIndicatorLight(String indicatorLight){
        this.indicatorLight = indicatorLight;
    }

    public void setPlaying(boolean isPlaying){
        this.isPlaying = isPlaying;
    }

    public void setCurrentTrack(int currentTrack){
        this.currentTrack = currentTrack;
    }

    public void setVolume(int volume){
        this.volume = volume;
    }



    public String getIndicatorLight(){
        return indicatorLight;
    }

    public boolean getPlaying(){
        return isPlaying;
    }

    public int getCurrentTrack(){
        return currentTrack;
    }

    public int getVolume(){
        return volume;
    }




    public boolean powerSwitch(String choice){
        if(choice.equals("on")) {
            isOn = true;
            turnOnPlayer();
        } else if (choice.equals("off")) {
            isOn = false;
            turnOffPlayer();
        }
        return isOn;
    }


    public void turnOnPlayer(){

        setIndicatorLight("green");
        setCurrentTrack(1);
        setVolume(5);

    }

    public void turnOffPlayer(){

        setIndicatorLight("");
        setPlaying(false);
        setCurrentTrack(0);
        setVolume(0);

    }

    public boolean playButton(String action){

        if(isOn && action.equals("play")){

            setPlaying(true);

        } else if(isOn && action.equals("pause")){

            setPlaying(false);

        }

        return isPlaying;
    }

    public int trackButton(String move){

        if(isOn && move.equals("next")){

            nextTrack();

        } else if(isOn && move.equals("previous")){

            previousTrack();

        }

        return currentTrack;
    }

    public void nextTrack(){
        if(currentTrack == totalTracks) setCurrentTrack(1);
        else setCurrentTrack(currentTrack + 1);
    }

    public void previousTrack(){
        if(currentTrack == 1) setCurrentTrack(totalTracks);
        else setCurrentTrack(currentTrack - 1);
    }

    public int volumeButton(String move){

        if(isOn && move.equals("up")){

            volumeUp();

        } else if(isOn && move.equals("down")){

            volumeDown();

        }

        return volume;
    }

    public void volumeUp(){
        if(volume < 10) setVolume(volume + 1);
    }

    public void volumeDown(){
        if(volume > 0) setVolume(volume - 1);
    }




}