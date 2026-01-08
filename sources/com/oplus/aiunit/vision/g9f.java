package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class g9f implements l7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i9f f4480a;

    public /* synthetic */ g9f(i9f i9f) {
        this.f4480a = i9f;
    }

    @Override // com.oplus.aiunit.vision.l7a
    public final void a(String str) {
        i9f i9f = this.f4480a;
        Intrinsics.checkNotNullParameter(i9f, "this$0");
        Intrinsics.checkNotNullParameter(str, "it");
        if (Intrinsics.areEqual(str, "brighten_compare_switch")) {
            boolean e = bq4.e("brighten_compare_switch", false, 6);
            if (i9f.P != e) {
                i9f.P = e;
                i9f.x();
            }
        } else if (Intrinsics.areEqual(str, "local_hdr_switch")) {
            i9f.m = bq4.e("local_hdr_switch_read", false, 6);
        }
    }
}
