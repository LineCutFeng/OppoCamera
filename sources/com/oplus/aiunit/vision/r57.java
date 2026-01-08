package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: EliminateVM.kt */
/* loaded from: classes10.dex */
public final class r57 implements yil {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f47 f9284a;

    public r57(f47 f47) {
        this.f9284a = f47;
    }

    @Override // com.oplus.aiunit.vision.yil
    public final void a(o90 o90) {
        Intrinsics.checkNotNullParameter(o90, "resultWrap");
        this.f9284a.E = o90.f7944a;
    }

    @Override // com.oplus.aiunit.vision.yil
    public final void onError(int i) {
        kg8.l("EliminateVM", 3, "ocrBitmapWithCache,errorCode:" + i, null);
        this.f9284a.E = "";
    }
}
