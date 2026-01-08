package com.oplus.aiunit.vision;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: Constants.kt */
/* loaded from: classes9.dex */
public final class or4 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f8178a = LazyKt.lazy(b.INSTANCE);
    public static final Lazy b = LazyKt.lazy(a.INSTANCE);
    public static final Lazy c = LazyKt.lazy(d.INSTANCE);
    public static final Lazy d = LazyKt.lazy(c.INSTANCE);

    /* compiled from: Constants.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<oj5> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final oj5 invoke() {
            StringBuilder sb = new StringBuilder();
            oj5 oj5 = oj5.e;
            sb.append(oj5.k.f());
            sb.append("随身卡包（Card case）/Cshot");
            return new oj5(sb.toString());
        }
    }

    /* compiled from: Constants.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<oj5> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final oj5 invoke() {
            StringBuilder sb = new StringBuilder();
            oj5 oj5 = oj5.e;
            sb.append(oj5.k.f());
            sb.append("随身卡包（Card case）");
            return new oj5(sb.toString());
        }
    }

    /* compiled from: Constants.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<oj5> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final oj5 invoke() {
            StringBuilder sb = new StringBuilder();
            oj5 oj5 = oj5.e;
            sb.append(oj5.k.f());
            sb.append("卡证档案/Cshot");
            return new oj5(sb.toString());
        }
    }

    /* compiled from: Constants.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<oj5> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final oj5 invoke() {
            StringBuilder sb = new StringBuilder();
            oj5 oj5 = oj5.e;
            sb.append(oj5.k.f());
            sb.append("卡证档案");
            return new oj5(sb.toString());
        }
    }

    public static final oj5 a() {
        return (oj5) f8178a.getValue();
    }
}
