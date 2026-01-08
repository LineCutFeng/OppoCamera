package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.l9n;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* compiled from: SizeConfigStrategy.java */
@RequiresApi(19)
/* loaded from: classes5.dex */
public final class vsk implements h2c {
    public static final Bitmap.Config[] d;
    public static final Bitmap.Config[] e;
    public static final Bitmap.Config[] f = {Bitmap.Config.RGB_565};
    public static final Bitmap.Config[] g = {Bitmap.Config.ARGB_4444};
    public static final Bitmap.Config[] h = {Bitmap.Config.ALPHA_8};

    /* renamed from: a  reason: collision with root package name */
    public final c f11402a = new c();
    public final bg9<b, Bitmap> b = new bg9<>();
    public final HashMap c = new HashMap();

    /* compiled from: SizeConfigStrategy.java */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11403a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f11403a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11403a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11403a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11403a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: SizeConfigStrategy.java */
    @VisibleForTesting
    /* loaded from: classes5.dex */
    public static final class b implements nhh {

        /* renamed from: a  reason: collision with root package name */
        public final c f11404a;
        public int b;
        public Bitmap.Config c;

        public b(c cVar) {
            this.f11404a = cVar;
        }

        @Override // com.oplus.aiunit.vision.nhh
        public final void a() {
            this.f11404a.k(this);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.b != bVar.b || !l9n.b(this.c, bVar.c)) {
                return false;
            }
            return true;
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

        public final String toString() {
            return vsk.c(this.b, this.c);
        }
    }

    /* compiled from: SizeConfigStrategy.java */
    @VisibleForTesting
    /* loaded from: classes5.dex */
    public static class c extends nq1 {
        public c() {
            super(0);
        }

        @Override // com.oplus.aiunit.vision.nq1
        public final nhh b() {
            return new b(this);
        }
    }

    static {
        Bitmap.Config[] configArr = (Bitmap.Config[]) Arrays.copyOf(new Bitmap.Config[]{Bitmap.Config.ARGB_8888, null}, 3);
        configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        d = configArr;
        e = configArr;
    }

    public static String c(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + ")";
    }

    public final void a(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> d2 = d(bitmap.getConfig());
        Integer num2 = d2.get(num);
        if (num2 == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + e(bitmap) + ", this: " + this);
        } else if (num2.intValue() == 1) {
            d2.remove(num);
        } else {
            d2.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    @Nullable
    public final Bitmap b(int i, int i2, Bitmap.Config config) {
        Bitmap.Config config2;
        int i3;
        Bitmap.Config[] configArr;
        char[] cArr = l9n.f6675a;
        int i4 = i * i2;
        if (config == null) {
            config2 = Bitmap.Config.ARGB_8888;
        } else {
            config2 = config;
        }
        int i5 = l9n.a.f6676a[config2.ordinal()];
        if (i5 == 1) {
            i3 = 1;
        } else if (i5 == 2 || i5 == 3) {
            i3 = 2;
        } else if (i5 != 4) {
            i3 = 4;
        } else {
            i3 = 8;
        }
        int i6 = i3 * i4;
        c cVar = this.f11402a;
        b bVar = (b) cVar.d();
        bVar.b = i6;
        bVar.c = config;
        int i7 = 0;
        if (Bitmap.Config.RGBA_F16.equals(config)) {
            configArr = e;
        } else {
            int i8 = a.f11403a[config.ordinal()];
            if (i8 == 1) {
                configArr = d;
            } else if (i8 == 2) {
                configArr = f;
            } else if (i8 != 3) {
                configArr = i8 != 4 ? new Bitmap.Config[]{config} : h;
            } else {
                configArr = g;
            }
        }
        int length = configArr.length;
        while (true) {
            if (i7 >= length) {
                break;
            }
            Bitmap.Config config3 = configArr[i7];
            Integer ceilingKey = d(config3).ceilingKey(Integer.valueOf(i6));
            if (ceilingKey == null || ceilingKey.intValue() > i6 * 8) {
                i7++;
            } else if (ceilingKey.intValue() != i6 || (config3 != null ? !config3.equals(config) : config != null)) {
                cVar.k(bVar);
                int intValue = ceilingKey.intValue();
                bVar = (b) cVar.d();
                bVar.b = intValue;
                bVar.c = config3;
            }
        }
        Bitmap a2 = this.b.a(bVar);
        if (a2 != null) {
            a(Integer.valueOf(bVar.b), a2);
            a2.reconfigure(i, i2, config);
        }
        return a2;
    }

    public final NavigableMap<Integer, Integer> d(Bitmap.Config config) {
        HashMap hashMap = this.c;
        NavigableMap<Integer, Integer> navigableMap = (NavigableMap) hashMap.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        hashMap.put(config, treeMap);
        return treeMap;
    }

    public final String e(Bitmap bitmap) {
        return c(l9n.c(bitmap), bitmap.getConfig());
    }

    public final void f(Bitmap bitmap) {
        int c2 = l9n.c(bitmap);
        Bitmap.Config config = bitmap.getConfig();
        b bVar = (b) this.f11402a.d();
        bVar.b = c2;
        bVar.c = config;
        this.b.b(bVar, bitmap);
        NavigableMap<Integer, Integer> d2 = d(bitmap.getConfig());
        Integer num = d2.get(Integer.valueOf(bVar.b));
        Integer valueOf = Integer.valueOf(bVar.b);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        d2.put(valueOf, Integer.valueOf(i));
    }

    public final String toString() {
        StringBuilder a2 = wdo.a("SizeConfigStrategy{groupedMap=");
        a2.append(this.b);
        a2.append(", sortedSizes=(");
        HashMap hashMap = this.c;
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
