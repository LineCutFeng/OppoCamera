package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: SourceOperation.kt */
/* loaded from: classes9.dex */
public abstract class j2l {

    /* renamed from: a  reason: collision with root package name */
    public final int f5727a;

    /* compiled from: SourceOperation.kt */
    /* loaded from: classes9.dex */
    public static final class a extends j2l {
        public static final a b = new a();

        public a() {
            super(3);
        }
    }

    /* compiled from: SourceOperation.kt */
    /* loaded from: classes9.dex */
    public static final class b extends j2l {
        public static final b b = new b();

        public b() {
            super(2);
        }
    }

    /* compiled from: SourceOperation.kt */
    /* loaded from: classes9.dex */
    public static final class c extends j2l {
        public static final c b = new c();

        public c() {
            super(1);
        }
    }

    /* compiled from: SourceOperation.kt */
    /* loaded from: classes9.dex */
    public static final class d extends j2l {
        public static final d b = new d();

        public d() {
            super(0);
        }
    }

    public j2l(int i) {
        this.f5727a = i;
    }

    public final boolean a(j2l j2l) {
        Intrinsics.checkNotNullParameter(j2l, "other");
        int i = this.f5727a;
        int i2 = j2l.f5727a;
        if ((i & i2) == i2) {
            return true;
        }
        return false;
    }
}
