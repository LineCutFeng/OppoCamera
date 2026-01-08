package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PetBRData.kt */
/* loaded from: classes9.dex */
public final class t3f extends Lambda implements Function0<String> {
    final /* synthetic */ String $this_arrayStringToByteArray;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t3f(String str) {
        super(0);
        this.$this_arrayStringToByteArray = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "arrayStringToByteArray, parse fail, feature String is " + this.$this_arrayStringToByteArray;
    }
}
