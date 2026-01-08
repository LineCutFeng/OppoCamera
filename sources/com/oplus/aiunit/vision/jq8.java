package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryScanPersonPetProviderHelper.kt */
/* loaded from: classes9.dex */
public final class jq8 extends Lambda implements Function0<String> {
    final /* synthetic */ long $majorGroupId;
    final /* synthetic */ int $size;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jq8(long j, int i) {
        super(0);
        this.$majorGroupId = j;
        this.$size = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "uniteGroups, majorGroupId: " + this.$majorGroupId + ", groupList.size: " + this.$size;
    }
}
