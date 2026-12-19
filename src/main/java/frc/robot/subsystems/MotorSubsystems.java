package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj.Encoder;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

    
public class MotorSubsystems extends SubsystemBase {
    private static final int MOTOR_PORT = 0; // Replace with the actual PWM port number for your motor controller
    private static final double MOTOR_SPEED = 0.5; // Replace with the desired motor speed (between -1.0 and 1.0)
    private final PWMSparkMax motor = new PWMSparkMax(MOTOR_PORT);
    private final Encoder encoder = new Encoder(0, 1); // Replace with the actual DIO ports for your encoder
    private final PIDController pidController = new PIDController(0.1, 0.0, 0.0); // Replace with your desired PID values

    public MotorSubsystems() {
        encoder.setDistancePerPulse(1.0/256.0);

        // Configure the PID controller if needed
        pidController.setTolerance(0.05); // Set the tolerance for reaching the target position
    }

    public double getPosition() {
        return encoder.getDistance();
    }

    public void forward() {
        motor.set(MOTOR_SPEED);
    }

    public void reverse() {
        motor.set(-MOTOR_SPEED);
    }

    public void stop() {
        motor.set(0);
    }

    public Command forwardCommand() { // Create a command that runs the motor forward when executed and stops it when interrupted or finished
       return runEnd(this::forward, this::stop);
    }

    public Command reverseCommand() { // Create a command that runs the motor in reverse when executed and stops it when interrupted or finished
        return runEnd(this::reverse, this::stop);
    }

    //drive to a specific position using PID control then stop the motor when the position is reached
    public Command goToPositionCommand(double setpoint){
        return run(() -> {
            double output = pidController.calculate(getPosition(), setpoint);
            motor.set(MathUtil.clamp(output, -MOTOR_SPEED, MOTOR_SPEED)); 
        })
        .beforeStarting(pidController::reset)
        .until (() -> pidController.atSetpoint())
        .finallyDo(interrupted -> stop());
    }

    @Override
    public void periodic() {
        SmartDashboard.putNumber("Motor Position", getPosition());
    }
}
