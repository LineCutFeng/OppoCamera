package com.oplus.gallery.searchpage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: SearchPermissionHelper.kt */
/* loaded from: classes10.dex */
public final class d extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.BooleanRef $shouldGrantNetworkPermission;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(Ref.BooleanRef booleanRef) {
        super(0);
        this.$shouldGrantNetworkPermission = booleanRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "showListPrivacyStatementDialog. shouldGrantNetworkPermission: " + this.$shouldGrantNetworkPermission.element;
    }
}
