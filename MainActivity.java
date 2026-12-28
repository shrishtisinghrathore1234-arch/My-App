import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.view.View;
import android.graphics.Typeface;

public class MainActivity extends Activity {

    private TextView timerText, statusText, progressText;
    private ProgressBar progressBar;
    private Button startButton, stopButton, resetButton;

    private Handler handler = new Handler();
    private int seconds = 45;
    private int progress = 0;
    private boolean running = false;

    private int uplift = 1;
    private int undo = 1;
    private int hammer = 1;
    private int finger = 1;
    private int shuffle = 1;

    private Runnable timer = new Runnable() {
        @Override
        public void run() {
            if (!running) return;

            timerText.setText("Time: " + seconds + " sec");

            if (seconds > 0) {
                seconds--;
                handler.postDelayed(this, 1000);
            } else {
                running = false;
                statusText.setText("Time finished!");
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(25, 35, 25, 25);
        layout.setGravity(Gravity.CENTER_HORIZONTAL);
        layout.setBackgroundColor(Color.rgb(24, 28, 42));

        TextView heading = new TextView(this);
        heading.setText("CRAZY ALPACA ASSISTANT");
        heading.setTextColor(Color.WHITE);
        heading.setTextSize(23);
        heading.setTypeface(null, Typeface.BOLD);
        layout.addView(heading);

        timerText = new TextView(this);
        timerText.setText("Time: 45 sec");
        timerText.setTextColor(Color.YELLOW);
        timerText.setTextSize(35);
        timerText.setPadding(10, 30, 10, 20);
        layout.addView(timerText);

        statusText = new TextView(this);
        statusText.setText("Ready to start");
        statusText.setTextColor(Color.WHITE);
        statusText.setTextSize(18);
        layout.addView(statusText);

        startButton = makeButton("START 45 SECONDS");
        stopButton = makeButton("STOP");
        resetButton = makeButton("RESET");

        layout.addView(startButton);
        layout.addView(stopButton);
        layout.addView(resetButton);

        progressText = new TextView(this);
        progressText.setTextColor(Color.WHITE);
        progressText.setTextSize(18);
        progressText.setPadding(5, 20, 5, 10);
        layout.addView(progressText);

        progressBar = new ProgressBar(
            this, null,
            android.R.attr.progressBarStyleHorizontal
        );
        progressBar.setMax(16);
        layout.addView(progressBar);

        Button matchButton = makeButton("MARK ONE MATCH");
        layout.addView(matchButton);

        String[] powers = {
            "Uplift", "Undo", "Hammer", "Finger", "Shuffle"
        };

        for (String power : powers) {
            Button b = makeButton(power + " - USE");
            layout.addView(b);

            b.setOnClickListener(v -> {
                usePower(power);
            });
        }

        updateProgress();
        setContentView(layout);

        startButton.setOnClickListener(v -> startTimer());

        stopButton.setOnClickListener(v -> {
            running = false;
            handler.removeCallbacks(timer);
            statusText.setText("Stopped");
        });

        resetButton.setOnClickListener(v -> resetGame());

        matchButton.setOnClickListener(v -> {
            if (progress < 16) {
                progress++;
                updateProgress();
            }
        });
    }

    private Button makeButton(String name) {
        Button button = new Button(this);
        button.setText(name);
        button.setTextSize(14);
        return button;
    }

    private void startTimer() {
        if (running) return;

        if (seconds <= 0) {
            statusText.setText("Press RESET first");
            return;
        }

        running = true;
        statusText.setText("Timer running");
        handler.post(timer);
    }

    private void resetGame() {
        handler.removeCallbacks(timer);
        running = false;
        seconds = 45;
        progress = 0;

        uplift = undo = hammer = finger = shuffle = 1;

        timerText.setText("Time: 45 sec");
        statusText.setText("Ready to start");
        updateProgress();
    }

    private void updateProgress() {
        progressBar.setProgress(progress);
        progressText.setText(
            "Progress: " + progress + " / 16"
        );
    }

    private void usePower(String power) {
        int remaining = 0;

        switch (power) {
            case "Uplift":
                remaining = --uplift;
                break;
            case "Undo":
                remaining = --undo;
                break;
            case "Hammer":
                remaining = --hammer;
                break;
            case "Finger":
                remaining = --finger;
                break;
            case "Shuffle":
                remaining = --shuffle;
                break;
        }

        if (remaining < 0) {
            statusText.setText(power + " already used");
        } else {
            statusText.setText(power + " used");
        }
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacks(timer);
        super.onDestroy();
    }
}

