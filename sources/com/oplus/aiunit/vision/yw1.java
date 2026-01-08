package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.util.LruCache;
import android.widget.ImageView;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.r0m;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: BaseThumbnailLoader.java */
/* loaded from: classes11.dex */
public abstract class yw1<Data> {
    public static final ConcurrentHashMap<String, b> h = new ConcurrentHashMap<>();
    public static final c i = new c((int) ((Runtime.getRuntime().maxMemory() / 1024) / 6));

    /* renamed from: a  reason: collision with root package name */
    public r0m f12742a;
    public final LinkedList<a> b = new LinkedList<>();
    public final ConcurrentHashMap<ImageView, a> c = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Data, a> d = new ConcurrentHashMap<>();
    public final Object e = new Object();
    public int f = 12;
    public final tta g = new tta(this);

    /* compiled from: BaseThumbnailLoader.java */
    /* loaded from: classes11.dex */
    public static class a<Data> extends o52 implements r0m.b<Bitmap> {
        public final tta d;
        public final b<Data> e;
        public final x5m f;
        public final r0m g;

        public a(tta tta, r0m r0m, x5m x5m, b<Data> bVar) {
            this.d = tta;
            this.f = x5m;
            this.g = r0m;
            this.e = bVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.r0m.b
        public final Bitmap a(r0m.c cVar) {
            x5m x5m = this.f;
            Bitmap b = this.e.b(x5m.f11986a);
            if (b != null) {
                ms.a(x5m.c);
            }
            return b;
        }

        @Override // com.oplus.aiunit.vision.o52
        public final void b(Bitmap bitmap) {
            Bitmap bitmap2;
            kg8.e("BaseThumbnailTask", "onLoadComplete, bitmap :" + bitmap, null);
            x5m x5m = this.f;
            ms.a(x5m.c);
            String str = ((String) x5m.d);
            synchronized (this) {
                bitmap2 = this.c;
            }
            ConcurrentHashMap<String, b> concurrentHashMap = yw1.h;
            synchronized (yw1.class) {
                if (!(str == null || bitmap2 == null)) {
                    if (!bitmap2.isRecycled()) {
                        yw1.i.put(str, bitmap2);
                    }
                }
            }
            this.d.obtainMessage(1, this).sendToTarget();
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
                ConcurrentHashMap<String, b> concurrentHashMap = yw1.h;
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

    public yw1() {
        this.f12742a = null;
        this.f12742a = r0m.a();
    }

    public static void a(ConcurrentHashMap concurrentHashMap) {
        if (!concurrentHashMap.isEmpty()) {
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                a aVar = (a) entry.getValue();
                x5m x5m = aVar.f;
                if (x5m != null) {
                    x5m.b = null;
                }
                synchronized (aVar) {
                    if (aVar.f7893a == 1) {
                        aVar.f7893a = 0;
                        r0m.f fVar = aVar.b;
                        if (fVar != null) {
                            fVar.d();
                        }
                    }
                }
            }
            concurrentHashMap.clear();
        }
    }

    public final void b() {
        while (this.f > 0 && !this.b.isEmpty()) {
            a removeFirst = this.b.removeFirst();
            if (removeFirst != null) {
                this.f--;
                ConcurrentHashMap<String, b> concurrentHashMap = h;
                x5m x5m = removeFirst.f;
                ms.a(x5m.c);
                concurrentHashMap.put(((String) x5m.d), removeFirst.e);
                synchronized (removeFirst) {
                    if (removeFirst.f7893a == 0) {
                        removeFirst.f7893a = 1;
                        if (removeFirst.b == null) {
                            r0m r0m = removeFirst.g;
                            r0m.f fVar = null;
                            if (r0m == null) {
                                kg8.o("BaseThumbnailTask", "submitTask mThreadPool is null", null);
                            } else {
                                fVar = r0m.b(null, removeFirst, removeFirst);
                            }
                            removeFirst.b = fVar;
                        }
                    }
                }
            }
        }
    }
}
