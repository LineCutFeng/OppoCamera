package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.g;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class h9f implements g.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i9f f4982a;

    public /* synthetic */ h9f(i9f i9f) {
        this.f4982a = i9f;
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.g.b
    public final void a(g.a aVar) {
        i9f i9f = this.f4982a;
        Intrinsics.checkNotNullParameter(i9f, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "it");
        kg8.c("PhotoBrightenViewModel", 3, new caf(aVar));
        boolean z = !Intrinsics.areEqual(aVar, g.a.c.b);
        if (i9f.Q != z) {
            i9f.Q = z;
            i9f.x();
        }
    }
}
