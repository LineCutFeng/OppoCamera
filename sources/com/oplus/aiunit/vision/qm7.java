package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.re8;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FIFOReadyJobStrategy.kt */
/* loaded from: classes10.dex */
public final class qm7 implements fja<CopyOnWriteArrayList<re8.a<?>>> {

    /* renamed from: a  reason: collision with root package name */
    public final CopyOnWriteArrayList<re8.a<?>> f9060a = new CopyOnWriteArrayList<>();

    @Override // com.oplus.aiunit.vision.fja
    public final boolean a() {
        boolean z;
        CopyOnWriteArrayList<re8.a<?>> copyOnWriteArrayList = this.f9060a;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    @Override // com.oplus.aiunit.vision.fja
    public final boolean c(re8.a<?> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "job");
        CopyOnWriteArrayList<re8.a<?>> copyOnWriteArrayList = this.f9060a;
        if (copyOnWriteArrayList != null) {
            return copyOnWriteArrayList.contains(aVar);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.fja
    public final void d(re8.a<?> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "job");
        CopyOnWriteArrayList<re8.a<?>> copyOnWriteArrayList = this.f9060a;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(aVar);
        }
    }

    @Override // com.oplus.aiunit.vision.fja
    public final re8.a<?> e() {
        CopyOnWriteArrayList<re8.a<?>> copyOnWriteArrayList;
        if (!a() || (copyOnWriteArrayList = this.f9060a) == null) {
            return null;
        }
        return (re8.a) CollectionsKt.removeFirstOrNull(copyOnWriteArrayList);
    }

    @Override // com.oplus.aiunit.vision.fja
    public final void f() {
        CopyOnWriteArrayList<re8.a<?>> copyOnWriteArrayList = this.f9060a;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
    }

    @Override // com.oplus.aiunit.vision.fja
    public final void b() {
    }
}
