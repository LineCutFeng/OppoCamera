package com.oplus.aiunit.vision;

import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetails.kt */
/* loaded from: classes7.dex */
public final class knf extends Lambda implements Function0<String> {
    final /* synthetic */ String $addressString;
    final /* synthetic */ double[] $longitudeAndLatitude;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public knf(String str, double[] dArr) {
        super(0);
        this.$addressString = str;
        this.$longitudeAndLatitude = dArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onAddressAvailable, location: " + ow8.a(this.$addressString) + ", latitude = " + ow8.a(String.valueOf(ArraysKt.first(this.$longitudeAndLatitude))) + ", longitude = " + ow8.a(String.valueOf(ArraysKt.last(this.$longitudeAndLatitude)));
    }
}
