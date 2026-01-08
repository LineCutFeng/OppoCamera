package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.protocol.AIProtocol;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GestureOperation.kt */
/* loaded from: classes10.dex */
public abstract class gy8 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f4841a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    /* compiled from: GestureOperation.kt */
    /* loaded from: classes10.dex */
    public static final class a extends gy8 {
        public static final a h = new a();

        public a() {
            super(false, false, false, true, true, false, true, 79);
        }

        @Override // com.oplus.aiunit.vision.gy8
        public final boolean a(gy8 gy8) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            Intrinsics.checkNotNullParameter(gy8, "other");
            if (Intrinsics.areEqual(gy8, b.h)) {
                z = true;
            } else {
                z = Intrinsics.areEqual(gy8, c.h);
            }
            if (z) {
                z2 = true;
            } else {
                z2 = Intrinsics.areEqual(gy8, j.h);
            }
            if (z2) {
                z3 = true;
            } else {
                z3 = Intrinsics.areEqual(gy8, l.h);
            }
            if (z3) {
                z4 = true;
            } else {
                z4 = Intrinsics.areEqual(gy8, d.h);
            }
            if (z4) {
                return true;
            }
            return Intrinsics.areEqual(gy8, e.h);
        }
    }

    /* compiled from: GestureOperation.kt */
    /* loaded from: classes10.dex */
    public static final class b extends gy8 {
        public static final b h = new b();

        public b() {
            super(false, false, true, true, true, true, false, AIProtocol.PROTOCOL_VERSION_AIGC_LOCAL);
        }

        @Override // com.oplus.aiunit.vision.gy8
        public final boolean a(gy8 gy8) {
            Intrinsics.checkNotNullParameter(gy8, "other");
            return true;
        }
    }

    /* compiled from: GestureOperation.kt */
    /* loaded from: classes10.dex */
    public static final class c extends gy8 {
        public static final c h = new c();

        public c() {
            super(false, false, true, true, false, false, true, 103);
        }

        @Override // com.oplus.aiunit.vision.gy8
        public final boolean a(gy8 gy8) {
            Intrinsics.checkNotNullParameter(gy8, "other");
            return Intrinsics.areEqual(gy8, b.h);
        }
    }

    /* compiled from: GestureOperation.kt */
    /* loaded from: classes10.dex */
    public static final class d extends gy8 {
        public static final d h = new d();

        public d() {
            super(false, false, true, true, true, false, true, 71);
        }

        @Override // com.oplus.aiunit.vision.gy8
        public final boolean a(gy8 gy8) {
            Intrinsics.checkNotNullParameter(gy8, "other");
            if (Intrinsics.areEqual(gy8, b.h)) {
                return true;
            }
            return Intrinsics.areEqual(gy8, e.h);
        }
    }

    /* compiled from: GestureOperation.kt */
    /* loaded from: classes10.dex */
    public static final class e extends gy8 {
        public static final e h = new e();

        public e() {
            super(false, false, true, true, true, false, true, 71);
        }

        @Override // com.oplus.aiunit.vision.gy8
        public final boolean a(gy8 gy8) {
            boolean z;
            Intrinsics.checkNotNullParameter(gy8, "other");
            if (Intrinsics.areEqual(gy8, b.h)) {
                z = true;
            } else {
                z = Intrinsics.areEqual(gy8, d.h);
            }
            if (z) {
                return true;
            }
            return Intrinsics.areEqual(gy8, c.h);
        }
    }

    /* compiled from: GestureOperation.kt */
    /* loaded from: classes10.dex */
    public static final class f extends gy8 {
        public static final f h = new f();

        public f() {
            super(false, false, false, true, true, false, true, 79);
        }

        @Override // com.oplus.aiunit.vision.gy8
        public final boolean a(gy8 gy8) {
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(gy8, "other");
            if (Intrinsics.areEqual(gy8, b.h)) {
                z = true;
            } else {
                z = Intrinsics.areEqual(gy8, g.h);
            }
            if (z) {
                z2 = true;
            } else {
                z2 = Intrinsics.areEqual(gy8, h.h);
            }
            if (z2) {
                return true;
            }
            return Intrinsics.areEqual(gy8, a.h);
        }
    }

    /* compiled from: GestureOperation.kt */
    /* loaded from: classes10.dex */
    public static final class g extends gy8 {
        public static final g h = new g();

        public g() {
            super(true, true, true, true, true, false, true, 68);
        }

        @Override // com.oplus.aiunit.vision.gy8
        public final boolean a(gy8 gy8) {
            Intrinsics.checkNotNullParameter(gy8, "other");
            return Intrinsics.areEqual(gy8, b.h);
        }
    }

    /* compiled from: GestureOperation.kt */
    /* loaded from: classes10.dex */
    public static final class h extends gy8 {
        public static final h h = new h();

        public h() {
            super(true, false, false, true, true, false, true, 78);
        }

        @Override // com.oplus.aiunit.vision.gy8
        public final boolean a(gy8 gy8) {
            Intrinsics.checkNotNullParameter(gy8, "other");
            return Intrinsics.areEqual(gy8, b.h);
        }
    }

    /* compiled from: GestureOperation.kt */
    /* loaded from: classes10.dex */
    public static final class i extends gy8 {
        public static final i h = new i();

        public i() {
            super(false, true, false, false, true, true, true, 29);
        }

        @Override // com.oplus.aiunit.vision.gy8
        public final boolean a(gy8 gy8) {
            boolean z;
            boolean z2;
            boolean z3;
            Intrinsics.checkNotNullParameter(gy8, "other");
            if (Intrinsics.areEqual(gy8, a.h)) {
                z = true;
            } else {
                z = Intrinsics.areEqual(gy8, c.h);
            }
            if (z) {
                z2 = true;
            } else {
                z2 = Intrinsics.areEqual(gy8, d.h);
            }
            if (z2) {
                z3 = true;
            } else {
                z3 = Intrinsics.areEqual(gy8, e.h);
            }
            if (z3) {
                return true;
            }
            return Intrinsics.areEqual(gy8, b.h);
        }
    }

    /* compiled from: GestureOperation.kt */
    /* loaded from: classes10.dex */
    public static final class j extends gy8 {
        public static final j h = new j();

        public j() {
            super(false, false, false, false, false, false, false, 255);
        }

        @Override // com.oplus.aiunit.vision.gy8
        public final boolean a(gy8 gy8) {
            Intrinsics.checkNotNullParameter(gy8, "other");
            if (Intrinsics.areEqual(gy8, b.h)) {
                return true;
            }
            return Intrinsics.areEqual(gy8, l.h);
        }
    }

    /* compiled from: GestureOperation.kt */
    /* loaded from: classes10.dex */
    public static final class k extends gy8 {
        public static final k h = new k();

        public k() {
            super(false, false, false, false, false, false, false, 255);
        }

        @Override // com.oplus.aiunit.vision.gy8
        public final boolean a(gy8 gy8) {
            Intrinsics.checkNotNullParameter(gy8, "other");
            return Intrinsics.areEqual(gy8, b.h);
        }
    }

    /* compiled from: GestureOperation.kt */
    /* loaded from: classes10.dex */
    public static final class l extends gy8 {
        public static final l h = new l();

        public l() {
            super(false, false, false, false, false, false, false, 255);
        }

        @Override // com.oplus.aiunit.vision.gy8
        public final boolean a(gy8 gy8) {
            Intrinsics.checkNotNullParameter(gy8, "other");
            if (Intrinsics.areEqual(gy8, b.h)) {
                return true;
            }
            return Intrinsics.areEqual(gy8, j.h);
        }
    }

    public gy8(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i2) {
        z = (i2 & 1) != 0 ? false : z;
        z2 = (i2 & 2) != 0 ? false : z2;
        z3 = (i2 & 8) != 0 ? false : z3;
        z4 = (i2 & 16) != 0 ? false : z4;
        z5 = (i2 & 32) != 0 ? false : z5;
        z6 = (i2 & 64) != 0 ? false : z6;
        z7 = (i2 & 128) != 0 ? false : z7;
        this.f4841a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
        this.g = z7;
    }

    public abstract boolean a(gy8 gy8);

    public final String toString() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "this::class.java.simpleName");
        return simpleName;
    }
}
