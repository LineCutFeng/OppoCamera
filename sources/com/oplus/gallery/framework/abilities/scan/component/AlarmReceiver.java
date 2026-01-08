package com.oplus.gallery.framework.abilities.scan.component;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.oplus.aiunit.vision.an8;
import com.oplus.aiunit.vision.at8;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qpi;
import com.oplus.aiunit.vision.qz1;
import com.oplus.aiunit.vision.tpi;
import com.oplus.aiunit.vision.uam;
import com.oplus.gallery.framework.abilities.scan.manager.GalleryScanSyncTaskManager;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.util.Calendar;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class AlarmReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f14231a = 0;

    /* loaded from: classes9.dex */
    public class a implements tpi.b {
        @Override // com.oplus.aiunit.vision.tpi.b
        public final void a(@NonNull HashMap<String, qpi> hashMap) {
            GalleryScanSyncTaskManager.INSTANCE.doAllDataScan(0);
        }

        @Override // com.oplus.aiunit.vision.tpi.b
        public final void onFailure(int i) {
            GalleryScanSyncTaskManager.INSTANCE.doAllDataScan(0);
        }
    }

    public static long a() {
        Calendar instance = Calendar.getInstance();
        long b = b(2, instance);
        return b + ((long) (Math.random() * ((double) (b(5, instance) - b))));
    }

    public static long b(int i, Calendar calendar) {
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(11, i);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static void c(long j, Context context) {
        kg8.d("AlarmReceiver", "sendIntent: " + uam.j(j));
        Intent intent = new Intent(context, AlarmReceiver.class);
        intent.setAction("com.oplus.gallery.action.trigger.detect");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (alarmManager == null) {
            return;
        }
        if (alarmManager.canScheduleExactAlarms()) {
            alarmManager.setExactAndAllowWhileIdle(0, j, broadcast);
        } else {
            alarmManager.setWindow(0, j, TextUtil.ONE_DAY, broadcast);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if3.b("onReceive, action:", action, "AlarmReceiver", null);
        if (action != null && action.equalsIgnoreCase("com.oplus.gallery.action.trigger.detect")) {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            Calendar instance = Calendar.getInstance();
            long currentTimeMillis = System.currentTimeMillis();
            long b = b(5, instance);
            boolean z = at8.e;
            long j = TextUtil.ONE_DAY;
            if (!z) {
                kg8.e("AlarmReceiver", "onReceive, test mode, start scan!", null);
            } else if (powerManager == null || !powerManager.isInteractive()) {
                kg8.e("AlarmReceiver", "onReceive, screen off, start scan!", null);
            } else {
                long j2 = currentTimeMillis + 1800000;
                if (j2 < b) {
                    kg8.e("AlarmReceiver", "onReceive, screen on, delay half hour to alarm!", null);
                } else {
                    kg8.e("AlarmReceiver", "onReceive, screen on, half hour later will exceed max start time, alarm abandon!", null);
                    j2 = a() + TextUtil.ONE_DAY;
                }
                c(j2, context);
                return;
            }
            if (qz1.c(false) || an8.a(context)) {
                tpi.b(context, new a(), false, "AlarmReceiver");
                j = an8.d();
                if (j == 0) {
                    j = 172800000;
                }
                kg8.F("AlarmReceiver", "sendIntent delay time " + j);
            }
            if (currentTimeMillis > b) {
                c(currentTimeMillis + j, context);
            } else {
                c(a() + j, context);
            }
        }
    }
}
