package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class apj implements DialogInterface.OnCancelListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ cpj f2021a;

    public /* synthetic */ apj(cpj cpj) {
        this.f2021a = cpj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        cpj cpj = this.f2021a;
        Intrinsics.checkNotNullParameter(cpj, "this$0");
        cpj.e();
        cpj.k = null;
    }
}
