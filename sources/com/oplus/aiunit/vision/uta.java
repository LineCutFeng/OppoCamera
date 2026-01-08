package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.oplus.aiunit.vision.xw1;
import java.lang.ref.WeakReference;

/* compiled from: ImageHandler.java */
/* loaded from: classes11.dex */
public final class uta extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference<xw1> f10970a;

    public uta(xw1 xw1) {
        super(Looper.getMainLooper());
        this.f10970a = new WeakReference<>(xw1);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Bitmap bitmap;
        xw1 xw1 = this.f10970a.get();
        if (xw1 != null) {
            int i = message.what;
            if (i == 1) {
                xw1.e++;
                xw1.b();
                xw1.a aVar = (xw1.a) message.obj;
                kg8.e("ImageHandler", "msg_update_thumbnail, task:" + aVar.toString(), null);
                y5m<Data> y5m = aVar.f;
                n5m n5m = y5m.b;
                Data data = y5m.f12418a;
                synchronized (aVar) {
                    bitmap = aVar.c;
                }
                n5m.c(new z5m(data, bitmap));
            } else if (i == 2) {
                xw1.e++;
                xw1.b();
            }
        }
    }
}
