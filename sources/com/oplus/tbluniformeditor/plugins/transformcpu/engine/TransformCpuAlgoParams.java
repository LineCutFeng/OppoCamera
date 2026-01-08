package com.oplus.tbluniformeditor.plugins.transformcpu.engine;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import com.oplus.aiunit.vision.ij8;
import com.oplus.aiunit.vision.ra3;
import com.oplus.aiunit.vision.zd8;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransformCpuAlgoParams.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\u000bHÆ\u0003JG\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/transformcpu/engine/TransformCpuAlgoParams;", "", "inputImages", "", "Landroid/graphics/Bitmap;", "outputImages", "clipRect", "Landroid/graphics/RectF;", "transform", "", "imageRect", "Landroid/graphics/Rect;", "(Ljava/util/List;Ljava/util/List;Landroid/graphics/RectF;[FLandroid/graphics/Rect;)V", "getClipRect", "()Landroid/graphics/RectF;", "getImageRect", "()Landroid/graphics/Rect;", "getInputImages", "()Ljava/util/List;", "getOutputImages", "getTransform", "()[F", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtransformcpuplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class TransformCpuAlgoParams {
    private final RectF clipRect;
    private final Rect imageRect;
    private final List<Bitmap> inputImages;
    private final List<Bitmap> outputImages;
    private final float[] transform;

    public TransformCpuAlgoParams(List<Bitmap> list, List<Bitmap> list2, RectF rectF, float[] fArr, Rect rect) {
        Intrinsics.checkNotNullParameter(list, "inputImages");
        Intrinsics.checkNotNullParameter(list2, "outputImages");
        Intrinsics.checkNotNullParameter(rectF, "clipRect");
        Intrinsics.checkNotNullParameter(fArr, "transform");
        Intrinsics.checkNotNullParameter(rect, "imageRect");
        this.inputImages = list;
        this.outputImages = list2;
        this.clipRect = rectF;
        this.transform = fArr;
        this.imageRect = rect;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.tbluniformeditor.plugins.transformcpu.engine.TransformCpuAlgoParams */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TransformCpuAlgoParams copy$default(TransformCpuAlgoParams transformCpuAlgoParams, List list, List list2, RectF rectF, float[] fArr, Rect rect, int i, Object obj) {
        if ((i & 1) != 0) {
            list = transformCpuAlgoParams.inputImages;
        }
        if ((i & 2) != 0) {
            list2 = transformCpuAlgoParams.outputImages;
        }
        if ((i & 4) != 0) {
            rectF = transformCpuAlgoParams.clipRect;
        }
        if ((i & 8) != 0) {
            fArr = transformCpuAlgoParams.transform;
        }
        if ((i & 16) != 0) {
            rect = transformCpuAlgoParams.imageRect;
        }
        return transformCpuAlgoParams.copy(list, list2, rectF, fArr, rect);
    }

    public final List<Bitmap> component1() {
        return this.inputImages;
    }

    public final List<Bitmap> component2() {
        return this.outputImages;
    }

    public final RectF component3() {
        return this.clipRect;
    }

    public final float[] component4() {
        return this.transform;
    }

    public final Rect component5() {
        return this.imageRect;
    }

    public final TransformCpuAlgoParams copy(List<Bitmap> list, List<Bitmap> list2, RectF rectF, float[] fArr, Rect rect) {
        Intrinsics.checkNotNullParameter(list, "inputImages");
        Intrinsics.checkNotNullParameter(list2, "outputImages");
        Intrinsics.checkNotNullParameter(rectF, "clipRect");
        Intrinsics.checkNotNullParameter(fArr, "transform");
        Intrinsics.checkNotNullParameter(rect, "imageRect");
        return new TransformCpuAlgoParams(list, list2, rectF, fArr, rect);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransformCpuAlgoParams)) {
            return false;
        }
        TransformCpuAlgoParams transformCpuAlgoParams = (TransformCpuAlgoParams) obj;
        if (Intrinsics.areEqual(this.inputImages, transformCpuAlgoParams.inputImages) && Intrinsics.areEqual(this.outputImages, transformCpuAlgoParams.outputImages) && Intrinsics.areEqual(this.clipRect, transformCpuAlgoParams.clipRect) && Intrinsics.areEqual(this.transform, transformCpuAlgoParams.transform) && Intrinsics.areEqual(this.imageRect, transformCpuAlgoParams.imageRect)) {
            return true;
        }
        return false;
    }

    public final RectF getClipRect() {
        return this.clipRect;
    }

    public final Rect getImageRect() {
        return this.imageRect;
    }

    public final List<Bitmap> getInputImages() {
        return this.inputImages;
    }

    public final List<Bitmap> getOutputImages() {
        return this.outputImages;
    }

    public final float[] getTransform() {
        return this.transform;
    }

    public int hashCode() {
        int a2 = ra3.a(this.outputImages, this.inputImages.hashCode() * 31, 31);
        return this.imageRect.hashCode() + ij8.a(this.transform, (this.clipRect.hashCode() + a2) * 31, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TransformCpuAlgoParams(inputImages=");
        sb.append(this.inputImages);
        sb.append(", outputImages=");
        sb.append(this.outputImages);
        sb.append(", clipRect=");
        sb.append(this.clipRect);
        sb.append(", transform=");
        zd8.a(this.transform, sb, ", imageRect=");
        sb.append(this.imageRect);
        sb.append(')');
        return sb.toString();
    }
}
