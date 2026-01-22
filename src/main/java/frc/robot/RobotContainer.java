// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Flywheel;
import poplib.controllers.io.XboxIO;
import frc.robot.subsystems.Pivot;


public class RobotContainer {

    Flywheel flywheel = Flywheel.getInstance();
    XboxIO controller = XboxIO.getInstance();
    // Turret turret = Turret.getInstance();
    Pivot pivot = Pivot.getInstance();

    public RobotContainer() {
        // Configure the trigger bindings
        configureBindings();
    }

    private void configureBindings() {
        controller.getDriverTrigger(XboxController.Axis.kRightTrigger.value).onTrue(flywheel.updateSetpointCommand(800)).onFalse(flywheel.updateSetpointCommand(0));
        controller.getDriverTrigger(XboxController.Axis.kLeftTrigger.value).onTrue(flywheel.updateSetpointCommand(-800)).onFalse(flywheel.updateSetpointCommand(0));
        controller.getDriverTrigger(XboxController.Axis.kLeftX.value).onTrue(pivot.moveWristBy(-controller.getRawAxis(XboxController.Axis.kLeftX.value, controller.getOperatorController()), 0.1));
    }
    /**
     * Use this to pass the autonomous command to the main {@link Robot} class.
     *
     * @return the command to run in autonomous
     */
    public Command getAutonomousCommand() {
        // An example command will be run in autonomous
        return null;
    }
}
