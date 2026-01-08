package com.oplus.aiunit.vision;

import androidx.annotation.RequiresApi;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RuntimeShaderAnimator.kt */
/* loaded from: classes4.dex */
public final class d8j implements zoa {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a8j f3161a;

    public d8j(a8j a8j) {
        this.f3161a = a8j;
    }

    @Override // com.oplus.aiunit.vision.zoa
    @RequiresApi(33)
    public final void a(Object obj, String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(obj, "value");
        this.f3161a.k(0, str, obj);
    }

    @Override // com.oplus.aiunit.vision.zoa
    public final void b(v93 v93, String str, Float f, int i) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(f, "value");
        this.f3161a.k(i, str, f);
    }
}
