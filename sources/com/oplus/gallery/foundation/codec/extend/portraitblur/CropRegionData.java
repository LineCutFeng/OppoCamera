package com.oplus.gallery.foundation.codec.extend.portraitblur;

import android.graphics.RectF;
import com.oplus.aiunit.vision.ou8;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CropRegionStruct.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/oplus/gallery/foundation/codec/extend/portraitblur/CropRegionData;", "", "version", "", "clipRectF", "Landroid/graphics/RectF;", "(FLandroid/graphics/RectF;)V", "getClipRectF", "()Landroid/graphics/RectF;", "setClipRectF", "(Landroid/graphics/RectF;)V", "getVersion", "()F", "setVersion", "(F)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class CropRegionData {
    private RectF clipRectF;
    private float version;

    public CropRegionData() {
        this(0.0f, null, 3, null);
    }

    public static /* synthetic */ CropRegionData copy$default(CropRegionData cropRegionData, float f, RectF rectF, int i, Object obj) {
        if ((i & 1) != 0) {
            f = cropRegionData.version;
        }
        if ((i & 2) != 0) {
            rectF = cropRegionData.clipRectF;
        }
        return cropRegionData.copy(f, rectF);
    }

    public final float component1() {
        return this.version;
    }

    public final RectF component2() {
        return this.clipRectF;
    }

    public final CropRegionData copy(float f, RectF rectF) {
        return new CropRegionData(f, rectF);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CropRegionData)) {
            return false;
        }
        CropRegionData cropRegionData = (CropRegionData) obj;
        if (Float.compare(this.version, cropRegionData.version) == 0 && Intrinsics.areEqual(this.clipRectF, cropRegionData.clipRectF)) {
            return true;
        }
        return false;
    }

    public final RectF getClipRectF() {
        return this.clipRectF;
    }

    public final float getVersion() {
        return this.version;
    }

    public int hashCode() {
        int i;
        int hashCode = Float.hashCode(this.version) * 31;
        RectF rectF = this.clipRectF;
        if (rectF == null) {
            i = 0;
        } else {
            i = rectF.hashCode();
        }
        return hashCode + i;
    }

    public final void setClipRectF(RectF rectF) {
        this.clipRectF = rectF;
    }

    public final void setVersion(float f) {
        this.version = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CropRegionData(version=");
        sb.append(this.version);
        sb.append(", clipRectF=");
        return ou8.a(sb, this.clipRectF, ')');
    }

    public CropRegionData(float f, RectF rectF) {
        this.version = f;
        this.clipRectF = rectF;
    }

    public /* synthetic */ CropRegionData(float f, RectF rectF, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? null : rectF);
    }
}
