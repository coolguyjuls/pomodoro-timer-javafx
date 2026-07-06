package com.webapptest.pomodorotimerjavafx;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.util.Duration;

public class HelloController {
    @FXML
    private Label welcomeText;

//connects the label and button with the fx id to the controller java file here//
    @FXML
    private Button timerButton;

    @FXML
    private Label timerType;

    @FXML
    private Label timerDisplay;

    @FXML
    private VBox timerSettings;

    @FXML
    private Button setTimerButton;

    @FXML
    private Slider timerSliderFocus;
    @FXML
    private Slider timerSliderShortBreak;
    @FXML
    private Slider timerSliderLongBreak;



    @FXML
    private VBox timerSettingsBox;
    @FXML
    private VBox timerDisplayBox;
    @FXML
    private HBox sliderBox1;
    @FXML
    private HBox sliderBox2;
    @FXML
    private HBox sliderBox3;
    @FXML
    private VBox appWindow;

    @FXML
    private Label focusLabel;
    @FXML
    private Label shortBreakLabel;
    @FXML
    private Label longBreakLabel;

    PomodoroTimer testPomodoroTimer;
    AudioPlayer audioPlayer = new AudioPlayer();

//creates a test pomodoro object on launch
//    PomodoroTimer testPomodoroTimer = new PomodoroTimer(focusTime,1,1);

    Slider timerSlider = new Slider();
//creates a timeline to run the two methods to update the button and label text every second.
    Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
        timerButton.setText(getButtonText());
        timerDisplay.setText(getTimerDisplay());
        timerType.setText(getTimerType());
    }));

// a method called initialize that starts the timeline object with the play method when the controller object is created.
// Also Calls the setcyclecount method to be indefinite, so it runs indefinitely. Also I set the font for the timer display here.
    @FXML
    public void initialize(){
        testPomodoroTimer = new PomodoroTimer();
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
        timerDisplay.setFont(Font.font("Verdana", FontWeight.BOLD, 20));
        timerDisplay.setStyle("-fx-text-fill: #c9e4ca");
        timerType.setFont(Font.font("Verdana", FontWeight.BOLD, 20));
        timerType.setStyle("-fx-text-fill: #9dc5bb;");
        timerButton.setStyle("-fx-border-radius: 50;");
        timerSliderFocus.setSnapToTicks(true);
        timerSliderShortBreak.setSnapToTicks(true);
        timerSliderLongBreak.setSnapToTicks(true);
        appWindow.setStyle("-fx-background-color: #262626;");
        focusLabel.setFont(Font.font("Helvetica", FontWeight.NORMAL, 15));
        focusLabel.setStyle("-fx-text-fill: #c9e4ca");
        shortBreakLabel.setFont(Font.font("Helvetica", FontWeight.NORMAL, 15));
        shortBreakLabel.setStyle("-fx-text-fill: #c9e4ca;");
        longBreakLabel.setFont(Font.font("Helvetica", FontWeight.NORMAL, 15));
        longBreakLabel.setStyle("-fx-text-fill: #c9e4ca;");
        sliderBox1.setSpacing(50.0);
        sliderBox2.setSpacing(50.0);
        sliderBox3.setSpacing(50.0);

//        timerSliderFocus.setStyle("-fx-control-inner-background: #43aa8b; -fx-control-base: #43aa8b;");
//        timerSliderFocus.setStyle("-fx-control-base: #43aa8b");


    }
// calls method from the Pomodoro class for the pomodoro object to update the timers button text depending on
// the object's two states: isFinished and isRunning.
    private String getButtonText(){
        return testPomodoroTimer.updateTimerButtonText();
    }

    //Calls the updateTimerDisplay method from the pomodoro object to update the timers minute and
    // second display, using the objects timeLeft variable.
    private String getTimerDisplay(){
        return testPomodoroTimer.updateTimerDisplay();
    }

    protected String getTimerType(){
        int cycleCounter = testPomodoroTimer.getCycleCounter();
        int sessionFraction = (cycleCounter + 1 ) / 2;
        String timerTypeText;
        if(cycleCounter %2 == 0){
            timerTypeText = "BREAK";
        }else{
            timerTypeText = "FOCUS";
        }
        String timerType = timerTypeText+"("+sessionFraction+"/4)";
        return timerType;
    }

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("EAT poop");
    }
//Method that checks the pomodoro's state to call either the start or pauseResume method.
    @FXML
    protected void onStartButtonClick() {
        if(testPomodoroTimer.isFinished){
            testPomodoroTimer.start();
            System.out.println("timer has started");
            timerButton.setText("PAUSE");
        }
        else{
//            if(testPomodoroTimer.isRunning){
//                timerButton.setText("RESUME");
//            }else{
//                timerButton.setText("PAUSE");
//            }
            testPomodoroTimer.pauseResume();
//            startButton.setText("Pause");
            System.out.println("timer has paused/resumed.");
        }
    }

    @FXML
    protected void onSetButtonClick() {
//test fucntions below----------------------------------------------------------
//        long focusTime = (long) 1;
//        long shortBreakTime = (long) 1;
//        long longBreakTime = (long) 1;
//-------------------------------------------------------------------------------

        long focusTime = (long) timerSliderFocus.getValue();
        long shortBreakTime = (long) timerSliderShortBreak.getValue();
        long longBreakTime = (long) timerSliderLongBreak.getValue();
        testPomodoroTimer.setAudioPlayer(audioPlayer);
        testPomodoroTimer.setFocusTime(focusTime);
        testPomodoroTimer.setShortBreakTime(shortBreakTime);
        testPomodoroTimer.setLongBreakTime(longBreakTime);
        System.out.println("focus time is "+focusTime);
        System.out.println("short break time is "+shortBreakTime);
        System.out.println("long break time is "+longBreakTime);
        timerSettingsBox.setVisible(false);
        timerSettingsBox.setManaged(false);
        timerDisplayBox.setVisible(true);
        timerDisplayBox.setManaged(true);
    }

    @FXML
    protected void onPauseButtonClick() {testPomodoroTimer.pauseResume();}
}
