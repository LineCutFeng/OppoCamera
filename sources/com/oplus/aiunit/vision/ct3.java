package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class ct3 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2977a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ct3(Object obj, int i) {
        this.f2977a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f2977a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                dt3.invokeSuspend$lambda$0((Function0) obj, dialogInterface, i);
                return;
            default:
                xf6 xf6 = (xf6) obj;
                Intrinsics.checkNotNullParameter(xf6, "$action");
                xf6.n.c();
                return;
        }
    }
}
