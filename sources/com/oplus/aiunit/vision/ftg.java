package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPreviewViewModel.kt */
/* loaded from: classes8.dex */
public final class ftg extends Lambda implements Function0<String> {
    final /* synthetic */ SelectLimitType $limitType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ftg(SelectLimitType selectLimitType) {
        super(0);
        this.$limitType = selectLimitType;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[trySelectItem] toastString is null, " + this.$limitType + " can not get toast string";
    }
}
