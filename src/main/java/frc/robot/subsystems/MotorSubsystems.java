package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import edu.wpi.first.wpilibj2.command.Command;
    
public class MotorSubsystems extends SubsystemBase {
    private static final int MOTOR_PORT = 0; // Replace with the actual PWM port number for your motor controller
    private static final double MOTOR_SPEED = 0.5; // Replace with the desired motor speed (between -1.0 and 1.0)
    private final PWMSparkMax motor = new PWMSparkMax(MOTOR_PORT);

    public void forward() {
        motor.set(MOTOR_SPEED);
    }

    public void reverse() {
        motor.set(-MOTOR_SPEED);
    }

    public void stop() {
        motor.set(0);
    }

    public Command forwardsCommand() { // Create a command that runs the motor forward when executed and stops it when interrupted or finished
       return runEnd(this::forward, this::stop);
    }

    public Command reverseCommand() { // Create a command that runs the motor in reverse when executed and stops it when interrupted or finished
        return runEnd(this::reverse, this::stop);
    }
}
