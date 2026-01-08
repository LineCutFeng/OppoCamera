package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: StateMachine.kt */
/* loaded from: classes10.dex */
public abstract class sxk implements Comparable<sxk> {

    /* renamed from: a  reason: collision with root package name */
    public final int f10128a;

    /* compiled from: StateMachine.kt */
    /* loaded from: classes10.dex */
    public static final class a extends sxk {
        public static final a b = new a();

        public a() {
            super(4);
        }

        @Override // java.lang.Object
        public final String toString() {
            return "CONTENT";
        }
    }

    /* compiled from: StateMachine.kt */
    /* loaded from: classes10.dex */
    public static final class b extends sxk {
        public static final b b = new b();

        public b() {
            super(1);
        }

        @Override // java.lang.Object
        public final String toString() {
            return "DATA";
        }
    }

    /* compiled from: StateMachine.kt */
    /* loaded from: classes10.dex */
    public static final class c extends sxk {
        public static final c b = new c();

        public c() {
            super(0);
        }

        @Override // java.lang.Object
        public final String toString() {
            return "IDLE";
        }
    }

    /* compiled from: StateMachine.kt */
    /* loaded from: classes10.dex */
    public static final class d extends sxk {
        public static final d b = new d();

        public d() {
            super(5);
        }

        @Override // java.lang.Object
        public final String toString() {
            return "PRESENT";
        }
    }

    /* compiled from: StateMachine.kt */
    /* loaded from: classes10.dex */
    public static final class e extends sxk {
        public static final e b = new e();

        public e() {
            super(3);
        }

        @Override // java.lang.Object
        public final String toString() {
            return "RENDER";
        }
    }

    /* compiled from: StateMachine.kt */
    /* loaded from: classes10.dex */
    public static final class f extends sxk {
        public static final f b = new f();

        public f() {
            super(2);
        }

        @Override // java.lang.Object
        public final String toString() {
            return "THUMB";
        }
    }

    public sxk(int i) {
        this.f10128a = i;
    }

    /* renamed from: a */
    public final int compareTo(sxk sxk) {
        Intrinsics.checkNotNullParameter(sxk, "rhs");
        Intrinsics.checkNotNullParameter(sxk, "rhs");
        return this.f10128a - sxk.f10128a;
    }

    public final sxk b(int i) {
        sxk a2 = q7l.a(RangesKt.coerceAtMost(RangesKt.coerceAtLeast(this.f10128a + i, 0), 5));
        Intrinsics.checkNotNull(a2);
        return a2;
    }
}
