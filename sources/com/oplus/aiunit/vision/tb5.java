package com.oplus.aiunit.vision;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DefaultScheduler.kt */
/* loaded from: classes10.dex */
public final class tb5 {

    /* renamed from: a  reason: collision with root package name */
    public static final hwh f10271a;
    public static final ec5 b;
    public static final hwh c = new hwh(new s0m("OG-Decode", a(), 12));
    public static final Lazy d = LazyKt.lazy(a.INSTANCE);

    /* compiled from: DefaultScheduler.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<hwh> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final hwh invoke() {
            return new hwh(new s0m("OG-SubDecode", tb5.a(), 12));
        }
    }

    static {
        hwh hwh = new hwh(new s0m(null, 4, 13));
        f10271a = hwh;
        ec5 ec5 = new ec5("lowPriority", Integer.MAX_VALUE, hwh.c, hwh);
        ((qzj) hwh.d.getValue()).e(ec5);
        b = ec5;
    }

    public static int a() {
        return ((Number) tgc.f(Integer.valueOf(Runtime.getRuntime().availableProcessors() - 2), 5, 8)).intValue();
    }
}
