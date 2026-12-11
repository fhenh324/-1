package ru.raspisanie.widget;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        int pad = (int) (24 * getResources().getDisplayMetrics().density);
        TextView t = new TextView(this);
        t.setPadding(pad, pad * 2, pad, pad);
        t.setTextSize(18);
        t.setText("Приложение «Расписание» установлено.\n\n"
                + "Чтобы добавить виджет: зажмите пустое место на рабочем столе, "
                + "выберите «Виджеты», найдите «Расписание» и перетащите его на экран.\n\n"
                + "Нажатие на виджет показывает следующий день. "
                + "На следующий день он сам вернётся к сегодняшнему.");
        setContentView(t);
    }
}
