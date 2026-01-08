package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EventGroup.kt */
@SourceDebugExtension({"SMAP\nEventGroup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventGroup.kt\ncom/oplus/gallery/cobox/ecs/EcsEventPortGroup\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,104:1\n1855#2,2:105\n*S KotlinDebug\n*F\n+ 1 EventGroup.kt\ncom/oplus/gallery/cobox/ecs/EcsEventPortGroup\n*L\n102#1:105,2\n*E\n"})
/* loaded from: classes8.dex */
public final class z06<Port> {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f12783a = new ArrayList();

    public final void a(Function1<? super Port, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "scope");
        Iterator it = this.f12783a.iterator();
        while (it.hasNext()) {
            function1.invoke((Object) it.next());
        }
    }

    public final void b(Lambda lambda) {
        this.f12783a.remove(lambda);
    }

    public final void c(Lambda lambda) {
        this.f12783a.add(lambda);
    }
}
