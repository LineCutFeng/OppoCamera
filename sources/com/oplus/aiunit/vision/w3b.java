package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class w3b implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IntegratePermissionManager f11540a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ w3b(IntegratePermissionManager integratePermissionManager, boolean z) {
        this.f11540a = integratePermissionManager;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        IntegratePermissionManager integratePermissionManager = this.f11540a;
        Intrinsics.checkNotNullParameter(integratePermissionManager, "this$0");
        integratePermissionManager.e(integratePermissionManager.f13458a, this.b);
    }
}
