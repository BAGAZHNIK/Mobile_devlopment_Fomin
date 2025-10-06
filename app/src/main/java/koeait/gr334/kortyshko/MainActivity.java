package koeait.gr334.kortyshko;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.EditText;
import android.widget.TextView;
import android.view.View;

public class MainActivity extends AppCompatActivity {
    EditText ta;
    EditText tb;
    TextView lr;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ta = findViewById(R.id.txt_a);
        tb = findViewById(R.id.txt_b);
        lr = findViewById(R.id.txt_result);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public boolean isEmptyInput() {
        String sa = ta.getText().toString();
        String sb = tb.getText().toString();

        if (sa.isEmpty() || sb.isEmpty()) {
            lr.setText("Пустые строки!!!");
            return true;
        }
        return false;
    }

    public void my_add_click(View v)
    {
        if (isEmptyInput()) {
            return;
        }

        String sa = ta.getText().toString();
        String sb = tb.getText().toString();


        try {
            int a = Integer.parseInt(sa);
            int b = Integer.parseInt(sb);

            int c = a + b;

            String sc = String.valueOf(c);

            lr.setText(sc);
        } catch (NumberFormatException e) {
            lr.setText("Ошибка в числах");
        }
    }

    public void my_sub_click(View v)
    {
        if (isEmptyInput()) {
            return;
        }

        String sa = ta.getText().toString();
        String sb = tb.getText().toString();


        try {
            int a = Integer.parseInt(sa);
            int b = Integer.parseInt(sb);

            int c = a - b;

            String sc = String.valueOf(c);

            lr.setText(sc);
        } catch (NumberFormatException e) {
            lr.setText("Ошибка в числах");
        }
    }

    public void my_mul_click(View v)
    {
        if (isEmptyInput()) {
            return;
        }

        String sa = ta.getText().toString();
        String sb = tb.getText().toString();


        try {
            int a = Integer.parseInt(sa);
            int b = Integer.parseInt(sb);

            int c = a * b;

            String sc = String.valueOf(c);

            lr.setText(sc);
        } catch (NumberFormatException e) {
            lr.setText("Ошибка в числах");
        }
    }

    public void my_div_click(View v)
    {
        if (isEmptyInput()) {
            return;
        }

        String sa = ta.getText().toString();
        String sb = tb.getText().toString();


        try {
            int a = Integer.parseInt(sa);
            int b = Integer.parseInt(sb);

            if (b == 0) {
                lr.setText("Деление на ноль!");
                return;
            }

            int c = a / b;

            String sc = String.valueOf(c);

            lr.setText(sc);
        } catch (NumberFormatException e) {
            lr.setText("Ошибка в числах");
        }
    }
}