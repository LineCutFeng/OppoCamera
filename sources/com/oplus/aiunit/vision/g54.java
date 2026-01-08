package com.oplus.aiunit.vision;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SystemDependencies.kt */
@SourceDebugExtension({"SMAP\nSystemDependencies.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemDependencies.kt\ncom/oplus/gallery/cobox/ecs/systemdependency/CoEcsSystemDependencies\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,163:1\n215#2,2:164\n*S KotlinDebug\n*F\n+ 1 SystemDependencies.kt\ncom/oplus/gallery/cobox/ecs/systemdependency/CoEcsSystemDependencies\n*L\n157#1:164,2\n*E\n"})
/* loaded from: classes8.dex */
public final class g54 implements uol, vol {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f4424a = new LinkedHashMap();

    public g54(y06 y06) {
        Intrinsics.checkNotNullParameter(y06, "context");
    }

    @Override // com.oplus.aiunit.vision.uol
    public final boolean a(b16 b16) {
        boolean z;
        Intrinsics.checkNotNullParameter(b16, "systemDependency");
        synchronized (this.f4424a) {
            boolean containsKey = this.f4424a.containsKey(b16.getName());
            if (!containsKey) {
                this.f4424a.put(b16.getName(), b16);
            }
            z = !containsKey;
        }
        return z;
    }

    public final void b(b16 b16) {
        Intrinsics.checkNotNullParameter(b16, "systemDependency");
        if (!a(b16)) {
            throw new IllegalArgumentException(if3.a("SystemDependency('", b16.getName(), "') has been added, system dependency conflicted"));
        }
    }

    @Override // com.oplus.aiunit.vision.uol
    public final wol get(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        return (wol) this.f4424a.get(str);
    }

    @Override // com.oplus.aiunit.vision.vol
    public final void release() {
        synchronized (this.f4424a) {
            for (Map.Entry entry : this.f4424a.entrySet()) {
                ((wol) entry.getValue()).release();
            }
            this.f4424a.clear();
            Unit unit = Unit.INSTANCE;
        }
    }
}
