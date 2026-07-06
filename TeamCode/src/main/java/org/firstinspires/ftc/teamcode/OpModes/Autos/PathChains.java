package org.firstinspires.ftc.teamcode.OpModes.Autos;




import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;

import org.firstinspires.ftc.teamcode.Systems.Config.Hardware_Config;


public class PathChains {

//THIS IS EMPTY BECAUSE I WANTED THE NAME TO BE PATHCHAINS BUT HAVE A SEPRATE CLASS FOR EACH NEW PATH CHAINS. LEAVE THIS EMPTY UNLESS THERE IS SOMTHING THAT NEEDS TO CHANGE.
public static class NewpathChain{

    private Follower follower;
    public PathChain scorePreload, grabPickup1, scorePickup1, grabPickup2, scorePickup2, grabPickup3, scorePickup3, leave;
    public NewpathChain(Follower follower){
        this.follower = follower;
        buildPaths();
    }
    public void buildPaths(){
        scorePreload = follower.pathBuilder()
                .addPath(new BezierLine(Hardware_Config.startPose, Hardware_Config.scorePose))
                .setLinearHeadingInterpolation(Hardware_Config.startPose.getHeading(), Hardware_Config.scorePose.getHeading())
                .build();
        grabPickup1 = follower.pathBuilder()
                .addPath(new BezierLine(Hardware_Config.scorePose, Hardware_Config.pickup1Pose))
                .setLinearHeadingInterpolation(Hardware_Config.scorePose.getHeading(), Hardware_Config.pickup1Pose.getHeading())
                .build();
        scorePickup1 = follower.pathBuilder()
                .addPath(new BezierLine(Hardware_Config.pickup1Pose, Hardware_Config.scorePose))
                .setLinearHeadingInterpolation(Hardware_Config.pickup1Pose.getHeading(), Hardware_Config.scorePose.getHeading())
                .build();
        /* This is our grabPickup2 PathChain. We are using a single path with a BezierCurve (curved line). */
        grabPickup2 = follower.pathBuilder()
                .addPath(new BezierCurve(Hardware_Config.scorePose, new Pose(60, 54), Hardware_Config.pickup2Pose))
                .setLinearHeadingInterpolation(Hardware_Config.scorePose.getHeading(), Hardware_Config.pickup2Pose.getHeading())
                .build();
        /* This is our scorePickup2 PathChain. We are using a single path with a BezierCurve (curved line). */
        scorePickup2 = follower.pathBuilder()
                .addPath(new BezierCurve(Hardware_Config.pickup2Pose, new Pose(60, 54), Hardware_Config.scorePose))
                .setLinearHeadingInterpolation(Hardware_Config.pickup2Pose.getHeading(), Hardware_Config.scorePose.getHeading())
                .build();
        /* This is our grabPickup3 PathChain. We are using a single path with a BezierCurve (curved line). */
        grabPickup3 = follower.pathBuilder()
                .addPath(new BezierCurve(Hardware_Config.scorePose, new Pose(60, 30), Hardware_Config.pickup3Pose))
                .setLinearHeadingInterpolation(Hardware_Config.scorePose.getHeading(), Hardware_Config.pickup3Pose.getHeading())
                .build();
        /* This is our scorePickup3 PathChain. We are using a single path with a BezierCurve (curved line). */
        scorePickup3 = follower.pathBuilder()
                .addPath(new BezierCurve(Hardware_Config.pickup3Pose,new Pose(60, 30), Hardware_Config.scorePose))
                .setLinearHeadingInterpolation(Hardware_Config.pickup3Pose.getHeading(), Hardware_Config.scorePose.getHeading())
                .build();
        /* This is our leave PathChain. We are using a single path using a BezierLine (straight line).
         * We use Constant Interpolation here instead of Linear*/
        leave = follower.pathBuilder()
                .addPath(new BezierLine(Hardware_Config.scorePose, Hardware_Config.endPose))
                .setConstantHeadingInterpolation(Hardware_Config.scorePose.getHeading())
                .build();
    }
}



}
