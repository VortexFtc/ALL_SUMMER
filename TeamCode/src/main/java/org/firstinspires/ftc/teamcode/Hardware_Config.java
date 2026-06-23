package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Hardware_Config {
    public DcMotorEx left_front_motor;
    public DcMotorEx right_front_motor;
    public DcMotorEx left_back_motor;
    public DcMotorEx right_back_motor;
    public DcMotorEx intake_motor;
    public Servo transfer_right_servo;
    public Servo transfer_left_servo;
    public DcMotorEx outtake_motor;

    public Hardware_Config(HardwareMap config){
        left_front_motor = config.get(DcMotorEx.class, "left_front_motor");
        right_front_motor = config.get(DcMotorEx.class, "right_front_motor");
        left_back_motor = config.get(DcMotorEx.class, "left_back_motor");
        right_back_motor = config.get(DcMotorEx.class, "right_back_motor");
        intake_motor = config.get(DcMotorEx.class,"intake_motor");
        transfer_right_servo = config.get(Servo.class, "transfer_right_servo");
        transfer_left_servo = config.get(Servo.class, "transfer_left_servo");
        outtake_motor = config.get(DcMotorEx.class,"outtake_motor");
    }

}
