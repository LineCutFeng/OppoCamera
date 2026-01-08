package com.baidu.mshield.x0.d;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.baidu.mshield.x0.l.a;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.videoeditor.requestconverter.utils.TextUtil;
import org.json.JSONObject;

/* compiled from: AlarmUtil.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f993a;

    public static void a(Context context, long j) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            Intent intent = new Intent("com.baidu.mshield.x0.alarm.action");
            intent.setPackage(context.getPackageName());
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 100, intent, 201326592);
            alarmManager.cancel(broadcast);
            alarmManager.set(1, System.currentTimeMillis() + j, broadcast);
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public static int b(Context context) {
        try {
            String c = new a(context).c("plc33");
            if (!TextUtils.isEmpty(c)) {
                return new JSONObject(c).optJSONObject(TrackHelper.VALUE_SOURCE_QQ_0).optInt("t", 60);
            }
        } catch (Throwable th) {
            d.a(th);
        }
        return 60;
    }

    public static void c(Context context) {
        int b = new a(context).b();
        if (b == 0) {
            b = 24;
        }
        a(context, "com.baidu.mshield.x0.detect.app.fr", ((long) b) * TextUtil.ONE_HOUR, 1);
    }

    public static void a(Context context) {
        try {
            Intent intent = new Intent("com.baidu.mshield.x0.alarm.action");
            intent.setPackage(context.getPackageName());
            ((AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM)).cancel(PendingIntent.getBroadcast(context, 100, intent, 201326592));
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public static void a(Context context, boolean z) {
        f993a = z;
        a(context, new a(context));
        c(context);
        f993a = false;
    }

    public static void a(Context context, String str, long j, int i) {
        try {
            long currentTimeMillis = System.currentTimeMillis() + j;
            a aVar = new a();
            aVar.f992a = str;
            aVar.c = currentTimeMillis;
            aVar.b = i;
            a a2 = com.baidu.mshield.x0.f.a.a(context).a(str);
            if (a2 != null) {
                long j2 = a2.c;
                long n = new a(context).n();
                if (!f993a && j2 >= n) {
                    aVar.c = j2;
                }
            }
            com.baidu.mshield.x0.f.a.a(context).a(aVar);
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public static void a(Context context, a aVar) {
        if (aVar == null) {
            aVar = new a(context);
        }
        a(context, "com.baidu.mshield.x0.timer.pp.action", ((long) aVar.m()) * 60000, 0);
    }
}
