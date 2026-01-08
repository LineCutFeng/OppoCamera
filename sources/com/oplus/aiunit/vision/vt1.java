package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: BaseQualityScanner.kt */
/* loaded from: classes9.dex */
public final class vt1 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.FloatRef $newScore;
    final /* synthetic */ String $path;
    final /* synthetic */ float $score;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vt1(String str, float f, Ref.FloatRef floatRef) {
        super(0);
        this.$path = str;
        this.$score = f;
        this.$newScore = floatRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "differentiatedSameScore. " + this.$path + " has same score. " + this.$score + "->" + this.$newScore.element;
    }
}
