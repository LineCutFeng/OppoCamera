package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.mx0;
import com.oplus.aiunit.vision.zw0;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnimateStateMachine.kt */
/* loaded from: classes9.dex */
public final class ax0 {

    /* renamed from: a  reason: collision with root package name */
    public final Function0<Boolean> f2125a;
    public final Function0<Boolean> b;
    public final Function1<zw0, Unit> c;
    public zw0 d = zw0.g.h;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;

    public ax0(mx0.a aVar, mx0.b bVar, mx0.c cVar) {
        Intrinsics.checkNotNullParameter(aVar, "isContentSnappedBack");
        Intrinsics.checkNotNullParameter(bVar, "isContentReachedMinScale");
        Intrinsics.checkNotNullParameter(cVar, "onOperationChange");
        this.f2125a = aVar;
        this.b = bVar;
        this.c = cVar;
    }

    public final void a(zw0 zw0) {
        zw0 zw02 = this.d;
        this.d = zw0;
        if (!Intrinsics.areEqual(zw02, zw0)) {
            zw0 zw03 = this.d;
            this.f = zw03.b;
            this.g = zw03.c;
            this.e = zw03.f13161a;
            this.h = zw03.g;
            this.j = zw03.f;
            this.k = zw03.e;
            this.i = zw03.d;
            kg8.b("AnimateStateMachine", 5, "[currentOperation] changed:" + zw02.getClass().getSimpleName() + " -> " + zw0.getClass().getSimpleName());
            this.c.invoke(zw0);
        }
    }

    public final void b(zw0 zw0) {
        zw0.f fVar;
        if (Intrinsics.areEqual(this.d, zw0.g.h)) {
            a(zw0);
        } else if (this.d.a(zw0)) {
            zw0 zw02 = this.d;
            zw02.getClass();
            Intrinsics.checkNotNullParameter(zw0, "other");
            if (zw02 instanceof zw0.f) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.addAll(((zw0.f) zw02).h);
                linkedHashSet.remove(zw0);
                linkedHashSet.add(zw0);
                fVar = new zw0.f(linkedHashSet);
            } else {
                fVar = new zw0.f(SetsKt.linkedSetOf(zw02, zw0));
            }
            a(fVar);
        } else {
            kg8.b("AnimateStateMachine", 5, "[tryUpdateOperation] forbid operation:" + zw0 + ", currentOperation:" + this.d);
            this.f = true;
            this.g = true;
            this.e = true;
            this.h = true;
            this.j = true;
            this.k = true;
            this.i = true;
        }
    }
}
