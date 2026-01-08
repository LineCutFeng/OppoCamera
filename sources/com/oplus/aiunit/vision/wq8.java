package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: GalleryScanPersonPetProviderHelper.kt */
/* loaded from: classes9.dex */
public final class wq8 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.LongRef $mergeGroupId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wq8(Ref.LongRef longRef) {
        super(0);
        this.$mergeGroupId = longRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updatePersonPetGroupData, existPersonPetGroupDataInfo mergeGroupId=" + this.$mergeGroupId.element;
    }
}
