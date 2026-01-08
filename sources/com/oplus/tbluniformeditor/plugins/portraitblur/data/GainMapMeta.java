package com.oplus.tbluniformeditor.plugins.portraitblur.data;

import com.oplus.aiunit.vision.ij8;
import com.oplus.aiunit.vision.tue;
import com.oplus.aiunit.vision.ym4;
import com.oplus.aiunit.vision.zd8;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GainMapMeta.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003JY\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006'"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/GainMapMeta;", "", "ratioMin", "", "ratioMax", "gamma", "epsilonSdr", "epsilonHdr", "displayRatioSdr", "", "displayRatioHdr", "scale", "([F[F[F[F[FFFF)V", "getDisplayRatioHdr", "()F", "getDisplayRatioSdr", "getEpsilonHdr", "()[F", "getEpsilonSdr", "getGamma", "getRatioMax", "getRatioMin", "getScale", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class GainMapMeta {
    private final float displayRatioHdr;
    private final float displayRatioSdr;
    private final float[] epsilonHdr;
    private final float[] epsilonSdr;
    private final float[] gamma;
    private final float[] ratioMax;
    private final float[] ratioMin;
    private final float scale;

    public GainMapMeta(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(fArr, "ratioMin");
        Intrinsics.checkNotNullParameter(fArr2, "ratioMax");
        Intrinsics.checkNotNullParameter(fArr3, "gamma");
        Intrinsics.checkNotNullParameter(fArr4, "epsilonSdr");
        Intrinsics.checkNotNullParameter(fArr5, "epsilonHdr");
        this.ratioMin = fArr;
        this.ratioMax = fArr2;
        this.gamma = fArr3;
        this.epsilonSdr = fArr4;
        this.epsilonHdr = fArr5;
        this.displayRatioSdr = f;
        this.displayRatioHdr = f2;
        this.scale = f3;
    }

    public final float[] component1() {
        return this.ratioMin;
    }

    public final float[] component2() {
        return this.ratioMax;
    }

    public final float[] component3() {
        return this.gamma;
    }

    public final float[] component4() {
        return this.epsilonSdr;
    }

    public final float[] component5() {
        return this.epsilonHdr;
    }

    public final float component6() {
        return this.displayRatioSdr;
    }

    public final float component7() {
        return this.displayRatioHdr;
    }

    public final float component8() {
        return this.scale;
    }

    public final GainMapMeta copy(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(fArr, "ratioMin");
        Intrinsics.checkNotNullParameter(fArr2, "ratioMax");
        Intrinsics.checkNotNullParameter(fArr3, "gamma");
        Intrinsics.checkNotNullParameter(fArr4, "epsilonSdr");
        Intrinsics.checkNotNullParameter(fArr5, "epsilonHdr");
        return new GainMapMeta(fArr, fArr2, fArr3, fArr4, fArr5, f, f2, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GainMapMeta)) {
            return false;
        }
        GainMapMeta gainMapMeta = (GainMapMeta) obj;
        if (Intrinsics.areEqual(this.ratioMin, gainMapMeta.ratioMin) && Intrinsics.areEqual(this.ratioMax, gainMapMeta.ratioMax) && Intrinsics.areEqual(this.gamma, gainMapMeta.gamma) && Intrinsics.areEqual(this.epsilonSdr, gainMapMeta.epsilonSdr) && Intrinsics.areEqual(this.epsilonHdr, gainMapMeta.epsilonHdr) && Float.compare(this.displayRatioSdr, gainMapMeta.displayRatioSdr) == 0 && Float.compare(this.displayRatioHdr, gainMapMeta.displayRatioHdr) == 0 && Float.compare(this.scale, gainMapMeta.scale) == 0) {
            return true;
        }
        return false;
    }

    public final float getDisplayRatioHdr() {
        return this.displayRatioHdr;
    }

    public final float getDisplayRatioSdr() {
        return this.displayRatioSdr;
    }

    public final float[] getEpsilonHdr() {
        return this.epsilonHdr;
    }

    public final float[] getEpsilonSdr() {
        return this.epsilonSdr;
    }

    public final float[] getGamma() {
        return this.gamma;
    }

    public final float[] getRatioMax() {
        return this.ratioMax;
    }

    public final float[] getRatioMin() {
        return this.ratioMin;
    }

    public final float getScale() {
        return this.scale;
    }

    public int hashCode() {
        return Float.hashCode(this.scale) + ym4.a(this.displayRatioHdr, ym4.a(this.displayRatioSdr, ij8.a(this.epsilonHdr, ij8.a(this.epsilonSdr, ij8.a(this.gamma, ij8.a(this.ratioMax, Arrays.hashCode(this.ratioMin) * 31, 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GainMapMeta(ratioMin=");
        zd8.a(this.ratioMin, sb, ", ratioMax=");
        zd8.a(this.ratioMax, sb, ", gamma=");
        zd8.a(this.gamma, sb, ", epsilonSdr=");
        zd8.a(this.epsilonSdr, sb, ", epsilonHdr=");
        zd8.a(this.epsilonHdr, sb, ", displayRatioSdr=");
        sb.append(this.displayRatioSdr);
        sb.append(", displayRatioHdr=");
        sb.append(this.displayRatioHdr);
        sb.append(", scale=");
        return tue.b(sb, this.scale, ')');
    }
}
