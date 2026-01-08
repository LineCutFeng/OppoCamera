package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.cg9;
import com.oplus.aiunit.vision.n9n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Queue;

/* compiled from: SizeConfigStrategy.java */
/* loaded from: classes10.dex */
public final class wsk extends g2c {
    public static final Bitmap.Config[] e = {Bitmap.Config.ARGB_8888, null, Bitmap.Config.RGBA_F16};
    public static final Bitmap.Config[] f = {Bitmap.Config.RGB_565};
    public static final Bitmap.Config[] g = {Bitmap.Config.ALPHA_8};
    public final c b = new c();
    public final cg9<b, Bitmap> c = new cg9<>();
    public final HashMap d = new HashMap();

    /* compiled from: SizeConfigStrategy.java */
    /* loaded from: classes10.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11841a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f11841a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11841a[Bitmap.Config.RGBA_F16.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11841a[Bitmap.Config.RGB_565.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11841a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: SizeConfigStrategy.java */
    @VisibleForTesting
    /* loaded from: classes10.dex */
    public static final class b implements mhh {

        /* renamed from: a  reason: collision with root package name */
        public final c f11842a;
        public int b;
        public Bitmap.Config c;

        public b(c cVar) {
            this.f11842a = cVar;
        }

        @Override // com.oplus.aiunit.vision.mhh
        public final void a() {
            Queue queue = (Queue) this.f11842a.b;
            if (queue.size() < 20) {
                queue.offer(this);
            }
        }

        public final boolean equals(Object obj) {
            boolean z;
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.b != bVar.b) {
                return false;
            }
            Bitmap.Config config = this.c;
            Bitmap.Config config2 = bVar.c;
            if (config != null) {
                z = config.equals(config2);
            } else if (config2 == null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2 = this.b * 31;
            Bitmap.Config config = this.c;
            if (config != null) {
                i = config.hashCode();
            } else {
                i = 0;
            }
            return i2 + i;
        }

        @NonNull
        public final String toString() {
            return wsk.f(this.b, this.c);
        }
    }

    /* compiled from: SizeConfigStrategy.java */
    @VisibleForTesting
    /* loaded from: classes10.dex */
    public static class c extends bn1 {
        public final b c(int i, Bitmap.Config config) {
            Object obj = (mhh) ((Queue) this.b).poll();
            if (obj == null) {
                obj = new b(this);
            }
            b bVar = (b) obj;
            bVar.b = i;
            bVar.c = config;
            return bVar;
        }
    }

    public wsk(float f2) {
        super(f2);
    }

    public static String f(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + ")";
    }

    @Override // com.oplus.aiunit.vision.g2c
    @Nullable
    public final Bitmap a(int i, int i2, Bitmap.Config config) {
        Bitmap.Config config2;
        int i3;
        Bitmap.Config[] configArr;
        cg9.a aVar;
        int i4;
        Object obj;
        int i5 = i * i2;
        if (config == null) {
            config2 = Bitmap.Config.ARGB_8888;
        } else {
            config2 = config;
        }
        int i6 = n9n.a.f7502a[config2.ordinal()];
        if (i6 == 1) {
            i3 = 1;
        } else if (i6 == 2) {
            i3 = 2;
        } else if (i6 != 3) {
            i3 = 4;
        } else {
            i3 = 8;
        }
        int i7 = i5 * i3;
        c cVar = this.b;
        b c2 = cVar.c(i7, config);
        int i8 = a.f11841a[config.ordinal()];
        if (i8 == 1 || i8 == 2) {
            configArr = e;
        } else if (i8 != 3) {
            configArr = i8 != 4 ? new Bitmap.Config[]{config} : g;
        } else {
            configArr = f;
        }
        int length = configArr.length;
        int i9 = 0;
        while (true) {
            if (i9 >= length) {
                break;
            }
            Bitmap.Config config3 = configArr[i9];
            Integer ceilingKey = g(config3).ceilingKey(Integer.valueOf(i7));
            if (ceilingKey == null || ((float) ceilingKey.intValue()) > ((float) i7) * this.f4395a) {
                i9++;
            } else if (ceilingKey.intValue() != i7 || config3 == null || !config3.equals(config)) {
                Queue queue = (Queue) cVar.b;
                if (queue.size() < 20) {
                    queue.offer(c2);
                }
                c2 = cVar.c(ceilingKey.intValue(), config3);
            }
        }
        cg9<b, Bitmap> cg9 = this.c;
        HashMap hashMap = cg9.b;
        cg9.a aVar2 = (cg9.a) hashMap.get(c2);
        if (aVar2 == null) {
            cg9.a aVar3 = new cg9.a(c2);
            hashMap.put(c2, aVar3);
            aVar = aVar3;
        } else {
            c2.a();
            aVar = aVar2;
        }
        cg9.a<K, V> aVar4 = aVar.d;
        aVar4.c = aVar.c;
        aVar.c.d = aVar4;
        cg9.a aVar5 = cg9.f2784a;
        aVar.d = aVar5;
        cg9.a<K, V> aVar6 = aVar5.c;
        aVar.c = aVar6;
        aVar6.d = aVar;
        aVar.d.c = aVar;
        ArrayList arrayList = aVar.b;
        if (arrayList != null) {
            i4 = arrayList.size();
        } else {
            i4 = 0;
        }
        if (i4 > 0) {
            obj = aVar.b.remove(i4 - 1);
        } else {
            obj = null;
        }
        if (obj != null) {
            cg9.c.remove(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap == null || bitmap.isRecycled()) {
            kg8.G(3, "SizeConfigStrategy", "[get] result is null or recycled.");
            return null;
        }
        try {
            e(Integer.valueOf(c2.b), bitmap);
            bitmap.reconfigure(i, i2, config);
            return bitmap;
        } catch (Exception e2) {
            kg8.l("SizeConfigStrategy", 3, "[get] bitmap reconfigure error: " + e2.getMessage(), null);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.g2c
    public final String b(Bitmap bitmap) {
        return f(n9n.a(bitmap), bitmap.getConfig());
    }

    @Override // com.oplus.aiunit.vision.g2c
    public final boolean c(Bitmap bitmap) {
        int i;
        cg9<b, Bitmap> cg9 = this.c;
        if (cg9.c.contains(bitmap)) {
            return false;
        }
        b c2 = this.b.c(n9n.a(bitmap), bitmap.getConfig());
        HashMap hashMap = cg9.b;
        cg9.a aVar = (cg9.a) hashMap.get(c2);
        if (aVar == null) {
            aVar = new cg9.a(c2);
            cg9.a<K, V> aVar2 = aVar.d;
            aVar2.c = aVar.c;
            aVar.c.d = aVar2;
            cg9.a aVar3 = cg9.f2784a;
            aVar.d = aVar3.d;
            aVar.c = aVar3;
            aVar3.d = aVar;
            aVar.d.c = aVar;
            hashMap.put(c2, aVar);
        } else {
            c2.a();
        }
        if (aVar.b == null) {
            aVar.b = new ArrayList();
        }
        aVar.b.add(bitmap);
        cg9.c.add(bitmap);
        NavigableMap<Integer, Integer> g2 = g(bitmap.getConfig());
        Integer num = g2.get(Integer.valueOf(c2.b));
        Integer valueOf = Integer.valueOf(c2.b);
        if (num == null) {
            i = 1;
        } else {
            i = num.intValue() + 1;
        }
        g2.put(valueOf, Integer.valueOf(i));
        return true;
    }

    @Override // com.oplus.aiunit.vision.g2c
    @Nullable
    public final Bitmap d() {
        Object obj;
        int i;
        cg9<b, Bitmap> cg9 = this.c;
        cg9.a<b, Bitmap> aVar = cg9.f2784a;
        cg9.a aVar2 = aVar.d;
        while (true) {
            obj = null;
            if (aVar2.equals(aVar)) {
                break;
            }
            ArrayList arrayList = aVar2.b;
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            if (i > 0) {
                obj = aVar2.b.remove(i - 1);
            }
            if (obj != null) {
                cg9.c.remove(obj);
                break;
            }
            cg9.a<K, V> aVar3 = aVar2.d;
            aVar3.c = aVar2.c;
            aVar2.c.d = aVar3;
            HashMap hashMap = cg9.b;
            Object obj2 = aVar2.f2785a;
            hashMap.remove(obj2);
            ((mhh) obj2).a();
            aVar2 = aVar2.d;
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            e(Integer.valueOf(n9n.a(bitmap)), bitmap);
        }
        return bitmap;
    }

    public final void e(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> g2 = g(bitmap.getConfig());
        Integer num2 = g2.get(num);
        if (num2 == null) {
            kg8.o("SizeConfigStrategy", "decrementBitmapOfSize empty size, size: " + num + ", removed: " + b(bitmap) + ", this: " + this, null);
        } else if (num2.intValue() == 1) {
            g2.remove(num);
        } else {
            g2.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    public final NavigableMap<Integer, Integer> g(Bitmap.Config config) {
        return (NavigableMap) this.d.computeIfAbsent(config, new fdc(3));
    }

    @NonNull
    public final String toString() {
        StringBuilder a2 = wdo.a("SizeConfigStrategy{groupedMap=");
        a2.append(this.c);
        a2.append(", sortedSizes=(");
        HashMap hashMap = this.d;
        for (Map.Entry entry : hashMap.entrySet()) {
            a2.append(entry.getKey());
            a2.append('[');
            a2.append(entry.getValue());
            a2.append("], ");
        }
        if (!hashMap.isEmpty()) {
            a2.replace(a2.length() - 2, a2.length(), "");
        }
        a2.append(")}");
        return a2.toString();
    }
}
