package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import com.oplus.aiunit.vision.b8i;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;

/* compiled from: StatisticsExceptionHandler.java */
/* loaded from: classes11.dex */
public final class h8l implements Thread.UncaughtExceptionHandler {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4967a;
    public final Thread.UncaughtExceptionHandler b = Thread.getDefaultUncaughtExceptionHandler();

    public h8l(Application application) {
        this.f4967a = application.getApplicationContext();
    }

    /* JADX INFO: finally extract failed */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        PrintWriter printWriter;
        String str;
        if (zzb.f13200a) {
            Log.d("OplusTrack-StatisticsExceptionHand", "StatisticsExceptionHandler: get the uncaughtException.");
        }
        try {
            StringWriter stringWriter = new StringWriter();
            printWriter = new PrintWriter(stringWriter);
            try {
                th.printStackTrace(printWriter);
                str = stringWriter.toString();
                printWriter.close();
            } catch (Exception e) {
                Log.e("OplusTrack-StatisticsExceptionHand", e.toString());
                printWriter.close();
                str = null;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (!TextUtils.isEmpty(str)) {
                Context context = this.f4967a;
                vc7 vc7 = new vc7(context);
                vc7.f = 1;
                ArrayMap<String, Object> arrayMap = vc7.b;
                arrayMap.put("time", 1);
                vc7.d = currentTimeMillis;
                arrayMap.put("time", Long.valueOf(currentTimeMillis));
                vc7.e = str;
                vc7.a("exception", str);
                b8i.a.f2259a.a(context, vc7);
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.b;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        } catch (Throwable th2) {
            printWriter.close();
            throw th2;
        }
    }
}
