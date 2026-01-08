package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.aiunit.vision.e49;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class c4b implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2640a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c4b(Object obj, int i) {
        this.f2640a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f2640a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                IntegratePermissionManager integratePermissionManager = (IntegratePermissionManager) obj;
                Intrinsics.checkNotNullParameter(integratePermissionManager, "this$0");
                dialogInterface.dismiss();
                integratePermissionManager.k(true);
                return;
            case 1:
                NotificationAction.f fVar = (NotificationAction.f) obj;
                Intrinsics.checkNotNullParameter(fVar, "$action");
                NotificationAction.e eVar = fVar.m;
                if (eVar != null) {
                    eVar.a();
                    return;
                }
                return;
            default:
                e49.j.a((e49) obj, dialogInterface, i);
                return;
        }
    }
}
