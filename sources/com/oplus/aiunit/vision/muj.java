package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionSortPreviewFragment;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class muj implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7340a;
    public final /* synthetic */ Object b;

    public /* synthetic */ muj(Object obj, int i) {
        this.f7340a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f7340a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Function1 function1 = (Function1) obj;
                int i3 = SelectionSortPreviewFragment.R;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(i));
                    return;
                }
                return;
            case 1:
                IntegratePermissionManager integratePermissionManager = (IntegratePermissionManager) obj;
                Intrinsics.checkNotNullParameter(integratePermissionManager, "this$0");
                dialogInterface.dismiss();
                integratePermissionManager.h(false);
                return;
            case 2:
                NotificationAction.c cVar = (NotificationAction.c) obj;
                Intrinsics.checkNotNullParameter(cVar, "$action");
                cVar.j.a();
                return;
            default:
                Context context = (Context) obj;
                Intrinsics.checkNotNullParameter(context, "$context");
                qkl.f9039a.getClass();
                if (qkl.c()) {
                    bt3.b((Activity) context, SyncStateInfoCreator.m.b.c.INSTANCE, 6);
                    return;
                } else {
                    do3.e(context, null, false);
                    return;
                }
        }
    }
}
