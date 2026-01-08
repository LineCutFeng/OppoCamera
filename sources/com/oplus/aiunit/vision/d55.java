package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DataRepository.kt */
/* loaded from: classes9.dex */
public final class d55 extends Lambda implements Function0<String> {
    final /* synthetic */ long $groupId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d55(long j) {
        super(0);
        this.$groupId = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getPersonPetGroupAlbumModel, groupId:" + this.$groupId;
    }
}
