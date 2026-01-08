package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class utb implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10971a;
    public final /* synthetic */ Object b;

    public /* synthetic */ utb(Object obj, int i) {
        this.f10971a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f10971a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                wtb wtb = (wtb) obj;
                Intrinsics.checkNotNullParameter(wtb, "this$0");
                DialogInterface.OnCancelListener onCancelListener = wtb.e;
                if (onCancelListener != null) {
                    onCancelListener.onCancel(dialogInterface);
                    return;
                }
                return;
            default:
                NotificationAction.b bVar = (NotificationAction.b) obj;
                Intrinsics.checkNotNullParameter(bVar, "$action");
                bVar.j.a();
                return;
        }
    }
}
