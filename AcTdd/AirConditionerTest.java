import org.junit.Test;
import org.junit.jupiter.api.Assertions;


public class AirConditionerTest {

    @Test
    public void testThat_WhenAirConditioner_OnSwitch_IsPressed_AirConditioner_is_TurnedOn(){

        AirConditioner myAirConditioner = new AirConditioner();
       myAirConditioner.powerSwitch("on");
        Assertions.assertEquals(true, myAirConditioner.isOn ); //powerSwitch returns boolean isOn which is true in this case


    }




    @Test
   public void testThatWhen_AirConditioner_isTurnedOn_IndicatorLight_isGreen(){

       AirConditioner myAirConditioner = new AirConditioner();
       myAirConditioner.turnOnAirConditioner();
       Assertions.assertTrue(myAirConditioner.powerSwitch("on"));
       Assertions.assertEquals("green", myAirConditioner.getIndicatorLight() );



   }

    @Test
   public void testThatWhen_AirConditioner_is_TurnedOn_ASound_Is_Heard(){
       AirConditioner myAirConditioner = new AirConditioner();
       myAirConditioner.turnOnAirConditioner();
       Assertions.assertTrue(myAirConditioner.powerSwitch("on"));
       Assertions.assertTrue(myAirConditioner.getSound() );


   }

   @Test
    public void testThatWhen_AirConditioner_is_TurnedOn_ATemperature_Is_Displayed(){
        AirConditioner myAirConditioner = new AirConditioner();
        myAirConditioner.turnOnAirConditioner();
        Assertions.assertTrue(myAirConditioner.powerSwitch("on"));
        Assertions.assertEquals(myAirConditioner.getDisplay(), ""+myAirConditioner.temperature );


    }

    @Test
    public void testThatWhen_AirConditioner_isTurnedOn_AirCanal_is_opened(){

        AirConditioner myAirConditioner = new AirConditioner();
        myAirConditioner.powerSwitch("on");
        Assertions.assertTrue(myAirConditioner.isOn);
        Assertions.assertEquals(true, myAirConditioner.getOpenAirCanal());

    }

    @Test
    public void testThat_When_OnSwitch_Is_Turned_Off_AirConditioner_isTurnedOff(){
        AirConditioner myAC = new AirConditioner();
        myAC.powerSwitch("off");
        Assertions.assertEquals(false, myAC.isOn);
    }


    @Test
    public void testThat_When_Temperature_isIncreased_TemperatureIncreases_ByOne(){
        AirConditioner myAc = new AirConditioner();
        myAc.increaseTemperature();
        Assertions.assertEquals(myAc.temperature+1, myAc.increaseTemperature());


    }

    @Test
    public void test_That_When_Temperature_isDecreased_TemperatureDecreasesByOne(){

        AirConditioner myAc = new AirConditioner();
        myAc.temperature = 24;
        System.out.println(myAc.temperature);

        Assertions.assertEquals(myAc.temperature-1, myAc.decreaseTemperature());

    }

    @Test

    public void testThat_When_Temperature_isIncreasedTo_MoreThan30_TemperatureRemains_30(){
        AirConditioner myAc = new AirConditioner();
        myAc.powerSwitch("on");
        for(int index = 0; index <= 10; index++){
            myAc.increaseTemperature();
            //System.out.println(myAc.temperature);

        };

        Assertions.assertEquals(30, myAc.temperature);


    }

@Test
    public void testThat_When_Temperature_isDecreasedToLessThan_16_TemperatureRemains_16(){
        AirConditioner myAc = new AirConditioner();
        myAc.powerSwitch("on");
        for(int index = 0; index <=10 ; index++){
            myAc.decreaseTemperature();
            //System.out.println(myAc.temperature);

        };

        Assertions.assertEquals(16, myAc.temperature);


    }




}
