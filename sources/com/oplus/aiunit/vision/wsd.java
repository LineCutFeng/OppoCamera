package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ObservingScheduler.kt */
/* loaded from: classes8.dex */
public final class wsd implements rfj {

    /* renamed from: a  reason: collision with root package name */
    public final kpl f11838a;
    public final vol b;

    public wsd(y06 y06) {
        Intrinsics.checkNotNullParameter(y06, "context");
        h54 c = y06.c();
        Intrinsics.checkNotNull(c, "null cannot be cast to non-null type com.oplus.gallery.cobox.ecs.system.SystemsCtrl");
        this.f11838a = c;
        g54 d = y06.d();
        Intrinsics.checkNotNull(d, "null cannot be cast to non-null type com.oplus.gallery.cobox.ecs.systemdependency.SystemDependenciesCtrl");
        this.b = d;
    }

    @Override // com.oplus.aiunit.vision.rfj
    public final void a() {
        this.f11838a.b();
    }

    @Override // com.oplus.aiunit.vision.rfj
    public final String getName() {
        return "observing";
    }

    @Override // com.oplus.aiunit.vision.rfj
    public final void release() {
        kpl kpl = this.f11838a;
        kpl.a();
        kpl.release();
        this.b.release();
    }
}
