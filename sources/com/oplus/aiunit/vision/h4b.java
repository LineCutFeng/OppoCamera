package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class h4b implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4913a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h4b(Object obj, int i) {
        this.f4913a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f4913a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                IntegratePermissionManager integratePermissionManager = (IntegratePermissionManager) obj;
                Intrinsics.checkNotNullParameter(integratePermissionManager, "this$0");
                dialogInterface.dismiss();
                integratePermissionManager.m();
                return;
            default:
                trd.invoke$lambda$1((zrd) obj, dialogInterface, i);
                return;
        }
    }
}
