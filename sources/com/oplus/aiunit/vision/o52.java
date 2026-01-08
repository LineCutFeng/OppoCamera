package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.r0m;
import com.oplus.aiunit.vision.yw1;

/* compiled from: BitmapTask.java */
/* loaded from: classes11.dex */
public abstract class o52 implements vd8<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public int f7893a = 0;
    public r0m.f b;
    public Bitmap c;

    public abstract void b(Bitmap bitmap);

    @Override // com.oplus.aiunit.vision.vd8
    public final void c(qd8<Bitmap> qd8) {
        synchronized (this) {
            r0m.f fVar = null;
            this.b = null;
            this.c = qd8.get();
            int i = 2;
            if (!qd8.isCancelled() || this.c != null) {
                Bitmap bitmap = this.c;
                if (bitmap == null) {
                    i = 3;
                }
                this.f7893a = i;
                b(bitmap);
                return;
            }
            if (this.f7893a == 1) {
                yw1.a aVar = (yw1.a) this;
                r0m r0m = aVar.g;
                if (r0m == null) {
                    kg8.o("BaseThumbnailTask", "submitTask mThreadPool is null", null);
                } else {
                    fVar = r0m.b(null, aVar, this);
                }
                this.b = fVar;
            } else {
                kg8.e("BaseThumbnailTask", "onCancel", null);
                ((yw1.a) this).d.obtainMessage(2, null).sendToTarget();
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BitmapTask{mState = ");
        sb.append(this.f7893a);
        sb.append(", mBitmap = ");
        return lg2.b(sb, this.c, '}');
    }
}
