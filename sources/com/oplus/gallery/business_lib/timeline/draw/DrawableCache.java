package com.oplus.gallery.business_lib.timeline.draw;

import android.graphics.drawable.Drawable;
import androidx.core.util.Pools;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DrawableCache.kt */
/* loaded from: classes8.dex */
public final class DrawableCache {

    /* renamed from: a  reason: collision with root package name */
    public final int f13644a;
    public final int b;
    public final Function0<Drawable> c;
    public Pools.SynchronizedPool<Drawable> d;
    public final DrawableCache$mapCache$1 e;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function0<? extends android.graphics.drawable.Drawable> */
    /* JADX WARN: Multi-variable type inference failed */
    public DrawableCache(int i, int i2, Function0<? extends Drawable> function0) {
        Intrinsics.checkNotNullParameter(function0, "generator");
        this.f13644a = i;
        this.b = i2;
        this.c = function0;
        this.d = new Pools.SynchronizedPool<>(i2);
        this.e = new DrawableCache$mapCache$1(this, i);
    }

    public final Drawable a(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        DrawableCache$mapCache$1 drawableCache$mapCache$1 = this.e;
        Drawable drawable = (Drawable) drawableCache$mapCache$1.get((Object) str);
        if (drawable != null) {
            return drawable;
        }
        Drawable acquire = this.d.acquire();
        if (acquire == null) {
            acquire = this.c.invoke();
        }
        if (acquire == null) {
            return null;
        }
        drawableCache$mapCache$1.put(str, acquire);
        return acquire;
    }
}
