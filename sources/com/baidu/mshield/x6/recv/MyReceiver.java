package com.baidu.mshield.x6.recv;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.baidu.mshield.b.a.d;
import com.baidu.mshield.x6.EngineImpl;
import com.baidu.mshield.x6.b.b;
import com.baidu.mshield.x6.e.h;
import com.baidu.mshield.x6.f.f;
import com.baidu.mshield.x6.f.m.c;

/* loaded from: classes.dex */
public class MyReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f1033a = true;

    /* loaded from: classes.dex */
    public class a extends com.baidu.mshield.x6.f.m.a {
        public final /* synthetic */ Context b;
        public final /* synthetic */ Intent c;

        public a(MyReceiver myReceiver, Context context, Intent intent) {
            this.b = context;
            this.c = intent;
        }

        @Override // com.baidu.mshield.x6.f.m.a
        public void a() {
            MyReceiver.d(this.b, this.c);
        }
    }

    public static void a(Context context, Intent intent) {
        if (intent != null) {
            try {
                if (!EngineImpl.isUnload && intent.getPackage().equals(context.getPackageName())) {
                    String action = intent.getAction();
                    if (action.equals("com.baidu.mshield.x6.alarm.work.finger")) {
                        h.a(context).a(1, false);
                        com.baidu.mshield.b.c.a.a("report static alive for ALARM_WORK_DO_FINGER");
                        com.baidu.mshield.x6.f.a.b(context);
                    } else if (action.equals("com.baidu.mshield.x6.alarm.work.zid")) {
                        new b(context).g(false);
                        h.a(context).a(1);
                        com.baidu.mshield.b.c.a.a("report static alive for ALARM_WORK_DO_ZID");
                        com.baidu.mshield.x6.f.a.c(context);
                    }
                }
            } catch (Throwable th) {
                while (true) {
                    f.b(th);
                    return;
                }
            }
        }
    }

    public static synchronized void b(Context context, Intent intent) {
        synchronized (MyReceiver.class) {
            if (!EngineImpl.isUnload) {
                if (d.b(context)) {
                    if (!new b(context).n() && !h.b) {
                        h.a(context).a(5);
                    }
                    h.a(context).a(1, false);
                }
            }
        }
    }

    public static void c(Context context, Intent intent) {
        try {
            if (!EngineImpl.isUnload) {
                h.a(context).b();
            }
        } catch (Throwable th) {
            f.b(th);
        }
    }

    public static void d(Context context, Intent intent) {
        if (!EngineImpl.isUnload && intent != null) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action)) {
                action.getClass();
                if (!action.equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                    if (!action.equals("android.intent.action.SIM_STATE_CHANGED")) {
                        a(context, intent);
                    } else {
                        c(context, intent);
                    }
                } else if (!f1033a) {
                    b(context, intent);
                } else {
                    f1033a = false;
                }
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        c.b().a(new a(this, context, intent));
    }
}
