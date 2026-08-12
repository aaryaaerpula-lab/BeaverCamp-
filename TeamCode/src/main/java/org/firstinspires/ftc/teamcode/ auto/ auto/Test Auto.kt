package org.firstinspires.ftc.teamcode.opModes.auto.blue

import com.pedropathing.geometry.BezierLine
import com.pedropathing.geometry.Pose
import com.pedropathing.paths.PathChain
import com.qualcomm.robotcore.eventloop.opmode.Autonomous
import dev.nextftc.core.commands.Command
import dev.nextftc.core.commands.groups.SequentialGroup
import dev.nextftc.core.components.SubsystemComponent
import dev.nextftc.extensions.pedro.FollowPath
import dev.nextftc.extensions.pedro.PedroComponent
import dev.nextftc.ftc.NextFTCOpMode
import dev.nextftc.ftc.components.BulkReadComponent
import org.firstinspires.ftc.teamcode.opModes.subsystems.exampleSubsystem
import org.firstinspires.ftc.teamcode.pedroPathing.Constants

@Autonomous(name = "TestAuto")
class TestAuto : NextFTCOpMode() {

    init {
        addComponents(
            SubsystemComponent(exampleSubsystem),
            BulkReadComponent,
            PedroComponent(Constants::createFollower)
        )
    }

    val open = Pose(56.0, 8.0, Math.toRadians(90.0))
    val pointblank2 = Pose(18.8, 35.0, Math.toRadians(90.0))
    val pointblank3 = Pose(51.0, 6.0, Math.toRadians(90.0))
    val pointblank4 = Pose(12.4, 47.0, Math.toRadians(90.0))
    val pointblank5 = Pose(16.0, 81.0, Math.toRadians(90.0))
    val end = Pose(58.0, 9.0, Math.toRadians(90.0))

    lateinit var pathOne: PathChain
    lateinit var pathTwo: PathChain
    lateinit var pathThree: PathChain
    lateinit var pathFour: PathChain
    lateinit var pathFive: PathChain



    fun buildPaths() {

        pathOne = PedroComponent.follower.pathBuilder()
            .addPath(BezierLine(open, pointblank2))
            .setLinearHeadingInterpolation(open.heading, pointblank2.heading)
            .build()


        pathTwo = PedroComponent.follower.pathBuilder()
            .addPath(BezierLine(pointblank2, pointblank3))
            .setLinearHeadingInterpolation(pointblank2.heading, pointblank3.heading)
            .build()

        pathThree = PedroComponent.follower.pathBuilder()
            .addPath(BezierLine(pointblank3, pointblank4))
            .setLinearHeadingInterpolation(pointblank3.heading, pointblank4.heading)
            .build()

        pathFour = PedroComponent.follower.pathBuilder()
            .addPath(BezierLine(pointblank4, pointblank5))
            .setLinearHeadingInterpolation(pointblank4.heading, pointblank5.heading)
            .build()

        pathFive = PedroComponent.follower.pathBuilder()
            .addPath(BezierLine(pointblank5, end))
            .setLinearHeadingInterpolation(pointblank5.heading, end.heading)
            .build()
        end = PedroComponent.follower.pathBuilder()
            .addPath(BezierLine(pointblank5, end))
            .setLinearHeadingInterpolation(pointblank5.heading, end.heading)
            .build()

    }

    val autoRoutine: Command
        get() = SequentialGroup(
            FollowPath(pathOne),
            FollowPath(pathTwo),
            FollowPath(pathThree),
            FollowPath(pathFour),
            FollowPath(pathFive)
        )

    override fun onInit() {
        PedroComponent.follower.setMaxPower(0.8)
    }

    override fun onStartButtonPressed() {
        PedroComponent.follower.setStartingPose(open)
        buildPaths()
        autoRoutine.schedule()
    }

    override fun onStop() {}

    override fun onUpdate() {}
}
