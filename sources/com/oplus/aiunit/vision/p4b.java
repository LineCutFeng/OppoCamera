package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.n2l;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: IntegratePermissionManager.kt */
/* loaded from: classes8.dex */
public final class p4b extends Lambda implements Function0<n2l> {
    final /* synthetic */ IntegratePermissionManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p4b(IntegratePermissionManager integratePermissionManager) {
        super(0);
        this.this$0 = integratePermissionManager;
    }

    public static final void invoke$lambda$0(IntegratePermissionManager integratePermissionManager) {
        Intrinsics.checkNotNullParameter(integratePermissionManager, "this$0");
        integratePermissionManager.l();
    }

    public static final void invoke$lambda$1(IntegratePermissionManager integratePermissionManager) {
        Intrinsics.checkNotNullParameter(integratePermissionManager, "this$0");
        integratePermissionManager.n();
    }

    @Override // kotlin.jvm.functions.Function0
    public final n2l invoke() {
        int i = R$string.authorizing_check_details_msg_2;
        int[] iArr = {R$string.authorizing_privacy_policy, R$string.authorizing_user_agreement};
        IntegratePermissionManager integratePermissionManager = this.this$0;
        return new n2l(i, iArr, new n2l.a[]{new n4b(integratePermissionManager), new o4b(integratePermissionManager)}, 8);
    }
}
