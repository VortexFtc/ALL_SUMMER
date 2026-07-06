package org.firstinspires.ftc.teamcode.OpModes.Autos;

import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.pedropathing.follower.Follower;


import com.pedropathing.ivy.Command;



public class AutoRoutines {

    public static Command autoRoutine(Follower follower, PathChains.NewpathChain paths){
        return sequential(
                follow(follower, paths.scorePreload),
                follow(follower, paths.grabPickup1, true),

                /* Go Back To Score Command*/
                follow(follower, paths.scorePickup1, true),

                /* Collect 3 Artifacts Command*/
                follow(follower, paths.grabPickup2, true),

                /* Go Back To Score Command*/
                follow(follower, paths.scorePickup2, true),

                /* Collect 3 Artifacts Command*/
                follow(follower, paths.grabPickup3, true),

                /* Go Back To Score Command*/
                follow(follower, paths.scorePickup3, true),

                /* Leave Start Line Command*/
                follow(follower, paths.leave, true)




        );
    }
}
