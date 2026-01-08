package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class uj8 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10833a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uj8(int i, Object obj, Object obj2) {
        this.f10833a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f10833a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                p8n p8n = (p8n) obj2;
                Activity activity = (Activity) obj;
                Intrinsics.checkNotNullParameter(p8n, "$action");
                Intrinsics.checkNotNullParameter(activity, "$activity");
                dialogInterface.dismiss();
                p8n.j.d(activity);
                return;
            default:
                DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) obj;
                ((zd6) obj2).u();
                if (onClickListener != null) {
                    onClickListener.onClick(dialogInterface, i);
                    return;
                }
                return;
        }
    }
}
