package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import com.oplus.log.Logger;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.HashMap;

/* compiled from: ActivityInfoCollect.java */
/* loaded from: classes.dex */
public final class cbo implements sco {
    public static tco d;

    /* renamed from: a  reason: collision with root package name */
    public int f2716a = 0;
    public boolean b = false;
    public a c;

    /* compiled from: ActivityInfoCollect.java */
    /* loaded from: classes.dex */
    public static class a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<Activity> f2717a;

        public a(Activity activity) {
            this.f2717a = new WeakReference<>(activity);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Bitmap bitmap;
            Activity activity = this.f2717a.get();
            if (activity != null) {
                int i = message.what;
                if (i == 123) {
                    View rootView = activity.getWindow().getDecorView().getRootView();
                    try {
                        Method declaredMethod = View.class.getDeclaredMethod("createSnapshot", Bitmap.Config.class, Integer.TYPE, Boolean.TYPE);
                        declaredMethod.setAccessible(true);
                        bitmap = (Bitmap) declaredMethod.invoke(rootView, Bitmap.Config.RGB_565, -1, Boolean.FALSE);
                    } catch (Throwable th) {
                        if (Logger.isDebug()) {
                            th.printStackTrace();
                        }
                        bitmap = null;
                    }
                    if (bitmap == null) {
                        try {
                            rootView.setDrawingCacheEnabled(true);
                            rootView.buildDrawingCache(true);
                            bitmap = Bitmap.createBitmap(rootView.getDrawingCache());
                            rootView.setDrawingCacheEnabled(false);
                        } catch (Throwable th2) {
                            if (Logger.isDebug()) {
                                th2.printStackTrace();
                            }
                        }
                    }
                    if (bitmap != null) {
                        HashMap hashMap = new HashMap();
                        hashMap.put("activity_name", (String) message.obj);
                        ((jco) cbo.d).a(new cco("screenshot", bitmap, (byte) 4, null, hashMap));
                    }
                } else if (i == 124) {
                    ((jco) cbo.d).a(new cco("Network_Info", uco.a(), (byte) 4, null, null));
                }
            }
        }
    }

    public cbo(tco tco) {
        d = tco;
    }

    @Override // com.oplus.aiunit.vision.sco
    public final void a(Context context) {
        if (d != null) {
            String simpleName = ((Activity) context).getClass().getSimpleName();
            c(context, true, this.b);
            this.b = false;
            ((jco) d).a(new cco("activity_lifecycle", simpleName.concat(" start "), (byte) 4, null, null));
        }
    }

    @Override // com.oplus.aiunit.vision.sco
    public final void b(Context context) {
        boolean z;
        if (d != null) {
            Activity activity = (Activity) context;
            ((jco) d).a(new cco("activity_lifecycle", activity.getClass().getSimpleName().concat(" stop "), (byte) 4, null, null));
            if (activity.getChangingConfigurations() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.b = z;
            c(null, false, z);
        }
    }

    public final void c(Context context, boolean z, boolean z2) {
        if (d != null) {
            if (z) {
                int i = this.f2716a;
                this.f2716a = i + 1;
                if (i == 0 && !z2) {
                    ((jco) d).a(new cco("session", "session start", (byte) 4, null, null));
                    if (this.c == null) {
                        this.c = new a((Activity) context);
                    }
                    this.c.sendEmptyMessage(124);
                    return;
                }
                return;
            }
            int i2 = this.f2716a - 1;
            this.f2716a = i2;
            if (i2 == 0 || z2) {
                ((jco) d).a(new cco("session", "session end", (byte) 4, null, null));
            }
        }
    }
}
