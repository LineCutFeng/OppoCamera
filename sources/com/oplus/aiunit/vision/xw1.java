package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.util.LruCache;
import android.widget.ImageView;
import androidx.annotation.WorkerThread;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: BaseThumbnailLoader.java */
/* loaded from: classes11.dex */
public abstract class xw1<Data> {
    public static final ConcurrentHashMap<String, b> g = new ConcurrentHashMap<>();
    public static final c h = new c((int) ((Runtime.getRuntime().maxMemory() / 1024) / 6));

    /* renamed from: a  reason: collision with root package name */
    public final LinkedList<a> f12295a = new LinkedList<>();
    public final ConcurrentHashMap<ImageView, a> b = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Data, a> c = new ConcurrentHashMap<>();
    public t5o d = null;
    public int e = 12;
    public final uta f = new uta(this);

    /* compiled from: BaseThumbnailLoader.java */
    /* loaded from: classes11.dex */
    public static class a<Data> extends p52 implements ecb<Bitmap> {
        public final uta d;
        public final b<Data> e;
        public final y5m<Data> f;
        public final t5o g;

        public a(uta uta, t5o t5o, y5m<Data> y5m, b<Data> bVar) {
            this.d = uta;
            this.f = y5m;
            this.g = t5o;
            this.e = bVar;
        }

        @Override // com.oplus.aiunit.vision.p52
        public final void b(Bitmap bitmap) {
            Bitmap bitmap2;
            kg8.e("BaseThumbnailTask", "onLoadComplete, bitmap :" + bitmap, null);
            y5m<Data> y5m = this.f;
            zr2.e(new StringBuilder("getRequestKey, mTargetTag:"), y5m.c, "ThumbnailRequest", null);
            String str = y5m.c;
            synchronized (this) {
                bitmap2 = this.c;
            }
            ConcurrentHashMap<String, b> concurrentHashMap = xw1.g;
            synchronized (xw1.class) {
                if (!(str == null || bitmap2 == null)) {
                    if (!bitmap2.isRecycled()) {
                        xw1.h.put(str, bitmap2);
                    }
                }
            }
            this.d.obtainMessage(1, this).sendToTarget();
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.ecb
        public final Bitmap e(fcb fcb) {
            return this.e.b(this.f.f12418a);
        }
    }

    /* compiled from: BaseThumbnailLoader.java */
    /* loaded from: classes11.dex */
    public interface b<Data> {
        void a();

        @WorkerThread
        Bitmap b(Object obj);
    }

    /* compiled from: BaseThumbnailLoader.java */
    /* loaded from: classes11.dex */
    public static class c extends LruCache<String, Bitmap> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [boolean, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // android.util.LruCache
        public final void entryRemoved(boolean z, String str, Bitmap bitmap, Bitmap bitmap2) {
            String str2 = str;
            kg8.e("BaseThumbnailLoader", "entryRemoved, evicted: " + z + ", key :" + str2 + ", oldValue: " + bitmap, null);
            if (z) {
                ConcurrentHashMap<String, b> concurrentHashMap = xw1.g;
                b bVar = concurrentHashMap.get(str2);
                if (bVar != null) {
                    bVar.a();
                }
                concurrentHashMap.remove(str2);
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // android.util.LruCache
        public final int sizeOf(String str, Bitmap bitmap) {
            return bitmap.getByteCount() / 1024;
        }
    }

    public static void a(ConcurrentHashMap concurrentHashMap) {
        if (!concurrentHashMap.isEmpty()) {
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                a aVar = (a) entry.getValue();
                synchronized (aVar) {
                    if (aVar.f8344a == 1) {
                        aVar.f8344a = 0;
                        o5o o5o = aVar.b;
                        if (o5o != null) {
                            o5o.cancel(false);
                        }
                    }
                }
            }
            concurrentHashMap.clear();
        }
    }

    public final void b() {
        while (this.e > 0 && !this.f12295a.isEmpty()) {
            a removeFirst = this.f12295a.removeFirst();
            if (removeFirst != null) {
                this.e--;
                ConcurrentHashMap<String, b> concurrentHashMap = g;
                y5m<Data> y5m = removeFirst.f;
                zr2.e(new StringBuilder("getRequestKey, mTargetTag:"), y5m.c, "ThumbnailRequest", null);
                concurrentHashMap.put(y5m.c, removeFirst.e);
                synchronized (removeFirst) {
                    if (removeFirst.f8344a == 0) {
                        removeFirst.f8344a = 1;
                        if (removeFirst.b == null) {
                            kg8.e("BaseThumbnailTask", "submitTask", null);
                            removeFirst.b = removeFirst.g.i(removeFirst, removeFirst);
                        }
                    }
                }
            }
        }
    }
}
