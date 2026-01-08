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
public final class q4b implements ListStatementBuilder.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IntegratePermissionManager f8808a;
    public final /* synthetic */ boolean b;

    public q4b(IntegratePermissionManager integratePermissionManager, boolean z) {
        this.f8808a = integratePermissionManager;
        this.b = z;
    }

    @Override // com.oplus.gallery.foundation.authorizing.ui.ListStatementBuilder.a
    public final void a(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "itemList");
        IntegratePermissionManager integratePermissionManager = this.f8808a;
        AlertDialog alertDialog = integratePermissionManager.f;
        if (bc3.a()) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new s4b(integratePermissionManager, arrayList, null), 2, null);
            e01.c().C(false);
            integratePermissionManager.o(alertDialog, true);
            integratePermissionManager.q(this.b);
        }
    }
}
