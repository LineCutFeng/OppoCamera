package com.oplus.aiunit.vision;

import androidx.appcompat.app.AlertDialog;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import com.oplus.gallery.foundation.authorizing.ui.ListStatementBuilder;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: IntegratePermissionManager.kt */
/* loaded from: classes8.dex */
public final class u4b implements ListStatementBuilder.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IntegratePermissionManager f10639a;
    public final /* synthetic */ boolean b;

    public u4b(IntegratePermissionManager integratePermissionManager, boolean z) {
        this.f10639a = integratePermissionManager;
        this.b = z;
    }

    @Override // com.oplus.gallery.foundation.authorizing.ui.ListStatementBuilder.a
    public final void a(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "itemList");
        IntegratePermissionManager integratePermissionManager = this.f10639a;
        AlertDialog alertDialog = integratePermissionManager.f;
        if (bc3.a()) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new w4b(integratePermissionManager, arrayList, null), 2, null);
            integratePermissionManager.o(alertDialog, true);
            integratePermissionManager.p(this.b);
        }
    }
}
