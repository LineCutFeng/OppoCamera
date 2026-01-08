package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class f9f implements vba {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i9f f4046a;

    public /* synthetic */ f9f(i9f i9f) {
        this.f4046a = i9f;
    }

    @Override // com.oplus.aiunit.vision.vba
    public final void a(boolean z, float f, Integer num) {
        i9f i9f = this.f4046a;
        Intrinsics.checkNotNullParameter(i9f, "this$0");
        bd2.f(i9f.F, Float.valueOf(f));
        boolean j = i9f.j();
        if (j != i9f.H) {
            kg8.c("PhotoBrightenViewModel", 3, new j9f(j));
            i9f.x();
            i9f.H = j;
        }
    }
}
