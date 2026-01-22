// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import com.ctre.phoenix6.CANBus;

import poplib.control.FFConfig;
import poplib.control.PIDConfig;
import poplib.motor.ConversionConfig;
import poplib.motor.FollowerConfig;
import poplib.motor.Mode;
import poplib.motor.MotorConfig;

public final class Constants {

    public static final String CANIVORE_NAME = "cantBUS";
    public static final CANBus canbus = new CANBus(CANIVORE_NAME);

    // public static class Turret {
    //     public static final MotorConfig ROT_CONFIG = new MotorConfig(20, 
    //     25, false, PIDConfig.getPid(0.1, 0, 0, 0), Mode.COAST);
    //     public static final int GEAR_RATIO = 1; //check
    //     public static final FFConfig FF_CONFIG = new FFConfig(0, 0, 0);
    //     public static final AbsoluteEncoderConfig ABSOLUTE_CONFIG = 
    //     new AbsoluteEncoderConfig(21, Constants.canbus, Rotation2d.fromDegrees(0), false); //check offset
    // }

    public static class Pivot {
        public static final boolean TUNING_MODE = false;
        public static final MotorConfig PIVOT_MOTOR = new MotorConfig(40, Constants.CANIVORE_NAME, 40, false, new PIDConfig(0.1, 0, 0), Mode.BRAKE, new ConversionConfig());
        public static final double GEAR_RATIO = 1.0; // TODO: update with real gear ratio
        public static final FFConfig FF = new FFConfig(0);  // TODO: tune feedforward values
    }

    public static class Flywheel {
        public static final boolean TUNING_MODE = false;
        public static final MotorConfig leadConfig = new MotorConfig(50, Constants.CANIVORE_NAME, 40, false, new PIDConfig(0.1, 0, 0), Mode.COAST, new ConversionConfig());

    }
}