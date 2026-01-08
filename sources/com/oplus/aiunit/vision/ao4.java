package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* compiled from: ComponentProperty.kt */
/* loaded from: classes8.dex */
public final class ao4<V> {

    /* renamed from: a  reason: collision with root package name */
    public final nn4<?> f2009a;
    public V b;
    public final a c = a.INSTANCE;

    /* compiled from: ComponentProperty.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function2<V, V, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final void invoke(V v, V v2) {
        }
    }

    public ao4(nn4<?> nn4, V v) {
        Intrinsics.checkNotNullParameter(nn4, "component");
        this.f2009a = nn4;
        this.b = v;
    }

    public final Object a(KProperty kProperty) {
        Intrinsics.checkNotNullParameter(kProperty, "property");
        return this.b;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(KProperty kProperty, Object obj) {
        Intrinsics.checkNotNullParameter(kProperty, "property");
        if (!Intrinsics.areEqual(this.b, obj)) {
            V v = this.b;
            this.b = obj;
            this.c.invoke((a) v, (V) obj);
            nn4<?> nn4 = this.f2009a;
            nn4.f7662a.invoke(nn4);
        }
    }
}
