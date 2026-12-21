package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@Disabled

@TeleOp
public class IfPractice extends OpMode {

    @Override
    public void init() {

    }

    @Override
    public void loop() {
        boolean aButton = gamepad1.a;
        //press=True, depress=False

        if (aButton) {
            telemetry.addData("A button", "Pressed");
        }
        else{
            telemetry.addData("A button", "Not Pressed");
        }
        telemetry.addData("A button state", aButton);

        double yL = -gamepad1.left_stick_y;

        if (yL>0){
            telemetry.addData("Left Stick y axis", "+VE");

        }
        else if (yL == 0) {
            telemetry.addData("Left Stick y axis", "NULL");

        }
        else{
            telemetry.addData("Left Stick y axis", "-VE");
        }
        telemetry.addData("Left Stick y value", yL);

        if (yL < 0.1 && yL > -0.1){
            telemetry.addData("Left Stick y axis", "in Dead Zone");
        }

        double motorSpeed = -gamepad1.left_stick_y;

        if (aButton){
            telemetry.addData("motor speed", motorSpeed);
            telemetry.addData("Turbo", "Activated");
        }

        else{
            motorSpeed *= 0.5;
            telemetry.addData("motor speed", motorSpeed);
        }


    }

    /* AND - &&
//       OR  - ||
        NOT - !
     */
}
