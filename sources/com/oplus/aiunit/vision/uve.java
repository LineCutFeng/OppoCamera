package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.settingpage.b0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class uve implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ mwe.c f10995a;

    public /* synthetic */ uve(b0 b0Var) {
        this.f10995a = b0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        mwe.c cVar = this.f10995a;
        Intrinsics.checkNotNullParameter(cVar, "$positiveClick");
        cVar.b();
    }
}
