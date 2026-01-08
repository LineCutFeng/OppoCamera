package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.BidiFormatter;
import android.widget.Toast;
import java.util.Locale;

/* compiled from: ToastUtil.java */
/* loaded from: classes10.dex */
public final class kim {

    /* renamed from: a  reason: collision with root package name */
    public static Toast f6341a;
    public static volatile Handler b;
    public static HandlerThread c;

    public static Handler a() {
        if (b == null) {
            synchronized (kim.class) {
                if (b == null) {
                    HandlerThread handlerThread = new HandlerThread("ToastWorkThread");
                    c = handlerThread;
                    handlerThread.start();
                    b = new Handler(c.getLooper());
                }
            }
        }
        return b;
    }

    public static void b(Context context) {
        Toast toast = f6341a;
        if (toast != null) {
            toast.cancel();
        }
        f6341a = Toast.makeText(context, "", 0);
    }

    public static void c(int i) {
        i(zt4.f13129a, i, 1);
    }

    public static void d(String str) {
        j(zt4.f13129a, 1, str);
    }

    public static void e(int i) {
        f(zt4.f13129a.getString(i));
    }

    public static void f(String str) {
        h(BidiFormatter.getInstance(Locale.getDefault()).unicodeWrap((CharSequence) str));
    }

    public static void g(int i) {
        i(zt4.f13129a, i, 0);
    }

    public static void h(CharSequence charSequence) {
        j(zt4.f13129a, 0, charSequence);
    }

    public static void i(Context context, int i, int i2) {
        if (i != 0) {
            try {
                a().post(new Runnable(context, i, i2) { // from class: com.oplus.aiunit.vision.jim

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ Context f5915a;
                    public final /* synthetic */ int b;
                    public final /* synthetic */ int c;

                    {
                        this.f5915a = r1;
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        kim.b(this.f5915a);
                        kim.f6341a.setText(this.b);
                        kim.f6341a.setDuration(this.c);
                        kim.f6341a.show();
                    }
                });
            } catch (Exception e) {
                kg8.d("ToastUtil", "showToast, e=" + e);
            }
        }
    }

    public static void j(Context context, int i, CharSequence charSequence) {
        if (charSequence != null) {
            try {
                a().post(new Runnable(context, i, charSequence) { // from class: com.oplus.aiunit.vision.iim

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ Context f5515a;
                    public final /* synthetic */ CharSequence b;
                    public final /* synthetic */ int c;

                    {
                        this.f5515a = r1;
                        this.b = r3;
                        this.c = r2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        kim.b(this.f5515a);
                        kim.f6341a.setText(this.b);
                        kim.f6341a.setDuration(this.c);
                        kim.f6341a.show();
                    }
                });
            } catch (Exception e) {
                kg8.d("ToastUtil", "showToast, e=" + e);
            }
        }
    }
}
