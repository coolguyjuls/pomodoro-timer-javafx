package com.webapptest.pomodorotimerjavafx;

import java.util.Timer;
import java.util.TimerTask;

public class CustomTimerTask extends TimerTask {
    long countTimer;
    Timer timer;
    PomodoroTimer pomodoroTimer;
    AudioPlayer audioPlayer;

    CustomTimerTask(long countTimer, Timer timer, PomodoroTimer pomodoroTimer, AudioPlayer audioPlayer) {
        this.countTimer = countTimer;
        this.timer = timer;
        this.pomodoroTimer = pomodoroTimer;
        this.audioPlayer = audioPlayer;
    }
    @Override
    public void run() {
        if (countTimer > 0) {
//            System.out.println("testing - " + countTimer);
            countTimer--;
            pomodoroTimer.updateTimeLeft(countTimer);
            pomodoroTimer.getTimeLeft();
            pomodoroTimer.updateTimerDisplay();
            pomodoroTimer.updateTimerButtonText();
        }else{
            System.out.println("Times up!");
            pomodoroTimer.updateTimeLeft(countTimer);
            pomodoroTimer.updateCycleCounter();
            pomodoroTimer.isFinished = true;
            audioPlayer.playSound();
            pomodoroTimer.updateTimerDisplay();
            pomodoroTimer.updateTimerButtonText();
            System.out.println("from thw xcustomer timer task, the cycle counter is now : "+pomodoroTimer.cycleCounter+"\n");
            this.cancel();
            timer.cancel();


        }
    }
}
