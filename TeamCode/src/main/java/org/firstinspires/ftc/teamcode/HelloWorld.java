package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

// this disables the code w/o deleting.
@TeleOp
public class HelloWorld extends OpMode { // extend creates a child of OpMode (inheritance)
    @Override
    public void init() {
        telemetry.addData("Hello","Ishaq!");
    }

    @Override
    public void loop() {

    }

    //single line comment

    /* multi-line
    notes
     */
}
