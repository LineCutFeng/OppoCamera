package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pzj;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.abilities.editing.sink.c;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditingSession.kt */
/* loaded from: classes9.dex */
public final class n96 implements pzj.a {

    /* renamed from: a  reason: collision with root package name */
    public wh1 f7495a;
    public final float b;
    public IAvSink c;

    public n96(ozj ozj) {
        nth nth = ozj.e;
        this.f7495a = nth.f7766a;
        this.b = nth.b;
        this.c = nth.c;
    }

    @Override // com.oplus.aiunit.vision.pzj.a
    public final void a(wh1 wh1) {
        Intrinsics.checkNotNullParameter(wh1, "<set-?>");
        this.f7495a = wh1;
    }

    @Override // com.oplus.aiunit.vision.pzj.a
    public final wh1 b() {
        return this.f7495a;
    }

    @Override // com.oplus.aiunit.vision.pzj.a
    public final void c(c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.c = cVar;
    }
}
