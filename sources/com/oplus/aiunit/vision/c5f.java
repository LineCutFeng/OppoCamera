package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PetScanner.kt */
/* loaded from: classes9.dex */
public final class c5f extends Lambda implements Function0<String> {
    final /* synthetic */ List<f4f> $imageScannedList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c5f(List<f4f> list) {
        super(0);
        this.$imageScannedList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$imageScannedList, new StringBuilder("prepareScanData,  imageScannedList: "));
    }
}
