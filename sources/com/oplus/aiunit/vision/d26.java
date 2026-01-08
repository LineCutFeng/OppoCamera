package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditInfoObserver.kt */
/* loaded from: classes10.dex */
public final class d26 extends Lambda implements Function0<String> {
    final /* synthetic */ oz1[] $resultArr;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d26(oz1[] oz1Arr) {
        super(0);
        this.$resultArr = oz1Arr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "processUpdate, insert result=" + oz1.b(this.$resultArr);
    }
}
