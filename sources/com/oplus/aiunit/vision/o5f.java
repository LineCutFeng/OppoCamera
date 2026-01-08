package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PetScanner.kt */
/* loaded from: classes9.dex */
public final class o5f extends Lambda implements Function0<String> {
    final /* synthetic */ int $index;
    final /* synthetic */ int $newGroupId;
    final /* synthetic */ int $oldGroupId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o5f(int i, int i2, int i3) {
        super(0);
        this.$index = i;
        this.$oldGroupId = i2;
        this.$newGroupId = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "splitList,  [" + this.$index + "] oldGroupId:" + this.$oldGroupId + " , newGroupId:" + this.$newGroupId;
    }
}
