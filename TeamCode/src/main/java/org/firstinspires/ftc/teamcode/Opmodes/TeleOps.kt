package org.firstinspires.ftc.teamcode.Opmodes

object TeleOps {
    @TeleOp(name = "MainTeleop")

    class MainTeleop : NextFTCOpMode() {

        init {

            addComponents(

                SubsystemComponent(

                    Intake, Spindexer, Shooter, Turret

                ),

                BindingsComponent,

                BulkReadComponent,

                PedroComponent(Constants::createFollower)

            )

        }
}