//package org.firstinspires.ftc.teamcode.OpModes.Autos;
//
//import com.pedropathing.follower.Follower;
//import com.pedropathing.geometry.BezierLine;
//import com.pedropathing.paths.PathChain;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.pedropathing.util.Timer;
//
//import org.firstinspires.ftc.teamcode.Systems.Config.Hardware_Config;
//import org.firstinspires.ftc.teamcode.pedroPathing.Constants;
//
//public class Brogan_Auto_sample extends OpMode {
//  private Follower follower;
//  private Timer pathTimer, opModeTimer;
//
//    public enum PathState {
//        //START-END POS
//        // DRIVE to pos
//        // Shoot
//        DRIVE_STARTPOS_SHOOT_POS,
//        SHOOT_PRELOAD,
//        DRIVE_AHOOTPOS_TO_ENDPOS
//    }
//
//
//    PathState pathState;
//    private PathChain driveStarPostToShootPos,driveShootPosEndPos;
//
//    public void buildPaths(){
//        // Put in coordinates for starting Pose > ending pose
//        driveStarPostToShootPos = follower.pathBuilder()
//                .addPath(new BezierLine(Hardware_Config.start_pose, Hardware_Config.shoot_pose))
//                .setLinearHeadingInterpolation(Hardware_Config.start_pose.getHeading(), Hardware_Config.shoot_pose.getHeading())
//                .build();
//        driveShootPosEndPos = follower.pathBuilder()
//                .addPath(new BezierLine(Hardware_Config.shoot_pose, Hardware_Config.end_pose))
//                .setLinearHeadingInterpolation(Hardware_Config.shoot_pose.getHeading(), Hardware_Config.end_pose.getHeading())
//                .build();
//
//    }
//    public void statepathUpdate(){
//        switch (pathState){
//            case DRIVE_STARTPOS_SHOOT_POS:
//                follower.followPath(driveStarPostToShootPos, true);
//                pathState = PathState.SHOOT_PRELOAD;
//                break;
//            case SHOOT_PRELOAD:
//                // check that 5 secs is up
//                if (!follower.isBusy() && pathTimer.getElapsedTimeSeconds()> 5){
//                 follower.followPath(driveStarPostToShootPos, true);
//                 setPathState(PathState.DRIVE_AHOOTPOS_TO_ENDPOS);
//                }
//                break;
//            case DRIVE_AHOOTPOS_TO_ENDPOS:
//                // ALL DONE OFF THE LINE THE END!
//                if (!follower.isBusy()){
//                    telemetry.addLine("DONE ALL PATHS.");
//                    //transition to next stage
//                }
//            default:
//                telemetry.addLine("No state commanded");
//                break;
//        }
//    }
//    public void setPathState(PathState newState){
//        pathState = newState;
//        pathTimer.resetTimer();
//    }
//    public void init(){
//        pathState =PathState.DRIVE_STARTPOS_SHOOT_POS;
//        pathTimer=new Timer();
//        opModeTimer= new Timer();
//        follower = Constants.createFollower(hardwareMap);
//    }
//    public void start(){
//        opModeTimer.resetTimer();
//        setPathState(pathState);
//    }
//
//
//    @Override
//    public void loop() {
//        follower.update();
//        statepathUpdate();
//
//        //TELEMETRY
//    }
//}
