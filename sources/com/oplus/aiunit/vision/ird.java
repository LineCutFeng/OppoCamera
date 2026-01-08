package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ird implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5614a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ird(Object obj, int i) {
        this.f5614a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2;
        int i3 = this.f5614a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                jrd.invoke$lambda$1((zrd) obj, dialogInterface, i);
                return;
            default:
                g1d g1d = (g1d) obj;
                Intrinsics.checkNotNullParameter(g1d, "this$0");
                dialogInterface.dismiss();
                z2a z2a = g1d.b;
                if (z2a != null) {
                    y2a y2a = g1d.c;
                    if (y2a != null) {
                        i2 = y2a.type();
                    } else {
                        i2 = -1;
                    }
                    z2a.a(i2);
                    return;
                }
                return;
        }
    }
}
