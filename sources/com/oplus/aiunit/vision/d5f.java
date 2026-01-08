package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PetScanner.kt */
/* loaded from: classes9.dex */
public final class d5f extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<cq1> $imageLocalList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d5f(ArrayList<cq1> arrayList) {
        super(0);
        this.$imageLocalList = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return z53.b(this.$imageLocalList, new StringBuilder("prepareScanData,  imageLocalList: "));
    }
}
