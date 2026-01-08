package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import android.view.KeyEvent;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class f4b implements DialogInterface.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IntegratePermissionManager f3988a;

    public /* synthetic */ f4b(IntegratePermissionManager integratePermissionManager) {
        this.f3988a = integratePermissionManager;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        IntegratePermissionManager integratePermissionManager = this.f3988a;
        Intrinsics.checkNotNullParameter(integratePermissionManager, "this$0");
        if (i != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        integratePermissionManager.b.d(dialogInterface);
        return true;
    }
}
