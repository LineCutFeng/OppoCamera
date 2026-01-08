package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OtherSystemStorage.kt */
/* loaded from: classes9.dex */
public final class vle extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $andesSearchFeature;
    final /* synthetic */ boolean $isAndesSearchEnabled;
    final /* synthetic */ boolean $isOsVersionEnabled;
    final /* synthetic */ boolean $isSupportAndesSearch;
    final /* synthetic */ jle this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vle(boolean z, boolean z2, boolean z3, jle jle, boolean z4) {
        super(0);
        this.$isSupportAndesSearch = z;
        this.$andesSearchFeature = z2;
        this.$isOsVersionEnabled = z3;
        this.this$0 = jle;
        this.$isAndesSearchEnabled = z4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isSupportAndesSearch, result=" + this.$isSupportAndesSearch + ", andesSearchFeature=" + this.$andesSearchFeature + ", isOsVersionEnabled=" + this.$isOsVersionEnabled + ", isRegionCN=" + this.this$0.W0() + ", isAndesSearchEnabled=" + this.$isAndesSearchEnabled + ", isProductLight=" + this.this$0.O0();
    }
}
