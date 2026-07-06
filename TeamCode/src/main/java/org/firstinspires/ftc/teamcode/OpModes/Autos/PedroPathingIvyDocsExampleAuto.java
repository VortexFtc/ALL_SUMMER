package org.firstinspires.ftc.teamcode.OpModes.Autos;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.pedropathing.ivy.Scheduler;

import org.firstinspires.ftc.teamcode.Systems.Config.Hardware_Config;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

public class PedroPathingIvyDocsExampleAuto extends LinearOpMode {

    private Follower follower;

    @Override
    public void runOpMode() {
        // These will run when the OpMode is initiated
        Scheduler.reset();

        // 1. Initialize your single follower instance
        follower = Constants.createFollower(hardwareMap);


        // 2. Instantiate your paths file, passing the follower into it
        PathChains.NewpathChain paths = new PathChains.NewpathChain(follower);

        // Set the starting pose from your hardware config
        follower.setStartingPose(Hardware_Config.startPose);

        waitForStart();

        // 3. Pass BOTH the follower and the paths instance into your static autoRoutine method
        Scheduler.schedule(AutoRoutines.autoRoutine(follower, paths));

        while (opModeIsActive()) {
            // Update the follower and execute the scheduler every loop
            follower.update();
            Scheduler.execute();

            // Feedback to Driver Hub for debugging
            telemetry.addData("x", follower.getPose().getX());
            telemetry.addData("y", follower.getPose().getY());
            telemetry.addData("heading", follower.getPose().getHeading());
            telemetry.update();
        }
    }
}