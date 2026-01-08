package com.oplus.tbluniformeditor.plugins.portraitblur.data;

import android.graphics.RectF;
import com.oplus.aiunit.vision.ou8;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CropRegion.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/CropRegion;", "", "version", "", "clipRectF", "Landroid/graphics/RectF;", "(FLandroid/graphics/RectF;)V", "getClipRectF", "()Landroid/graphics/RectF;", "getVersion", "()F", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CropRegion {
    private final RectF clipRectF;
    private final float version;

    public CropRegion() {
        this(0.0f, null, 3, null);
    }

    public static /* synthetic */ CropRegion copy$default(CropRegion cropRegion, float f, RectF rectF, int i, Object obj) {
        if ((i & 1) != 0) {
            f = cropRegion.version;
        }
        if ((i & 2) != 0) {
            rectF = cropRegion.clipRectF;
        }
        return cropRegion.copy(f, rectF);
    }

    public final float component1() {
        return this.version;
    }

    public final RectF component2() {
        return this.clipRectF;
    }

    public final CropRegion copy(float f, RectF rectF) {
        return new CropRegion(f, rectF);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CropRegion)) {
            return false;
        }
        CropRegion cropRegion = (CropRegion) obj;
        if (Float.compare(this.version, cropRegion.version) == 0 && Intrinsics.areEqual(this.clipRectF, cropRegion.clipRectF)) {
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

    public String toString() {
        StringBuilder sb = new StringBuilder("CropRegion(version=");
        sb.append(this.version);
        sb.append(", clipRectF=");
        return ou8.a(sb, this.clipRectF, ')');
    }

    public CropRegion(float f, RectF rectF) {
        this.version = f;
        this.clipRectF = rectF;
    }

    public /* synthetic */ CropRegion(float f, RectF rectF, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? null : rectF);
    }
}
