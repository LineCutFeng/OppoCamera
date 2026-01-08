package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.cl5;
import com.oplus.aiunit.vision.f19;
import com.oplus.aiunit.vision.fvi;
import com.oplus.aiunit.vision.im5;
import com.oplus.aiunit.vision.isd;
import com.oplus.aiunit.vision.l9n;
import com.oplus.aiunit.vision.lvi;
import com.oplus.aiunit.vision.m5n;
import com.oplus.aiunit.vision.mum;
import com.oplus.aiunit.vision.n15;
import com.oplus.aiunit.vision.nd7;
import com.oplus.aiunit.vision.qui;
import com.oplus.aiunit.vision.u42;
import com.oplus.aiunit.vision.w6l;
import java.util.ArrayList;

/* compiled from: GifFrameLoader.java */
/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final f19 f1272a;
    public final Handler b;
    public final ArrayList c = new ArrayList();
    public final fvi d;
    public final u42 e;
    public boolean f;
    public boolean g;
    public qui<Bitmap> h;
    public C0061a i;
    public boolean j;
    public C0061a k;
    public Bitmap l;
    public mum<Bitmap> m;
    public C0061a n;
    public int o;
    public int p;
    public int q;

    /* compiled from: GifFrameLoader.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.resource.gif.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0061a extends n15<Bitmap> {
        public final Handler d;
        public final int e;
        public final long f;
        public Bitmap g;

        public C0061a(Handler handler, int i, long j) {
            this.d = handler;
            this.e = i;
            this.f = j;
        }

        @Override // com.oplus.aiunit.vision.osl
        public final void c(@Nullable Drawable drawable) {
            this.g = null;
        }

        @Override // com.oplus.aiunit.vision.osl
        public final void g(@NonNull Object obj) {
            this.g = (Bitmap) obj;
            Handler handler = this.d;
            handler.sendMessageAtTime(handler.obtainMessage(1, this), this.f);
        }
    }

    /* compiled from: GifFrameLoader.java */
    /* loaded from: classes5.dex */
    public interface b {
        void a();
    }

    /* compiled from: GifFrameLoader.java */
    /* loaded from: classes5.dex */
    public class c implements Handler.Callback {
        public c() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i = message.what;
            a aVar = a.this;
            if (i == 1) {
                aVar.b((C0061a) message.obj);
                return true;
            } else if (i != 2) {
                return false;
            } else {
                aVar.d.d((C0061a) message.obj);
                return false;
            }
        }
    }

    public a(com.bumptech.glide.a aVar, w6l w6l, int i, int i2, m5n m5n, Bitmap bitmap) {
        u42 u42 = aVar.f1249a;
        com.bumptech.glide.c cVar = aVar.c;
        fvi e = com.bumptech.glide.a.e(cVar.getBaseContext());
        fvi e2 = com.bumptech.glide.a.e(cVar.getBaseContext());
        e2.getClass();
        qui<Bitmap> A = new qui(e2.f4297a, e2, Bitmap.class, e2.b).A(fvi.k).A(((lvi) ((lvi) new lvi().e(cl5.f2836a).y()).u()).l(i, i2));
        this.d = e;
        Handler handler = new Handler(Looper.getMainLooper(), new c());
        this.e = u42;
        this.b = handler;
        this.h = A;
        this.f1272a = w6l;
        c(m5n, bitmap);
    }

    public final void a() {
        if (this.f && !this.g) {
            C0061a aVar = this.n;
            if (aVar != null) {
                this.n = null;
                b(aVar);
                return;
            }
            this.g = true;
            f19 f19 = this.f1272a;
            long uptimeMillis = SystemClock.uptimeMillis() + ((long) f19.f());
            f19.d();
            this.k = new C0061a(this.b, f19.a(), uptimeMillis);
            qui<Bitmap> F = this.h.A((lvi) new lvi().t(new isd(Double.valueOf(Math.random())))).F(f19);
            F.E(this.k, null, F, nd7.f7559a);
        }
    }

    @VisibleForTesting
    public final void b(C0061a aVar) {
        this.g = false;
        boolean z = this.j;
        Handler handler = this.b;
        if (z) {
            handler.obtainMessage(2, aVar).sendToTarget();
        } else if (!this.f) {
            this.n = aVar;
        } else {
            if (aVar.g != null) {
                Bitmap bitmap = this.l;
                if (bitmap != null) {
                    this.e.a(bitmap);
                    this.l = null;
                }
                C0061a aVar2 = this.i;
                this.i = aVar;
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    ((b) arrayList.get(size)).a();
                }
                if (aVar2 != null) {
                    handler.obtainMessage(2, aVar2).sendToTarget();
                }
            }
            a();
        }
    }

    public final void c(mum<Bitmap> mum, Bitmap bitmap) {
        im5.b(mum);
        this.m = mum;
        im5.b(bitmap);
        this.l = bitmap;
        this.h = this.h.A(new lvi().w(mum, true));
        this.o = l9n.c(bitmap);
        this.p = bitmap.getWidth();
        this.q = bitmap.getHeight();
    }
}
