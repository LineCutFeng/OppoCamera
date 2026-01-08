package com.oplus.aiunit.vision;

import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Systems.kt */
@SourceDebugExtension({"SMAP\nSystems.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Systems.kt\ncom/oplus/gallery/cobox/ecs/system/CoEcsSystems\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,157:1\n1855#2,2:158\n1855#2,2:160\n*S KotlinDebug\n*F\n+ 1 Systems.kt\ncom/oplus/gallery/cobox/ecs/system/CoEcsSystems\n*L\n143#1:158,2\n149#1:160,2\n*E\n"})
/* loaded from: classes8.dex */
public final class h54 implements kpl {

    /* renamed from: a  reason: collision with root package name */
    public final y06 f4922a;
    public final LinkedHashSet b = new LinkedHashSet();

    public h54(y06 y06) {
        Intrinsics.checkNotNullParameter(y06, "context");
        this.f4922a = y06;
    }

    @Override // com.oplus.aiunit.vision.kpl
    public final void a() {
        for (pol pol : this.b) {
            pol.detach();
        }
    }

    @Override // com.oplus.aiunit.vision.kpl
    public final void b() {
        for (pol pol : this.b) {
            y06 y06 = this.f4922a;
            pol.a(y06, y06.d());
        }
    }

    @Override // com.oplus.aiunit.vision.kpl
    public final LinkedHashSet c() {
        return this.b;
    }

    public final void d(e6l e6l) {
        Intrinsics.checkNotNullParameter(e6l, "system");
        Intrinsics.checkNotNullParameter(e6l, "system");
        if (!this.b.add(e6l)) {
            throw new IllegalArgumentException(if3.a("System('", Reflection.getOrCreateKotlinClass(e6l.getClass()).getSimpleName(), "') has been added already, system conflicted"));
        }
    }

    @Override // com.oplus.aiunit.vision.kpl
    public final void release() {
        this.b.clear();
    }
}
