package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@Disabled
@TeleOp
public class GamePadPractice extends OpMode {

    @Override
    public void init() {

    }

    @Override
    public void loop() {
        // 50x a second

        double forwardLeft = -gamepad1.left_stick_y;
        double forwardRight = -gamepad1.right_stick_y;

        telemetry.addData("xL", gamepad1.left_stick_x);
        telemetry.addData("yL", forwardLeft);
        telemetry.addData("a",gamepad1.a);
        telemetry.addData("xR", gamepad1.right_stick_x);
        telemetry.addData("yR", forwardRight);
        telemetry.addData("b", gamepad1.b);

        double differenceX = gamepad1.left_stick_x - gamepad1.right_stick_x;

        telemetry.addData("diff in x", differenceX);

        double sumTriggers = gamepad1.left_trigger + gamepad1.left_trigger;

        telemetry.addData("sum of triggers", sumTriggers);
    }
}
