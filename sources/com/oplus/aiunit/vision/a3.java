package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: AIBestTakeProcessor.kt */
/* loaded from: classes10.dex */
public final class a3 extends Lambda implements Function0<String> {
    final /* synthetic */ int $exifDegree;
    final /* synthetic */ boolean $hasNoEffect;
    final /* synthetic */ boolean $isDegreeInvalid;
    final /* synthetic */ Ref.BooleanRef $isSameRatio;
    final /* synthetic */ double $mediaRatio;
    final /* synthetic */ double $thumbnailRatio;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a3(double d, double d2, boolean z, Ref.BooleanRef booleanRef, int i, boolean z2) {
        super(0);
        this.$thumbnailRatio = d;
        this.$mediaRatio = d2;
        this.$hasNoEffect = z;
        this.$isSameRatio = booleanRef;
        this.$exifDegree = i;
        this.$isDegreeInvalid = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getFaceInfoList: thumbnailRatio = " + this.$thumbnailRatio + " , mediaRatio = " + this.$mediaRatio + " , hasNoEffect = " + this.$hasNoEffect + " , isSameRatio = " + this.$isSameRatio.element + " ,  exifDegree = " + this.$exifDegree + " , isDegreeInvalid = " + this.$isDegreeInvalid;
    }
}
