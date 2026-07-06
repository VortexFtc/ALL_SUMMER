package org.firstinspires.ftc.teamcode.Systems.Config;

import com.pedropathing.geometry.Pose;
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

    public static  final Pose startPose = new Pose(22, 122, Math.toRadians(324)); // Start Pose of our robot. This is against the goal facing AWAY
    public static  final Pose scorePose = new Pose(60, 84, Math.toRadians(135)); // Scoring Pose of our robot.
    public static  final Pose pickup1Pose = new Pose(17, 84, Math.toRadians(180)); // Highest (First Set) of Artifacts from the Spike Mark.
    public static  final Pose pickup2Pose = new Pose(12, 60, Math.toRadians(180)); // Middle (Second Set) of Artifacts from the Spike Mark.
    public static  final Pose pickup3Pose = new Pose(12, 36, Math.toRadians(180)); // Lowest (Third Set) of Artifacts from the Spike Mark.
    public static  final Pose endPose = new Pose (60, 105); // Final Pose of our robot, off the starting line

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
