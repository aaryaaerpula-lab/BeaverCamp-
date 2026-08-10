package org.firstinspires.ftc.teamcode.teleop

import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import dev.nextftc.bindings.BindingManager
import dev.nextftc.core.components.BindingsComponent
import dev.nextftc.core.components.SubsystemComponent
import dev.nextftc.ftc.Gamepads
import dev.nextftc.ftc.NextFTCOpMode
import dev.nextftc.ftc.components.BulkReadComponent
import dev.nextftc.hardware.driving.MecanumDriverControlled
import dev.nextftc.hardware.impl.MotorEx
import org.firstinspires.ftc.teamcode.opmodes.examplesubsystems

class teleop {

    @TeleOp(name = "MainTeleop")

    class teleop : NextFTCOpMode() {

        init {

            addComponents(

                SubsystemComponent(

                    examplesubsystems

                ),

                BindingsComponent,

                BulkReadComponent,

                //    PedroComponent(Constants::createFollower)

            )

        }

    }
    private val frontLeftName = "frontLeft"

    private val frontRightName = "frontRight"

    private val backLeftName = "backLeft"

    private val backRightName = "backRight

    private lateinit var frontLeftMotor: MotorEx

    private lateinit var frontRightMotor: MotorEx

    private lateinit var backLeftMotor: MotorEx

    private lateinit var backRightMotor: MotorEx

    private lateinit var driverControlled: MecanumDriverControlled

    frontLeftMotor = MotorEx(frontLeftName)

    frontRightMotor = MotorEx(frontRightName)

    backLeftMotor = MotorEx(backLeftName)

    backRightMotor = MotorEx(backRightName)


    override fun onInit() {

        frontLeftMotor = MotorEx(frontLeftName)

        frontRightMotor = MotorEx(frontRightName)

        backLeftMotor = MotorEx(backLeftName)

        backRightMotor = MotorEx(backRightName)



        frontLeftMotor.motor.zeroPowerBehavior = DcMotor.ZeroPowerBehavior.BRAKE

        frontRightMotor.motor.zeroPowerBehavior = DcMotor.ZeroPowerBehavior.BRAKE

        backLeftMotor.motor.zeroPowerBehavior = DcMotor.ZeroPowerBehavior.BRAKE

        backRightMotor.motor.zeroPowerBehavior = DcMotor.ZeroPowerBehavior.BRAKE
        )
        override fun onStartButtonPressed () {
            driverControlled = MecanumDriverControlled(
                frontLeftMotor,
                frontRightMotor,
                backLeftMotor,
                backRightMotor,
                Gamepads.gamepad1.leftStickY,
                Gamepads.gamepad1.leftStickX,
                Gamepads.gamepad1. rightStickX,
            )
        }

    }
    override fun onUpdate ( ){
        BindingManager.update()
        driverControlled.update()



    }
}





