package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ff2 implements l7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hf2 f4107a;

    public /* synthetic */ ff2(hf2 hf2) {
        this.f4107a = hf2;
    }

    @Override // com.oplus.aiunit.vision.l7a
    public final void a(String str) {
        hf2 hf2 = this.f4107a;
        Intrinsics.checkNotNullParameter(hf2, "this$0");
        Intrinsics.checkNotNullParameter(str, "it");
        if (Intrinsics.areEqual(str, "local_hdr_switch")) {
            hf2.B = bq4.e("local_hdr_switch_read", false, 6);
        }
    }
}
