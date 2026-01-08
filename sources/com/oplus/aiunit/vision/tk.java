package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.zoa;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsAnimator.kt */
/* loaded from: classes4.dex */
public final class tk implements zoa {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ zha<?> f10388a;

    public tk(zha<?> zha) {
        this.f10388a = zha;
    }

    @Override // com.oplus.aiunit.vision.zoa
    public final void a(Object obj, String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(obj, "value");
        zha<?> zha = this.f10388a;
        if (zha instanceof dse) {
            ((dse) zha).b((Float) obj);
        } else if (zha instanceof ise) {
            ((ise) zha).b((Integer) obj);
        }
    }

    @Override // com.oplus.aiunit.vision.zoa
    public final void b(v93 v93, String str, Float f, int i) {
        zoa.a.a(this, str, f);
    }
}
