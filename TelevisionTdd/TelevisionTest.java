import org.junit.Test;
import org.junit.jupiter.api.Assertions;

public class TelevisionTest {

    @Test
    public void testThat_WhenTV_OnSwitch_IsPressed_TV_is_TurnedOn(){

        Television myTV = new Television();
        myTV.powerSwitch("on");
        Assertions.assertEquals(true, myTV.isOn);

    }

    @Test
    public void testThatWhen_TV_isTurnedOn_IndicatorLight_isGreen(){

        Television myTV = new Television();
        myTV.powerSwitch("on");
        Assertions.assertEquals("green", myTV.getIndicatorLight());

    }

    @Test
    public void testThatWhen_TV_isTurnedOn_ASound_Is_Heard(){

        Television myTV = new Television();
        myTV.powerSwitch("on");
        Assertions.assertTrue(myTV.getSound());

    }

    @Test
    public void testThatWhen_TV_isTurnedOn_Screen_LightsUp(){

        Television myTV = new Television();
        myTV.powerSwitch("on");
        Assertions.assertTrue(myTV.getScreen());

    }

    @Test
    public void testThat_When_OnSwitch_Is_Turned_Off_TV_isTurnedOff(){

        Television myTV = new Television();
        myTV.powerSwitch("off");
        Assertions.assertEquals(false, myTV.isOn);

    }

    @Test
    public void testThat_When_VolumeUp_isPressed_Volume_Increases_ByOne(){

        Television myTV = new Television();
        myTV.powerSwitch("on");
        myTV.volume("up");
        Assertions.assertEquals(11, myTV.volume);

    }

    @Test
    public void testThat_When_VolumeUp_isPressedFiveTimes_Volume_Is_15(){

        Television myTV = new Television();
        myTV.powerSwitch("on");
        for(int index = 0; index < 5; index++){
            myTV.volume("up");
        }

        Assertions.assertEquals(15, myTV.volume);

    }

    @Test
    public void testThat_When_Volume_Reaches_100_Volume_DoesNotGoHigher(){

        Television myTV = new Television();
        myTV.powerSwitch("on");
        for(int index = 0; index < 100; index++){
            myTV.volume("up");
        }

        Assertions.assertEquals(100, myTV.volume);

    }

    @Test
    public void testThat_When_VolumeDown_isPressed_Volume_Decreases_ByOne(){

        Television myTV = new Television();
        myTV.powerSwitch("on");
        myTV.volume("down");
        Assertions.assertEquals(9, myTV.volume);

    }

    @Test
    public void testThat_When_Volume_Reaches_0_Volume_DoesNotGoLower(){

        Television myTV = new Television();
        myTV.powerSwitch("on");
        for(int index = 0; index < 15; index++){
            myTV.volume("down");
        }

        Assertions.assertEquals(0, myTV.volume);

    }

    @Test
    public void testThat_When_ChannelUp_isPressed_Channel_Moves_ToTwo(){

        Television myTV = new Television();
        myTV.powerSwitch("on");
        myTV.channel("up");
        Assertions.assertEquals(2, myTV.channel);

    }

    @Test
    public void testThat_When_ChannelDown_isPressed_OnChannelOne_Channel_StaysOne(){

        Television myTV = new Television();
        myTV.powerSwitch("on");
        myTV.channel("down");
        Assertions.assertEquals(1, myTV.channel);

    }

    @Test
    public void testThat_When_TV_isOff_Volume_DoesNothing(){

        Television myTV = new Television();
        myTV.volume("up");
        Assertions.assertEquals(0, myTV.volume);

    }

    @Test
    public void testThat_When_Move_isNotValid_Volume_DoesNothing(){

        Television myTV = new Television();
        myTV.powerSwitch("on");
        myTV.volume("left");
        Assertions.assertEquals(10, myTV.volume);

    }

}