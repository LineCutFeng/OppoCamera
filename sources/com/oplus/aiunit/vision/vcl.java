package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class vcl implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11194a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vcl(Object obj, int i) {
        this.f11194a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.f11194a) {
            case 0:
                ((wcl) this.b).getClass();
                wcl.f11653a = false;
                return;
            default:
                Function0 function0 = (Function0) this.b;
                Intrinsics.checkNotNullParameter(function0, "$listener");
                function0.invoke();
                return;
        }
    }
}
