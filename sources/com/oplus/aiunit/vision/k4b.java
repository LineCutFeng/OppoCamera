package com.oplus.aiunit.vision;

import com.coui.appcompat.statement.COUIUserStatementDialog;
import com.oplus.aiunit.vision.n2l;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: IntegratePermissionManager.kt */
/* loaded from: classes8.dex */
public final class k4b extends Lambda implements Function0<n2l> {
    final /* synthetic */ IntegratePermissionManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k4b(IntegratePermissionManager integratePermissionManager) {
        super(0);
        this.this$0 = integratePermissionManager;
    }

    public static final void invoke$lambda$0(IntegratePermissionManager integratePermissionManager) {
        Intrinsics.checkNotNullParameter(integratePermissionManager, "this$0");
        COUIUserStatementDialog cOUIUserStatementDialog = integratePermissionManager.k;
        if (cOUIUserStatementDialog != null) {
            cOUIUserStatementDialog.dismiss();
        }
        integratePermissionManager.i = true;
    }

    @Override // kotlin.jvm.functions.Function0
    public final n2l invoke() {
        return new n2l(R$string.authorizing_privacy_full_statement_v6, new int[]{R$string.authorizing_basic_functions}, new n2l.a[]{new tg0(this.this$0, 3)}, 8);
    }
}
