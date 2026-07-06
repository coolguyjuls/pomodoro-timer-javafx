package com.webapptest.pomodorotimerjavafx;

import java.util.Timer;

public class PomodoroTimer {
    boolean isRunning = false;
    boolean isFinished = true;
    long timeLeft;
    Timer timer;
    CustomTimerTask timerTask;
    int cycleCounter;
    long focusTime;
    long shortBreakTime;
    long longBreakTime;
    //test object below for audioplayer
    AudioPlayer audioPlayer;

    PomodoroTimer(long userInput){
        this.timeLeft = userInput * 60;
        this.isRunning = false;
        this.cycleCounter = 1;
    }

    PomodoroTimer(long focusTime, long shortBreakTime, long longBreakTime, AudioPlayer audioPlayer){
//        this.timeLeft = userInput * 60;
        this.isRunning = false;
        this.cycleCounter = 1;

        this.focusTime = focusTime * 60;
        this.shortBreakTime = shortBreakTime * 60;
        this.longBreakTime = longBreakTime * 60;
        this.audioPlayer = audioPlayer;

    }

    PomodoroTimer(){
        this.isRunning = false;
        this.cycleCounter = 1;
    }

    public void pauseResume(){
        if(!isRunning){
            System.out.println("timer resumed...");
            isRunning = true;
            timer = new Timer();
            //added 'audio player' below
            timerTask = new CustomTimerTask(this.timeLeft, timer,  PomodoroTimer.this, audioPlayer);
            timer.scheduleAtFixedRate(timerTask, 0, 1000);
        }else{
            isRunning = false;
            timerTask.cancel();
            timer.cancel();
            System.out.println("Timer paused.");
        }
    }

    public void start(){
        this.isFinished = false;
        this.isRunning = true;
        timer = new Timer();
        if(this.cycleCounter /  2 == 4) {
            //added audioplayer to the three customtimertask object creaters below
            timerTask = new CustomTimerTask(this.longBreakTime, timer, PomodoroTimer.this, audioPlayer);
            timer.scheduleAtFixedRate(timerTask, 0, 1000);
            System.out.println("Long break Timer started.");
        } else if (this.cycleCounter %2 == 0) {
            timerTask = new CustomTimerTask(this.shortBreakTime, timer, PomodoroTimer.this, audioPlayer);
            timer.scheduleAtFixedRate(timerTask, 0, 1000);
            System.out.println("short break Timer started.");
        } else{
            timerTask = new CustomTimerTask(this.focusTime, timer, PomodoroTimer.this, audioPlayer);
            timer.scheduleAtFixedRate(timerTask, 0, 1000);
            System.out.println("Focus Timer started.");
    }
    }

    public void updateTimeLeft(long timeLeft){
            this.timeLeft = timeLeft;
    }

//print to console test function
    public void getTimeLeft(){
        System.out.println("Time Left : " + (this.timeLeft/60) + ":" + (this.timeLeft%60));
    }

    public void updateCycleCounter(){
        if (this.cycleCounter >=9){
            this.cycleCounter = 1;

        }else{
            this.cycleCounter++;
        }
    }

    public String updateTimerButtonText(){
        if (isFinished){
            return "START";
        }
        else if (isRunning){
            return "PAUSE";
        }
        else {
            return "RESUME";
        }
    }

    public String updateTimerDisplay(){
        long minutes = this.timeLeft/60;
        long seconds = this.timeLeft%60;
        String display = String.format("%02d:%02d", minutes, seconds);
        return display;
    }

    public int getCycleCounter(){
        return this.cycleCounter;
    }

    public void setFocusTime(long focusTime){
        if (focusTime == 0){
            focusTime = 1;
        }
        this.focusTime = focusTime * 60;
        //this works pretty well, sets time so that the focus time is immediately updated into the display before it starts.;
        this.timeLeft = this.focusTime;
    }

    public void setShortBreakTime(long shortBreakTime){
        this.shortBreakTime = shortBreakTime * 60;
    }
    public void setLongBreakTime(long longBreakTime){
        this.longBreakTime = longBreakTime * 60;
    }

    public void setAudioPlayer(AudioPlayer audioPlayer){
        this.audioPlayer = audioPlayer;
    }

}
