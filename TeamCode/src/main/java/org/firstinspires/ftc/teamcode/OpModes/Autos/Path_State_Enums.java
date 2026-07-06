package org.firstinspires.ftc.teamcode.OpModes.Autos;

public enum Path_State_Enums {
    //All Path_States here,
    //What are pathStates?
    // They are like the names of the path from one place to another, so like Des Moines to New York.
    //Use Separaters to make your life easier, so like Movement, Action, Status.


    // Movement States
     DRIVE_TO_SET,
     DRIVE_TO_GOAL,
     DRIVE_TO_END,


    // Action States
     INTAKING,
     OUTTAKING,
     TRANSFERRING,


    // Status States
     START,
     IDLE,
     DONE;



}