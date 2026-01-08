package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TextSection.kt */
/* loaded from: classes10.dex */
public final class rxl extends Lambda implements Function0<String> {
    final /* synthetic */ int $index;
    final /* synthetic */ boolean $isAddBg;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rxl(int i, boolean z) {
        super(0);
        this.$index = i;
        this.$isAddBg = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onColorIndexChanged] index: " + this.$index + ", isAddBg: " + this.$isAddBg;
    }
}
