package com.oplus.gallery.basebiz.transition;

import android.graphics.Rect;
import android.graphics.RectF;
import com.baidu.mapauto.auth.net.a;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PageTransitionMaker.kt */
/* access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J(\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0016J\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0016J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0001H\u0016J)\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0002J\u0018\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0001H\u0016J\b\u0010\u0019\u001a\u00020\u0004H\u0016J\u0010\u0010\u001a\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0001H\u0016J\u0018\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0006H\u0016J(\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¨\u0006\u001d"}, d2 = {"Lcom/oplus/gallery/basebiz/transition/EmptySourceBounds;", "Landroid/graphics/RectF;", "()V", "inset", "", "dx", "", "dy", "intersect", "", "r", "left", GalleryOpenProvider.ALBUM_TAG_TOP, "right", GalleryOpenProvider.ALBUM_TAG_BOTTOM, "offset", "offsetTo", "newLeft", "newTop", "set", MapBundleKey.MapObjKey.OBJ_SRC, "Landroid/graphics/Rect;", "setIntersect", a.b, "b", "sort", "union", "x", "y", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class EmptySourceBounds extends RectF {
    public static final EmptySourceBounds INSTANCE = new EmptySourceBounds();

    private EmptySourceBounds() {
    }

    @Override // android.graphics.RectF
    public boolean intersect(float f, float f2, float f3, float f4) {
        return false;
    }

    @Override // android.graphics.RectF
    public void set(float f, float f2, float f3, float f4) {
    }

    @Override // android.graphics.RectF
    public boolean setIntersect(RectF rectF, RectF rectF2) {
        Intrinsics.checkNotNullParameter(rectF, a.b);
        Intrinsics.checkNotNullParameter(rectF2, "b");
        return false;
    }

    @Override // android.graphics.RectF
    public void union(float f, float f2) {
    }

    @Override // android.graphics.RectF
    public boolean intersect(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "r");
        return false;
    }

    @Override // android.graphics.RectF
    public void set(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, MapBundleKey.MapObjKey.OBJ_SRC);
    }

    @Override // android.graphics.RectF
    public void union(float f, float f2, float f3, float f4) {
    }

    @Override // android.graphics.RectF
    public void set(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, MapBundleKey.MapObjKey.OBJ_SRC);
    }

    @Override // android.graphics.RectF
    public void union(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "r");
    }

    @Override // android.graphics.RectF
    public void sort() {
    }

    @Override // android.graphics.RectF
    public void inset(float f, float f2) {
    }

    @Override // android.graphics.RectF
    public void offset(float f, float f2) {
    }

    @Override // android.graphics.RectF
    public void offsetTo(float f, float f2) {
    }
}
