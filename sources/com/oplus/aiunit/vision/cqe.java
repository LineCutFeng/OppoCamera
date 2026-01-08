package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.aiunit.vision.b8i;
import com.videoeditor.requestconverter.utils.TimeUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: PageVisitAgent.java */
/* loaded from: classes11.dex */
public final class cqe {

    /* compiled from: PageVisitAgent.java */
    /* loaded from: classes11.dex */
    public static final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final Context f2955a;
        public final String b;
        public final long c;
        public final int d;

        public a(Context context, String str, long j, int i) {
            this.f2955a = context;
            this.b = str;
            this.c = j;
            this.d = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            JSONArray jSONArray;
            long j = this.c;
            String str = this.b;
            Context context = this.f2955a;
            int i = this.d;
            if (i == 0) {
                jwc jwc = kmh.f6385a;
                long b = jwc.b("activity.end.time", -1);
                long b2 = jwc.b("activity.start.time", -1);
                long a2 = ((long) jwc.a("session.timeout", 30)) * 1000;
                if (j - b2 >= a2 && (-1 == b || b >= j || j - b >= a2)) {
                    if (zzb.f13200a) {
                        Log.i("OplusTrack-AppStartAgent", "调用AppStart");
                    }
                    b8i.a.f2259a.a(context, new b51(context, new SimpleDateFormat(TimeUtil.FULL_FORMAT).format(new Date())));
                    cqe.c(context);
                }
                HashMap hashMap = jwc.f6075a;
                hashMap.put("activity.start.time", String.valueOf(j));
                hashMap.put("current.activity", str);
            } else if (i == 1) {
                jwc jwc2 = kmh.f6385a;
                long b3 = jwc2.b("activity.start.time", -1);
                int i2 = (int) ((j - b3) / 1000);
                if (str.equals(jwc2.c("current.activity", "")) && i2 >= 0 && -1 != b3) {
                    try {
                        String c = jwc2.c("pagevisit.routes", "");
                        int a3 = jwc2.a("pagevisit.duration", 0);
                        if (!TextUtils.isEmpty(c)) {
                            jSONArray = new JSONArray(c);
                            if (jSONArray.length() >= 10) {
                                cqe.c(context);
                                jSONArray = new JSONArray();
                            }
                        } else {
                            jSONArray = new JSONArray();
                        }
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(str);
                        jSONArray2.put(i2);
                        jSONArray.put(jSONArray2);
                        kmh.a(a3 + i2);
                        jSONArray.toString();
                        jwc2.f6075a.put("pagevisit.routes", "");
                    } catch (JSONException e) {
                        zzb.e("PageVisitAgent", new ui7(e));
                    } catch (Exception e2) {
                        Log.e("OplusTrack-PageVisitAgent", e2.toString());
                        kmh.f6385a.f6075a.put("pagevisit.routes", "");
                        kmh.a(0);
                    }
                }
                kmh.f6385a.f6075a.put("activity.end.time", String.valueOf(j));
            }
        }
    }

    public static void a(Context context) {
        if (context != null) {
            long currentTimeMillis = System.currentTimeMillis();
            String simpleName = context.getClass().getSimpleName();
            if (zzb.f13200a) {
                Log.i("OplusTrack-PageVisitAgent", "onPause: ".concat(simpleName));
            }
            n5o.a(new a(context, simpleName, currentTimeMillis, 1));
            return;
        }
        Log.e("OplusTrack-PageVisitAgent", "onPause() called without context.");
    }

    public static void b(Context context) {
        if (context != null) {
            long currentTimeMillis = System.currentTimeMillis();
            String simpleName = context.getClass().getSimpleName();
            if (zzb.f13200a) {
                Log.i("OplusTrack-PageVisitAgent", "onResume: ".concat(simpleName));
            }
            n5o.a(new a(context, simpleName, currentTimeMillis, 0));
            return;
        }
        Log.e("OplusTrack-PageVisitAgent", "onPause() called without context.");
    }

    public static void c(Context context) {
        jwc jwc = kmh.f6385a;
        String c = jwc.c("pagevisit.routes", "");
        int a2 = jwc.a("pagevisit.duration", 0);
        if (!TextUtils.isEmpty(c)) {
            dqe dqe = new dqe(context);
            dqe.f = c;
            dqe.a("activities", c);
            long j = (long) a2;
            dqe.e = j;
            dqe.b.put("duration", Long.valueOf(j));
            String format = new SimpleDateFormat(TimeUtil.FULL_FORMAT).format(new Date());
            dqe.d = format;
            dqe.a("time", format);
            b8i.a.f2259a.a(context, dqe);
        }
        kmh.a(0);
        jwc.f6075a.put("pagevisit.routes", "");
    }
}
