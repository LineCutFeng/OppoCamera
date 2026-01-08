package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.xw1;
import java.util.concurrent.Future;

/* compiled from: BitmapTask.java */
/* loaded from: classes11.dex */
public abstract class p52 implements wd8<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public int f8344a = 0;
    public o5o b;
    public Bitmap c;

    @Override // com.oplus.aiunit.vision.wd8
    public final void a(Future<Bitmap> future) {
        synchronized (this) {
            this.b = null;
            try {
                this.c = future.get();
            } catch (Exception e) {
                kg8.o("BitmapTask", "onFutureDone: ", e);
            }
            int i = 2;
            if (!future.isCancelled() || this.c != null) {
                Bitmap bitmap = this.c;
                if (bitmap == null) {
                    i = 3;
                }
                this.f8344a = i;
                b(bitmap);
                return;
            }
            if (this.f8344a == 1) {
                xw1.a aVar = (xw1.a) this;
                kg8.e("BaseThumbnailTask", "submitTask", null);
                this.b = aVar.g.i(aVar, this);
            } else {
                kg8.e("BaseThumbnailTask", "onCancel", null);
                ((xw1.a) this).d.obtainMessage(2, null).sendToTarget();
            }
        }
    }

    public abstract void b(Bitmap bitmap);

    public final String toString() {
        StringBuilder sb = new StringBuilder("BitmapTask{mState = ");
        sb.append(this.f8344a);
        sb.append(", mBitmap = ");
        return lg2.b(sb, this.c, '}');
    }
}
