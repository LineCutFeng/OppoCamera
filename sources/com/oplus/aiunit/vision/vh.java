package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class vh implements l7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ wh f11258a;

    public /* synthetic */ vh(wh whVar) {
        this.f11258a = whVar;
    }

    @Override // com.oplus.aiunit.vision.l7a
    public final void a(String str) {
        wh whVar = this.f11258a;
        Intrinsics.checkNotNullParameter(whVar, "this$0");
        Intrinsics.checkNotNullParameter(str, "it");
        kg8.e(whVar.h, "[downloadStateListener] config is changed", null);
        whVar.g();
    }
}
