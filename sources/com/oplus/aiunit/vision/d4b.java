package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class d4b implements DialogInterface.OnCancelListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3110a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d4b(Object obj, int i) {
        this.f3110a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        int i = this.f3110a;
        Object obj = this.b;
        switch (i) {
            case 0:
                IntegratePermissionManager integratePermissionManager = (IntegratePermissionManager) obj;
                Intrinsics.checkNotNullParameter(integratePermissionManager, "this$0");
                integratePermissionManager.b.d(null);
                return;
            default:
                NotificationAction.f fVar = (NotificationAction.f) obj;
                Intrinsics.checkNotNullParameter(fVar, "$action");
                NotificationAction.e eVar = fVar.m;
                if (eVar != null) {
                    eVar.b();
                    return;
                }
                return;
        }
    }
}
