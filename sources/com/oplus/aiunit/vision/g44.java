package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.task.TaskManager;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SolutionManager.kt */
@SourceDebugExtension({"SMAP\nSolutionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolutionManager.kt\ncom/oplus/gallery/cobox/solutions/CoBoxSolutionManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,417:1\n1#2:418\n*E\n"})
/* loaded from: classes8.dex */
public final class g44 {

    /* renamed from: a  reason: collision with root package name */
    public final ly3 f4410a;
    public final TaskManager d;
    public h44 b = new h44(MapsKt.emptyMap(), CollectionsKt.emptyList());
    public final m44 c = new m44(0);
    public final LinkedHashMap e = new LinkedHashMap();

    public g44(ly3 ly3) {
        Intrinsics.checkNotNullParameter(ly3, "context");
        this.f4410a = ly3;
        this.d = ly3.c();
    }
}
