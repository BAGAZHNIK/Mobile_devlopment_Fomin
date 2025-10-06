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
    EditText tc;
    TextView lr;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ta = findViewById(R.id.txt_a);
        tb = findViewById(R.id.txt_b);
        tc = findViewById(R.id.txt_c);
        lr = findViewById(R.id.txt_result);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // Функция проверки на пустую строку
    private boolean isEmptyInput() {
        String sa = ta.getText().toString();
        String sb = tb.getText().toString();

        if (sa.isEmpty() || sb.isEmpty()) {
            lr.setText("Введите оба числа");
            return true;
        }
        return false;
    }

    // Функция проверки на пустую строку для одного числа (для унарных операций)
    private boolean isEmptyInputC() {
        String sa = ta.getText().toString();

        if (sa.isEmpty()) {
            lr.setText("Введите число");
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

        float a = Float.parseFloat(sa);
        float b = Float.parseFloat(sb);

        float c = a + b;

        String sc = String.valueOf(c);

        lr.setText(sc);
    }

    public void my_sub_click(View v)
    {
        if (isEmptyInput()) {
            return;
        }

        String sa = ta.getText().toString();
        String sb = tb.getText().toString();

        float a = Float.parseFloat(sa);
        float b = Float.parseFloat(sb);

        float c = a - b;

        String sc = String.valueOf(c);

        lr.setText(sc);

    }

    public void my_mul_click(View v)
    {
        if (isEmptyInput()) {
            return;
        }

        String sa = ta.getText().toString();
        String sb = tb.getText().toString();

        float a = Float.parseFloat(sa);
        float b = Float.parseFloat(sb);

        float c = a * b;

        String sc = String.valueOf(c);

        lr.setText(sc);
    }

    public void my_div_click(View v)
    {
        if (isEmptyInput()) {
            return;
        }

        String sa = ta.getText().toString();
        String sb = tb.getText().toString();

        float a = Float.parseFloat(sa);
        float b = Float.parseFloat(sb);

        // Проверка деления на ноль
        if (b == 0.0f) {
            lr.setText("Деление на ноль!");
            return;
        }

        float c = a / b;

        String sc = String.valueOf(c);

        lr.setText(sc);
    }

    // Тригонометрические функции и другие операции
    public void my_sin_click(View v)
    {
        if (isEmptyInputC()) {
            return;
        }

        String sc = tc.getText().toString();

        float a = Float.parseFloat(sc);
        double radians = Math.toRadians(a);
        double result = Math.sin(radians);

        lr.setText(String.valueOf(result));

    }

    public void my_cos_click(View v)
    {
        if (isEmptyInputC()) {
            return;
        }

        String sc = tc.getText().toString();

        float a = Float.parseFloat(sc);
        double radians = Math.toRadians(a);
        double result = Math.cos(radians);

        lr.setText(String.valueOf(result));

    }

    public void my_tan_click(View v)
    {
        if (isEmptyInputC()) {
            return;
        }

        String sc = tc.getText().toString();

        float a = Float.parseFloat(sc);
        double radians = Math.toRadians(a);

        if (Math.cos(radians) == 0) {
            lr.setText("Недопустимый угол");
            return;
        }

        double result = Math.tan(radians);

        lr.setText(String.valueOf(result));

    }

    public void my_sqrt_click(View v)
    {
        if (isEmptyInputC()) {
            return;
        }

        String sc = tc.getText().toString();

        float a = Float.parseFloat(sc);

        if (a < 0) {
            lr.setText("Отрицательное число!");
            return;
        }

        double result = Math.sqrt(a);

        lr.setText(String.valueOf(result));
    }

    public void my_pow_click(View v)
    {
        if (isEmptyInput()) {
            return;
        }

        String sa = ta.getText().toString();
        String sb = tb.getText().toString();


        float a = Float.parseFloat(sa);
        float b = Float.parseFloat(sb);

        double result = Math.pow(a, b);

        lr.setText(String.valueOf(result));
    }
}