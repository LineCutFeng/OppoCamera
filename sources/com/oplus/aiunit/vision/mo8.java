package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryScanPersonPetProviderHelper.kt */
/* loaded from: classes9.dex */
public final class mo8 extends Lambda implements Function0<String> {
    final /* synthetic */ List<Long> $groupIdList;
    final /* synthetic */ int $size;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mo8(List<Long> list, int i) {
        super(0);
        this.$groupIdList = list;
        this.$size = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updatePersonGroupsDisband, groupIdList=" + this.$groupIdList + ", mergeGroupIdList.size: " + this.$size;
    }
}
