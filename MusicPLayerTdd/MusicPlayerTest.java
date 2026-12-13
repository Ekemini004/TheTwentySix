import org.junit.Test;
import org.junit.jupiter.api.Assertions;

public class MusicPlayerTest {

    @Test
    public void testThat_WhenPlayer_OnSwitch_IsPressed_Player_is_TurnedOn(){

        MusicPlayer myPlayer = new MusicPlayer();
        myPlayer.powerSwitch("on");
        Assertions.assertEquals(true, myPlayer.isOn);

    }

    @Test
    public void testThatWhen_Player_isTurnedOn_IndicatorLight_isGreen(){

        MusicPlayer myPlayer = new MusicPlayer();
        myPlayer.powerSwitch("on");
        Assertions.assertEquals("green", myPlayer.getIndicatorLight());

    }

    @Test
    public void testThatWhen_Player_isTurnedOn_Display_Shows_TrackOne(){

        MusicPlayer myPlayer = new MusicPlayer();
        myPlayer.powerSwitch("on");
        Assertions.assertEquals(1, myPlayer.currentTrack);

    }

    @Test
    public void testThat_When_OnSwitch_Is_Turned_Off_Player_isTurnedOff(){

        MusicPlayer myPlayer = new MusicPlayer();
        myPlayer.powerSwitch("off");
        Assertions.assertEquals(false, myPlayer.isOn);

    }

    @Test
    public void testThat_When_PlayButton_isPressed_Music_isPlaying(){

        MusicPlayer myPlayer = new MusicPlayer();
        myPlayer.powerSwitch("on");
        myPlayer.playButton("play");
        Assertions.assertTrue(myPlayer.isPlaying);

    }

    @Test
    public void testThat_When_PauseButton_isPressed_Music_Stops_And_Track_DoesNotChange(){

        MusicPlayer myPlayer = new MusicPlayer();
        myPlayer.powerSwitch("on");
        myPlayer.playButton("play");
        myPlayer.playButton("pause");
        Assertions.assertEquals(false, myPlayer.isPlaying);
        Assertions.assertEquals(1, myPlayer.currentTrack);

    }

    @Test
    public void testThat_When_NextButton_isPressed_Track_MovesTo_Two(){

        MusicPlayer myPlayer = new MusicPlayer();
        myPlayer.powerSwitch("on");
        myPlayer.trackButton("next");
        Assertions.assertEquals(2, myPlayer.currentTrack);

    }

    @Test
    public void testThat_When_NextButton_isPressedFourTimes_Track_Is_5(){

        MusicPlayer myPlayer = new MusicPlayer();
        myPlayer.powerSwitch("on");
        for(int index = 0; index < 4; index++){
            myPlayer.trackButton("next");
        }

        Assertions.assertEquals(5, myPlayer.currentTrack);

    }

    @Test
    public void testThat_When_NextButton_isPressed_OnLastTrack_Track_GoesBackTo_One(){

        MusicPlayer myPlayer = new MusicPlayer();
        myPlayer.powerSwitch("on");
        for(int index = 0; index < 5; index++){
            myPlayer.trackButton("next");
        }

        Assertions.assertEquals(1, myPlayer.currentTrack);

    }

    @Test
    public void testThat_When_PreviousButton_isPressed_OnTrackOne_Track_GoesTo_Five(){

        MusicPlayer myPlayer = new MusicPlayer();
        myPlayer.powerSwitch("on");
        myPlayer.trackButton("previous");
        Assertions.assertEquals(5, myPlayer.currentTrack);

    }

    @Test
    public void testThat_When_VolumeUp_isPressed_Volume_Increases_ByOne(){

        MusicPlayer myPlayer = new MusicPlayer();
        myPlayer.powerSwitch("on");
        myPlayer.volumeButton("up");
        Assertions.assertEquals(6, myPlayer.volume);

    }

    @Test
    public void testThat_When_Volume_Reaches_10_Volume_DoesNotGoHigher(){

        MusicPlayer myPlayer = new MusicPlayer();
        myPlayer.powerSwitch("on");
        for(int index = 0; index < 10; index++){
            myPlayer.volumeButton("up");
        }

        Assertions.assertEquals(10, myPlayer.volume);

    }

    @Test
    public void testThat_When_Volume_Reaches_0_Volume_DoesNotGoLower(){

        MusicPlayer myPlayer = new MusicPlayer();
        myPlayer.powerSwitch("on");
        for(int index = 0; index < 10; index++){
            myPlayer.volumeButton("down");
        }

        Assertions.assertEquals(0, myPlayer.volume);

    }

    @Test
    public void testThat_When_Player_isOff_PlayButton_DoesNothing(){

        MusicPlayer myPlayer = new MusicPlayer();
        myPlayer.playButton("play");
        Assertions.assertEquals(false, myPlayer.isPlaying);

    }

    @Test
    public void testThat_When_Player_isTurnedOff_WhilePlaying_Music_Stops(){

        MusicPlayer myPlayer = new MusicPlayer();
        myPlayer.powerSwitch("on");
        myPlayer.playButton("play");
        myPlayer.powerSwitch("off");
        Assertions.assertEquals(false, myPlayer.isPlaying);

    }

    @Test
    public void testThat_When_Move_isNotValid_TrackButton_DoesNothing(){

        MusicPlayer myPlayer = new MusicPlayer();
        myPlayer.powerSwitch("on");
        myPlayer.trackButton("jump");
        Assertions.assertEquals(1, myPlayer.currentTrack);

    }

}