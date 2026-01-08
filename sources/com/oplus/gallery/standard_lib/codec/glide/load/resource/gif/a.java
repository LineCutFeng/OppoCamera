package com.oplus.gallery.standard_lib.codec.glide.load.resource.gif;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Preconditions;
import com.oplus.aiunit.vision.d2c;
import com.oplus.aiunit.vision.g19;
import com.oplus.aiunit.vision.oum;
import com.oplus.aiunit.vision.t42;
import com.oplus.aiunit.vision.v6l;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;

/* compiled from: GifFrameLoader.java */
/* loaded from: classes10.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final g19 f15527a;
    public final t42 d;
    public boolean e;
    public boolean f;
    public RunnableC1015a g;
    public boolean h;
    public Bitmap i;
    public RunnableC1015a j;
    public final HandlerThread k;
    public final Handler l;
    public int m;
    public int n;
    public final ArrayList c = new ArrayList();
    public final Handler b = new Handler(Looper.getMainLooper(), new c());
    public final int o = VideoUtils.VIDEO_RESOLUTION_1440;
    public final int p = 3168;

    /* compiled from: GifFrameLoader.java */
    @VisibleForTesting
    /* renamed from: com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static class RunnableC1015a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final t42 f15528a;
        public final g19 b;
        public final Handler c;
        public final int d;
        public final long e;
        public final int f;
        public final int g;
        public Bitmap h;

        public RunnableC1015a(g19 g19, t42 t42, Handler handler, int i, long j, int i2, int i3) {
            this.b = g19;
            this.f15528a = t42;
            this.c = handler;
            this.d = i;
            this.f = i2;
            this.g = i3;
            this.e = j;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Handler handler = this.c;
            t42 t42 = this.f15528a;
            try {
                Bitmap b = this.b.b();
                this.h = b;
                if (b != null) {
                    Bitmap a2 = oum.a(t42, b, this.f, this.g);
                    Bitmap bitmap = this.h;
                    if (a2 != bitmap) {
                        t42.a(bitmap);
                    }
                    this.h = a2;
                    handler.sendMessageAtTime(handler.obtainMessage(1, this), this.e);
                }
            } catch (Exception e) {
                Log.e("DelayTarget", "run, e=" + e);
            }
        }
    }

    /* compiled from: GifFrameLoader.java */
    /* loaded from: classes10.dex */
    public interface b {
        void a();
    }

    /* compiled from: GifFrameLoader.java */
    /* loaded from: classes10.dex */
    public class c implements Handler.Callback {
        public c() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i = message.what;
            a aVar = a.this;
            if (i == 1) {
                aVar.b((RunnableC1015a) message.obj);
                return true;
            } else if (i != 2) {
                return false;
            } else {
                aVar.getClass();
                Bitmap bitmap = ((RunnableC1015a) message.obj).h;
                if (bitmap == null || bitmap.isRecycled()) {
                    return false;
                }
                aVar.d.a(bitmap);
                return false;
            }
        }
    }

    public a(d2c d2c, v6l v6l, Bitmap bitmap) {
        this.f15527a = v6l;
        this.d = d2c;
        HandlerThread handlerThread = new HandlerThread("gifFrame");
        this.k = handlerThread;
        handlerThread.start();
        this.l = new Handler(handlerThread.getLooper());
        this.i = (Bitmap) Preconditions.checkNotNull(bitmap);
        if (!bitmap.isRecycled()) {
            bitmap.getAllocationByteCount();
        }
        this.m = bitmap.getWidth();
        this.n = bitmap.getHeight();
    }

    @SuppressLint({"RestrictedApi"})
    public final void a() {
        if (this.e && !this.f) {
            RunnableC1015a aVar = this.j;
            if (aVar != null) {
                this.j = null;
                b(aVar);
                return;
            }
            this.f = true;
            g19 g19 = this.f15527a;
            long uptimeMillis = SystemClock.uptimeMillis() + ((long) g19.f());
            g19.d();
            this.l.post(new RunnableC1015a(g19, this.d, this.b, g19.a(), uptimeMillis, this.o, this.p));
        }
    }

    @VisibleForTesting
    public final void b(RunnableC1015a aVar) {
        this.f = false;
        boolean z = this.h;
        Handler handler = this.b;
        if (z) {
            handler.obtainMessage(2, aVar).sendToTarget();
        } else if (!this.e) {
            this.j = aVar;
        } else {
            if (aVar.h != null) {
                Bitmap bitmap = this.i;
                if (bitmap != null) {
                    this.d.a(bitmap);
                    this.i = null;
                }
                RunnableC1015a aVar2 = this.g;
                this.g = aVar;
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
}
