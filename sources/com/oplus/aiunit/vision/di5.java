package com.oplus.aiunit.vision;

import android.app.Activity;
import android.os.Handler;
import android.os.Message;
import androidx.annotation.NonNull;

/* compiled from: DialogHelper.java */
/* loaded from: classes9.dex */
public final class di5 extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public tm1 f3286a = null;
    public final pn1 b;
    public final Activity c;

    public di5(@NonNull Activity activity, pn1 pn1) {
        super(activity.getMainLooper());
        this.b = null;
        this.c = activity;
        this.b = pn1;
    }

    public final boolean a() {
        Activity activity = this.c;
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return false;
        }
        return true;
    }

    public final void b() {
        removeMessages(0);
        Message obtain = Message.obtain();
        obtain.what = 1;
        sendMessage(obtain);
    }

    public final void c() {
        Message obtain = Message.obtain();
        obtain.what = 0;
        obtain.arg1 = 0;
        sendMessageDelayed(obtain, 300);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        boolean z = false;
        if (i != 0) {
            if (i != 1) {
                if (i == 2 && a()) {
                    tm1 tm1 = this.f3286a;
                    if (tm1 != null && tm1.f()) {
                        z = true;
                    }
                    if (z) {
                        int i2 = message.arg1;
                        tm1 tm12 = this.f3286a;
                        if (tm12 != null && (tm12 instanceof h6i)) {
                            ((h6i) tm12).o(i2);
                        }
                    }
                }
            } else if (a()) {
                tm1 tm13 = this.f3286a;
                if (tm13 != null && tm13.f()) {
                    z = true;
                }
                if (z) {
                    this.f3286a.b();
                }
            }
        } else if (a()) {
            tm1 tm14 = this.f3286a;
            if (tm14 != null && tm14.f()) {
                z = true;
            }
            if (!z) {
                pn1 pn1 = this.b;
                if (pn1 != null) {
                    tm1 a2 = pn1.a();
                    this.f3286a = a2;
                    a2.k();
                }
                int i3 = message.arg1;
                tm1 tm15 = this.f3286a;
                if (tm15 != null && (tm15 instanceof h6i)) {
                    ((h6i) tm15).o(i3);
                }
            }
        }
    }
}
