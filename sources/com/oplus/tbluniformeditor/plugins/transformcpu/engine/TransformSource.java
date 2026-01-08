package com.oplus.tbluniformeditor.plugins.transformcpu.engine;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import com.oplus.aiunit.vision.ij8;
import com.oplus.aiunit.vision.zd8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransformEngine.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/transformcpu/engine/TransformSource;", "", "image", "Landroid/graphics/Bitmap;", "clipRect", "Landroid/graphics/RectF;", "transform", "", "imageRect", "Landroid/graphics/Rect;", "(Landroid/graphics/Bitmap;Landroid/graphics/RectF;[FLandroid/graphics/Rect;)V", "getClipRect", "()Landroid/graphics/RectF;", "getImage", "()Landroid/graphics/Bitmap;", "getImageRect", "()Landroid/graphics/Rect;", "getTransform", "()[F", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtransformcpuplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class TransformSource {
    private final RectF clipRect;
    private final Bitmap image;
    private final Rect imageRect;
    private final float[] transform;

    public TransformSource(Bitmap bitmap, RectF rectF, float[] fArr, Rect rect) {
        Intrinsics.checkNotNullParameter(bitmap, "image");
        Intrinsics.checkNotNullParameter(rectF, "clipRect");
        Intrinsics.checkNotNullParameter(fArr, "transform");
        Intrinsics.checkNotNullParameter(rect, "imageRect");
        this.image = bitmap;
        this.clipRect = rectF;
        this.transform = fArr;
        this.imageRect = rect;
    }

    public static /* synthetic */ TransformSource copy$default(TransformSource transformSource, Bitmap bitmap, RectF rectF, float[] fArr, Rect rect, int i, Object obj) {
        if ((i & 1) != 0) {
            bitmap = transformSource.image;
        }
        if ((i & 2) != 0) {
            rectF = transformSource.clipRect;
        }
        if ((i & 4) != 0) {
            fArr = transformSource.transform;
        }
        if ((i & 8) != 0) {
            rect = transformSource.imageRect;
        }
        return transformSource.copy(bitmap, rectF, fArr, rect);
    }

    public final Bitmap component1() {
        return this.image;
    }

    public final RectF component2() {
        return this.clipRect;
    }

    public final float[] component3() {
        return this.transform;
    }

    public final Rect component4() {
        return this.imageRect;
    }

    public final TransformSource copy(Bitmap bitmap, RectF rectF, float[] fArr, Rect rect) {
        Intrinsics.checkNotNullParameter(bitmap, "image");
        Intrinsics.checkNotNullParameter(rectF, "clipRect");
        Intrinsics.checkNotNullParameter(fArr, "transform");
        Intrinsics.checkNotNullParameter(rect, "imageRect");
        return new TransformSource(bitmap, rectF, fArr, rect);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransformSource)) {
            return false;
        }
        TransformSource transformSource = (TransformSource) obj;
        if (Intrinsics.areEqual(this.image, transformSource.image) && Intrinsics.areEqual(this.clipRect, transformSource.clipRect) && Intrinsics.areEqual(this.transform, transformSource.transform) && Intrinsics.areEqual(this.imageRect, transformSource.imageRect)) {
            return true;
        }
        return false;
    }

    public final RectF getClipRect() {
        return this.clipRect;
    }

    public final Bitmap getImage() {
        return this.image;
    }

    public final Rect getImageRect() {
        return this.imageRect;
    }

    public final float[] getTransform() {
        return this.transform;
    }

    public int hashCode() {
        int hashCode = this.clipRect.hashCode();
        return this.imageRect.hashCode() + ij8.a(this.transform, (hashCode + (this.image.hashCode() * 31)) * 31, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TransformSource(image=");
        sb.append(this.image);
        sb.append(", clipRect=");
        sb.append(this.clipRect);
        sb.append(", transform=");
        zd8.a(this.transform, sb, ", imageRect=");
        sb.append(this.imageRect);
        sb.append(')');
        return sb.toString();
    }
}
