package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class ba9 extends Lambda implements Function0<String> {
    final /* synthetic */ long $initPathTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ba9(long j) {
        super(0);
        this.$initPathTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<initEngineFilePathIfNeed> cost time=");
        long j = this.$initPathTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
