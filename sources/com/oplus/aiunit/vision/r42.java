package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import java.util.concurrent.Future;

/* compiled from: BitmapLoader.java */
/* loaded from: classes10.dex */
public abstract class r42 implements wd8<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public volatile int f9270a = 0;
    public volatile Future<Bitmap> b;
    public volatile Bitmap c;

    @Override // com.oplus.aiunit.vision.wd8
    public final synchronized void a(Future<Bitmap> future) {
        int i;
        this.b = null;
        if (!future.isCancelled()) {
            try {
                Bitmap bitmap = future.get();
                if (bitmap != null) {
                    this.c = bitmap;
                }
            } catch (Exception e) {
                kg8.o("BitmapLoader", "onFutureDone: ", e);
            }
            if (this.f9270a == 4) {
                if (this.c != null) {
                    k(this.c);
                    this.c = null;
                }
                return;
            }
            if (this.c == null) {
                i = 3;
            } else {
                i = 2;
            }
            this.f9270a = i;
            i(this.c);
            return;
        }
        if (this.f9270a == 1) {
            this.b = n(this);
        }
    }

    public final synchronized void f() {
        if (this.f9270a == 1) {
            this.f9270a = 0;
            if (this.b != null) {
                this.b.cancel(false);
            }
            h();
        }
    }

    public final boolean g() {
        if (this.f9270a == 2) {
            return true;
        }
        return false;
    }

    public abstract void i(@Nullable Bitmap bitmap);

    public final synchronized void j() {
        this.f9270a = 4;
        if (this.c != null) {
            k(this.c);
            this.c = null;
        }
        if (this.b != null) {
            this.b.cancel(false);
        }
        h();
    }

    public abstract void k(Bitmap bitmap);

    public final synchronized void l() {
        if (this.f9270a == 0) {
            this.f9270a = 1;
            if (this.b == null) {
                this.b = n(this);
            }
        }
    }

    public final synchronized void m(wd8 wd8) {
        if (this.f9270a == 0) {
            this.f9270a = 1;
            if (this.b == null) {
                this.b = n(new wd8(wd8) { // from class: com.oplus.aiunit.vision.q42
                    public final /* synthetic */ wd8 b;

                    {
                        this.b = r2;
                    }

                    @Override // com.oplus.aiunit.vision.wd8
                    public final void a(Future future) {
                        r42 r42 = r42.this;
                        r42.getClass();
                        this.b.a(future);
                        r42.a(future);
                    }
                });
            }
        }
    }

    public abstract o5o n(wd8 wd8);

    public String toString() {
        StringBuilder sb = new StringBuilder("BitmapLoader{mState=");
        sb.append(this.f9270a);
        sb.append(", mBitmap=");
        return lg2.b(sb, this.c, '}');
    }

    public void h() {
    }
}
