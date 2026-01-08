package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.widget.ImageView;
import com.oplus.aiunit.vision.yw1;
import java.lang.ref.WeakReference;

/* compiled from: ImageHandler.java */
/* loaded from: classes11.dex */
public final class tta extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference<yw1> f10518a;

    public tta(yw1 yw1) {
        super(Looper.getMainLooper());
        this.f10518a = new WeakReference<>(yw1);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        x5m x5m;
        wb5 wb5;
        Bitmap bitmap;
        yw1 yw1 = this.f10518a.get();
        if (yw1 != null) {
            int i = message.what;
            if (i == 1) {
                yw1.f++;
                yw1.b();
                yw1.a aVar = (yw1.a) message.obj;
                kg8.e("ImageHandler", "msg_update_thumbnail, task: " + aVar, null);
                if (aVar != null && (x5m = aVar.f) != null && (wb5 = (wb5) x5m.b) != null) {
                    Object obj = x5m.f11986a;
                    synchronized (aVar) {
                        bitmap = aVar.c;
                    }
                    ImageView imageView = wb5.f11630a.get();
                    if (imageView != null) {
                        Object tag = imageView.getTag();
                        if (tag == null || tag.equals(obj)) {
                            imageView.setImageBitmap(bitmap);
                        }
                    }
                }
            } else if (i == 2) {
                yw1.f++;
                yw1.b();
            }
        }
    }
}
