package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vy9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CoEcs.kt */
@SourceDebugExtension({"SMAP\nCoEcs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoEcs.kt\ncom/oplus/gallery/cobox/ecs/CoEcs\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,121:1\n1#2:122\n*E\n"})
/* loaded from: classes8.dex */
public final class v44 implements y06 {

    /* renamed from: a  reason: collision with root package name */
    public final vy9 f11097a;
    public final h54 b = new h54(this);
    public final g54 c = new g54(this);
    public rfj d = new wsd(this);

    public v44() {
        vy9 vy9 = new vy9();
        Intrinsics.checkNotNullParameter(vy9, "hierarchy");
        this.f11097a = vy9;
    }

    @Override // com.oplus.aiunit.vision.y06
    public final vy9.b a() {
        return this.f11097a.f11474a;
    }

    @Override // com.oplus.aiunit.vision.y06
    public final vy9.a b() {
        return this.f11097a.b;
    }

    @Override // com.oplus.aiunit.vision.y06
    public final h54 c() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.y06
    public final g54 d() {
        return this.c;
    }
}
