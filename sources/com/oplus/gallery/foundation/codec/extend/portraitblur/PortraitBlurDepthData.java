package com.oplus.gallery.foundation.codec.extend.portraitblur;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: PortraitBlurDepthStruct.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u000b\b&\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u000e\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/oplus/gallery/foundation/codec/extend/portraitblur/PortraitBlurDepthData;", "", "fNumber", "", "blurApertures", "", "blurValue", "(Ljava/lang/Float;[F[F)V", "getBlurApertures", "()[F", "blurStrengthParam", "getBlurStrengthParam", "()Ljava/lang/Float;", "getBlurValue", "getFNumber", "Ljava/lang/Float;", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public abstract class PortraitBlurDepthData {
    private final float[] blurApertures;
    private final float[] blurValue;
    private final Float fNumber;

    public PortraitBlurDepthData() {
        this(null, null, null, 7, null);
    }

    public final float[] getBlurApertures() {
        return this.blurApertures;
    }

    public abstract Float getBlurStrengthParam();

    public final float[] getBlurValue() {
        return this.blurValue;
    }

    public final Float getFNumber() {
        return this.fNumber;
    }

    public PortraitBlurDepthData(Float f, float[] fArr, float[] fArr2) {
        this.fNumber = f;
        this.blurApertures = fArr;
        this.blurValue = fArr2;
    }

    public /* synthetic */ PortraitBlurDepthData(Float f, float[] fArr, float[] fArr2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Float.valueOf(0.0f) : f, (i & 2) != 0 ? null : fArr, (i & 4) != 0 ? null : fArr2);
    }
}
