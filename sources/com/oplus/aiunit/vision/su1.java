package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.SimpleArrayMap;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import com.oplus.aiunit.vision.su1;
import com.oplus.gallery.videoeditorpage.video.business.music.source.adapter.viewholder.MusicItemViewHolder;
import java.util.Map;

/* compiled from: BaseRequestOptions.java */
/* loaded from: classes5.dex */
public abstract class su1<T extends su1<T>> implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public int f10078a;
    @Nullable
    public Drawable e;
    public int f;
    @Nullable
    public Drawable g;
    public int h;
    public boolean m;
    @Nullable
    public Drawable o;
    public int p;
    public boolean t;
    @Nullable
    public Resources.Theme u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean z;
    public float b = 1.0f;
    @NonNull
    public cl5 c = cl5.c;
    @NonNull
    public Priority d = Priority.NORMAL;
    public boolean i = true;
    public int j = -1;
    public int k = -1;
    @NonNull
    public heb l = a77.b;
    public boolean n = true;
    @NonNull
    public uie q = new uie();
    @NonNull
    public CachedHashCodeArrayMap r = new CachedHashCodeArrayMap();
    @NonNull
    public Class<?> s = Object.class;
    public boolean y = true;

    public static boolean i(int i, int i2) {
        if ((i & i2) != 0) {
            return true;
        }
        return false;
    }

    @NonNull
    @CheckResult
    public T a(@NonNull su1<?> su1) {
        if (this.v) {
            return (T) clone().a(su1);
        }
        if (i(su1.f10078a, 2)) {
            this.b = su1.b;
        }
        if (i(su1.f10078a, 262144)) {
            this.w = su1.w;
        }
        if (i(su1.f10078a, 1048576)) {
            this.z = su1.z;
        }
        if (i(su1.f10078a, 4)) {
            this.c = su1.c;
        }
        if (i(su1.f10078a, 8)) {
            this.d = su1.d;
        }
        if (i(su1.f10078a, 16)) {
            this.e = su1.e;
            this.f = 0;
            this.f10078a &= -33;
        }
        if (i(su1.f10078a, 32)) {
            this.f = su1.f;
            this.e = null;
            this.f10078a &= -17;
        }
        if (i(su1.f10078a, 64)) {
            this.g = su1.g;
            this.h = 0;
            this.f10078a &= -129;
        }
        if (i(su1.f10078a, 128)) {
            this.h = su1.h;
            this.g = null;
            this.f10078a &= -65;
        }
        if (i(su1.f10078a, 256)) {
            this.i = su1.i;
        }
        if (i(su1.f10078a, 512)) {
            this.k = su1.k;
            this.j = su1.j;
        }
        if (i(su1.f10078a, 1024)) {
            this.l = su1.l;
        }
        if (i(su1.f10078a, 4096)) {
            this.s = su1.s;
        }
        if (i(su1.f10078a, 8192)) {
            this.o = su1.o;
            this.p = 0;
            this.f10078a &= -16385;
        }
        if (i(su1.f10078a, 16384)) {
            this.p = su1.p;
            this.o = null;
            this.f10078a &= -8193;
        }
        if (i(su1.f10078a, 32768)) {
            this.u = su1.u;
        }
        if (i(su1.f10078a, 65536)) {
            this.n = su1.n;
        }
        if (i(su1.f10078a, 131072)) {
            this.m = su1.m;
        }
        if (i(su1.f10078a, 2048)) {
            this.r.putAll((Map) su1.r);
            this.y = su1.y;
        }
        if (i(su1.f10078a, 524288)) {
            this.x = su1.x;
        }
        if (!this.n) {
            this.r.clear();
            this.m = false;
            this.f10078a = this.f10078a & -2049 & -131073;
            this.y = true;
        }
        this.f10078a |= su1.f10078a;
        this.q.b.putAll((SimpleArrayMap) su1.q.b);
        q();
        return this;
    }

    @CheckResult
    /* renamed from: b */
    public T clone() {
        try {
            T t = (T) ((su1) super.clone());
            uie uie = new uie();
            t.q = uie;
            uie.b.putAll((SimpleArrayMap) this.q.b);
            CachedHashCodeArrayMap cachedHashCodeArrayMap = new CachedHashCodeArrayMap();
            t.r = cachedHashCodeArrayMap;
            cachedHashCodeArrayMap.putAll((Map) this.r);
            t.t = false;
            t.v = false;
            return t;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @NonNull
    @CheckResult
    public final T d(@NonNull Class<?> cls) {
        if (this.v) {
            return (T) clone().d(cls);
        }
        this.s = cls;
        this.f10078a |= 4096;
        q();
        return this;
    }

    @NonNull
    @CheckResult
    public final T e(@NonNull cl5 cl5) {
        if (this.v) {
            return (T) clone().e(cl5);
        }
        im5.b(cl5);
        this.c = cl5;
        this.f10078a |= 4;
        q();
        return this;
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (obj instanceof su1) {
            return h((su1) obj);
        }
        return false;
    }

    @NonNull
    @CheckResult
    public final T f(@DrawableRes int i) {
        if (this.v) {
            return (T) clone().f(i);
        }
        this.f = i;
        this.e = null;
        this.f10078a = (this.f10078a | 32) & -17;
        q();
        return this;
    }

    @NonNull
    @CheckResult
    public final su1 g() {
        int i = MusicItemViewHolder.m;
        if (this.v) {
            return clone().g();
        }
        this.p = i;
        this.o = null;
        this.f10078a = (this.f10078a | 16384) & -8193;
        q();
        return this;
    }

    public final boolean h(su1<?> su1) {
        if (Float.compare(su1.b, this.b) == 0 && this.f == su1.f && l9n.b(this.e, su1.e) && this.h == su1.h && l9n.b(this.g, su1.g) && this.p == su1.p && l9n.b(this.o, su1.o) && this.i == su1.i && this.j == su1.j && this.k == su1.k && this.m == su1.m && this.n == su1.n && this.w == su1.w && this.x == su1.x && this.c.equals(su1.c) && this.d == su1.d && this.q.equals(su1.q) && this.r.equals(su1.r) && this.s.equals(su1.s) && l9n.b(this.l, su1.l) && l9n.b(this.u, su1.u)) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Object
    public int hashCode() {
        float f = this.b;
        char[] cArr = l9n.f6675a;
        return l9n.f(l9n.f(l9n.f(l9n.f(l9n.f(l9n.f(l9n.f(l9n.g(l9n.g(l9n.g(l9n.g((((l9n.g(l9n.f((l9n.f((l9n.f(((Float.floatToIntBits(f) + 527) * 31) + this.f, this.e) * 31) + this.h, this.g) * 31) + this.p, this.o), this.i) * 31) + this.j) * 31) + this.k, this.m), this.n), this.w), this.x), this.c), this.d), this.q), this.r), this.s), this.l), this.u);
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: com.oplus.aiunit.vision.sie<com.bumptech.glide.load.resource.bitmap.DownsampleStrategy>, com.oplus.aiunit.vision.sie<Y> */
    @NonNull
    public final su1 j(@NonNull DownsampleStrategy downsampleStrategy, @NonNull t52 t52) {
        if (this.v) {
            return clone().j(downsampleStrategy, t52);
        }
        sie sie = DownsampleStrategy.f;
        im5.b(downsampleStrategy);
        r(sie, downsampleStrategy);
        return w(t52, false);
    }

    @NonNull
    @CheckResult
    public final T l(int i, int i2) {
        if (this.v) {
            return (T) clone().l(i, i2);
        }
        this.k = i;
        this.j = i2;
        this.f10078a |= 512;
        q();
        return this;
    }

    @NonNull
    @CheckResult
    public final T n(@DrawableRes int i) {
        if (this.v) {
            return (T) clone().n(i);
        }
        this.h = i;
        this.g = null;
        this.f10078a = (this.f10078a | 128) & -65;
        q();
        return this;
    }

    @NonNull
    @CheckResult
    public final T o(@NonNull Priority priority) {
        if (this.v) {
            return (T) clone().o(priority);
        }
        im5.b(priority);
        this.d = priority;
        this.f10078a |= 8;
        q();
        return this;
    }

    @NonNull
    public final su1 p(@NonNull DownsampleStrategy downsampleStrategy, @NonNull t52 t52, boolean z) {
        su1 su1;
        if (z) {
            su1 = v(downsampleStrategy, t52);
        } else {
            su1 = j(downsampleStrategy, t52);
        }
        su1.y = true;
        return su1;
    }

    @NonNull
    public final void q() {
        if (this.t) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
    }

    @NonNull
    @CheckResult
    public final <Y> T r(@NonNull sie<Y> sie, @NonNull Y y) {
        if (this.v) {
            return (T) clone().r(sie, y);
        }
        im5.b(sie);
        im5.b(y);
        this.q.b.put(sie, y);
        q();
        return this;
    }

    @NonNull
    @CheckResult
    public final su1 t(@NonNull isd isd) {
        if (this.v) {
            return clone().t(isd);
        }
        this.l = isd;
        this.f10078a |= 1024;
        q();
        return this;
    }

    @NonNull
    @CheckResult
    public final su1 u() {
        if (this.v) {
            return clone().u();
        }
        this.i = false;
        this.f10078a |= 256;
        q();
        return this;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: com.oplus.aiunit.vision.sie<com.bumptech.glide.load.resource.bitmap.DownsampleStrategy>, com.oplus.aiunit.vision.sie<Y> */
    @NonNull
    @CheckResult
    public final su1 v(@NonNull DownsampleStrategy downsampleStrategy, @NonNull t52 t52) {
        if (this.v) {
            return clone().v(downsampleStrategy, t52);
        }
        sie sie = DownsampleStrategy.f;
        im5.b(downsampleStrategy);
        r(sie, downsampleStrategy);
        return w(t52, true);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.aiunit.vision.mum<android.graphics.Bitmap> */
    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public final T w(@NonNull mum<Bitmap> mum, boolean z) {
        if (this.v) {
            return (T) clone().w(mum, z);
        }
        jw5 jw5 = new jw5(mum, z);
        x(Bitmap.class, mum, z);
        x(Drawable.class, jw5, z);
        x(BitmapDrawable.class, jw5, z);
        x(GifDrawable.class, new k19(mum), z);
        q();
        return this;
    }

    @NonNull
    public final <Y> T x(@NonNull Class<Y> cls, @NonNull mum<Y> mum, boolean z) {
        if (this.v) {
            return (T) clone().x(cls, mum, z);
        }
        im5.b(mum);
        this.r.put(cls, mum);
        this.n = true;
        int i = this.f10078a | 2048 | 65536;
        this.f10078a = i;
        this.y = false;
        if (z) {
            this.f10078a = i | 131072;
            this.m = true;
        }
        q();
        return this;
    }

    @NonNull
    @CheckResult
    public final su1 y() {
        if (this.v) {
            return clone().y();
        }
        this.z = true;
        this.f10078a |= 1048576;
        q();
        return this;
    }
}
