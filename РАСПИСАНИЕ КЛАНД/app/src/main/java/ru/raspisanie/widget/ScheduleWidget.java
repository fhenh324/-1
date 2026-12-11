package ru.raspisanie.widget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.RemoteViews;

import java.util.Calendar;

public class ScheduleWidget extends AppWidgetProvider {

    static final String ACTION_NEXT = "ru.raspisanie.widget.NEXT_DAY";
    static final String PREFS = "widget_prefs";

    private static final String[] MONTHS = {
            "января", "февраля", "марта", "апреля", "мая", "июня",
            "июля", "августа", "сентября", "октября", "ноября", "декабря"
    };

    private static final int[] ROW = {R.id.row0, R.id.row1, R.id.row2, R.id.row3, R.id.row4, R.id.row5, R.id.row6, R.id.row7};
    private static final int[] START = {R.id.ts0, R.id.ts1, R.id.ts2, R.id.ts3, R.id.ts4, R.id.ts5, R.id.ts6, R.id.ts7};
    private static final int[] END = {R.id.te0, R.id.te1, R.id.te2, R.id.te3, R.id.te4, R.id.te5, R.id.te6, R.id.te7};
    private static final int[] CARD = {R.id.card0, R.id.card1, R.id.card2, R.id.card3, R.id.card4, R.id.card5, R.id.card6, R.id.card7};
    private static final int[] BAR = {R.id.bar0, R.id.bar1, R.id.bar2, R.id.bar3, R.id.bar4, R.id.bar5, R.id.bar6, R.id.bar7};
    private static final int[] NAME = {R.id.name0, R.id.name1, R.id.name2, R.id.name3, R.id.name4, R.id.name5, R.id.name6, R.id.name7};
    private static final int[] ROOM = {R.id.room0, R.id.room1, R.id.room2, R.id.room3, R.id.room4, R.id.room5, R.id.room6, R.id.room7};

    private static final int[] CARD_BG = {
            R.drawable.card_0, R.drawable.card_1, R.drawable.card_2,
            R.drawable.card_3, R.drawable.card_4
    };

    @Override
    public void onUpdate(Context context, AppWidgetManager manager, int[] ids) {
        RemoteViews views = build(context);
        for (int id : ids) {
            manager.updateAppWidget(id, views);
        }
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (ACTION_NEXT.equals(action)) {
            int next = (currentDay(context) + 1) % ScheduleData.DAYS.length;
            context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                    .edit()
                    .putInt("day", next)
                    .putString("on", todayKey())
                    .apply();
            refreshAll(context);
        } else if (Intent.ACTION_DATE_CHANGED.equals(action)
                || Intent.ACTION_TIME_CHANGED.equals(action)
                || Intent.ACTION_TIMEZONE_CHANGED.equals(action)) {
            refreshAll(context);
        } else {
            super.onReceive(context, intent);
        }
    }

    private static void refreshAll(Context context) {
        AppWidgetManager manager = AppWidgetManager.getInstance(context);
        int[] ids = manager.getAppWidgetIds(new ComponentName(context, ScheduleWidget.class));
        RemoteViews views = build(context);
        for (int id : ids) {
            manager.updateAppWidget(id, views);
        }
    }

    /** 0 = понедельник ... 5 = суббота; в воскресенье показываем понедельник. */
    private static int todayIndex() {
        int dow = Calendar.getInstance().get(Calendar.DAY_OF_WEEK);
        return dow == Calendar.SUNDAY ? 0 : dow - 2;
    }

    private static String todayKey() {
        Calendar c = Calendar.getInstance();
        return c.get(Calendar.YEAR) + "-" + c.get(Calendar.DAY_OF_YEAR);
    }

    /** День, который нужно показать: выбранный нажатием (только в течение сегодняшней даты) или сегодняшний. */
    private static int currentDay(Context context) {
        android.content.SharedPreferences p = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        if (todayKey().equals(p.getString("on", ""))) {
            int d = p.getInt("day", todayIndex());
            if (d >= 0 && d < ScheduleData.DAYS.length) {
                return d;
            }
        }
        return todayIndex();
    }

    private static String dateFor(int dayIndex) {
        Calendar c = Calendar.getInstance();
        int dow = c.get(Calendar.DAY_OF_WEEK);
        int mondayOffset = (dow == Calendar.SUNDAY) ? 1 : (2 - dow);
        c.add(Calendar.DAY_OF_MONTH, mondayOffset + dayIndex);
        return c.get(Calendar.DAY_OF_MONTH) + " " + MONTHS[c.get(Calendar.MONTH)];
    }

    private static String plural(int n) {
        int a = n % 10;
        int b = n % 100;
        String word;
        if (a == 1 && b != 11) {
            word = "урок";
        } else if (a >= 2 && a <= 4 && (b < 12 || b > 14)) {
            word = "урока";
        } else {
            word = "уроков";
        }
        return n + " " + word;
    }

    private static RemoteViews build(Context context) {
        int day = currentDay(context);
        ScheduleData.Day d = ScheduleData.DAYS[day];
        ScheduleData.Lesson[] lessons = d.lessons;
        int n = Math.min(lessons.length, ROW.length);

        RemoteViews v = new RemoteViews(context.getPackageName(), R.layout.widget_schedule);
        v.setTextViewText(R.id.title, d.fullName);
        v.setTextViewText(R.id.chip, plural(n));

        String sub = dateFor(day);
        if (n > 0) {
            sub += " · до " + ScheduleData.TIMES[lessons[n - 1].bell][1];
        }
        v.setTextViewText(R.id.subtitle, sub);

        for (int i = 0; i < ROW.length; i++) {
            if (i < n) {
                ScheduleData.Lesson x = lessons[i];
                String[] t = ScheduleData.TIMES[x.bell];
                int color = x.color % CARD_BG.length;
                v.setViewVisibility(ROW[i], View.VISIBLE);
                v.setTextViewText(START[i], t[0]);
                v.setTextViewText(END[i], t[1]);
                v.setTextViewText(NAME[i], x.name);
                v.setTextViewText(ROOM[i], x.room);
                v.setInt(CARD[i], "setBackgroundResource", CARD_BG[color]);
                v.setInt(BAR[i], "setBackgroundColor", ScheduleData.BARS[color]);
            } else {
                v.setViewVisibility(ROW[i], View.GONE);
            }
        }

        Intent next = new Intent(context, ScheduleWidget.class);
        next.setAction(ACTION_NEXT);
        PendingIntent pi = PendingIntent.getBroadcast(
                context, 0, next,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        v.setOnClickPendingIntent(R.id.root, pi);
        return v;
    }
}
