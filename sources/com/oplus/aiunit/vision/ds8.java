package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryScanPetProviderHelper.kt */
/* loaded from: classes9.dex */
public final class ds8 extends Lambda implements Function0<String> {
    final /* synthetic */ v3f $petCluster;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ds8(v3f v3f) {
        super(0);
        this.$petCluster = v3f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateGroupData,  group_id:" + this.$petCluster.h + ", data:" + this.$petCluster.b;
    }
}
