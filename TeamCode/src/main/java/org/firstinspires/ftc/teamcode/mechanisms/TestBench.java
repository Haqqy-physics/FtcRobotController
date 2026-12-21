package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class TestBench {

    private DigitalChannel touchsensor;  //touchsensorclaw or touchsensorlauncher etc.

    public void init(HardwareMap hwMap){
        touchsensor = hwMap.get(DigitalChannel.class, "touch_sensor");
        touchsensor.setMode(DigitalChannel.Mode.INPUT);
    }

    public boolean getTouchSensorState(){
        return touchsensor.getState();
    }
}
