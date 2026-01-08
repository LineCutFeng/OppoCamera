package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MainTabAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class x4c extends Lambda implements Function0<String> {
    final /* synthetic */ tf0<?> $groupInfo;
    final /* synthetic */ int $index;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x4c(int i, tf0<?> tf0) {
        super(0);
        this.$index = i;
        this.$groupInfo = tf0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onCreateViewData:not found group,pls check! " + this.$index + ' ' + this.$groupInfo;
    }
}
