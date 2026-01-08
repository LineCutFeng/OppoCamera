package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.h8i;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IAppAbilityBroker.kt */
/* loaded from: classes7.dex */
public final class i8i {

    /* renamed from: a  reason: collision with root package name */
    public final List<h8i> f5391a;

    public i8i() {
        this(null);
    }

    public final h8i a(Class cls, fl flVar) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(flVar, "abilityInstance");
        h8i h8i = new h8i(cls, flVar.getClass(), flVar, 8);
        this.f5391a.add(h8i);
        return h8i;
    }

    public final <T extends m3a> h8i b(Class<? extends AutoCloseable> cls, Class<T> cls2) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(cls2, "abilityInstanceClass");
        h8i h8i = new h8i(cls, cls2, (fl) null, 12);
        this.f5391a.add(h8i);
        return h8i;
    }

    public final <T extends m3a> h8i c(Class<? extends AutoCloseable> cls, Class<T> cls2, h8i.a<T> aVar) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(cls2, "abilityInstanceClass");
        Intrinsics.checkNotNullParameter(aVar, "instanceSupplier");
        h8i h8i = new h8i(cls, cls2, (m3a) null, aVar);
        this.f5391a.add(h8i);
        return h8i;
    }

    public i8i(Object obj) {
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(arrayList, "publishConfigs");
        this.f5391a = arrayList;
    }
}
