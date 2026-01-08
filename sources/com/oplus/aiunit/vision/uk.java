package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.zoa;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsAnimator.kt */
/* loaded from: classes4.dex */
public final class uk implements zoa {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h5a f10840a;
    public final /* synthetic */ int b;

    public uk(h5a h5a, int i) {
        this.f10840a = h5a;
        this.b = i;
    }

    @Override // com.oplus.aiunit.vision.zoa
    public final void a(Object obj, String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(obj, "value");
        h5a h5a = this.f10840a;
        if (h5a != null) {
            h5a.a(Integer.valueOf(this.b), str, obj);
        }
    }

    @Override // com.oplus.aiunit.vision.zoa
    public final void b(v93 v93, String str, Float f, int i) {
        zoa.a.a(this, str, f);
    }
}
