package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class oyf extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $support;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oyf(boolean z) {
        super(0);
        this.$support = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onLnsSupportChanged] supportLns= " + this.$support;
    }
}
