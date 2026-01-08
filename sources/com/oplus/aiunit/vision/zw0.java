package com.oplus.aiunit.vision;

import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AnimateOperation.kt */
/* loaded from: classes9.dex */
public abstract class zw0 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f13161a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    /* compiled from: AnimateOperation.kt */
    /* loaded from: classes9.dex */
    public static final class a extends zw0 {
        public static final a h = new a();

        public a() {
            super(false, false, false, false, false, false, 127);
        }

        @Override // com.oplus.aiunit.vision.zw0
        public final boolean a(zw0 zw0) {
            boolean z;
            Intrinsics.checkNotNullParameter(zw0, "operation");
            if (Intrinsics.areEqual(zw0, e.h)) {
                z = true;
            } else {
                z = Intrinsics.areEqual(zw0, h);
            }
            if (z) {
                return true;
            }
            return Intrinsics.areEqual(zw0, i.h);
        }
    }

    /* compiled from: AnimateOperation.kt */
    /* loaded from: classes9.dex */
    public static final class b extends zw0 {
        public static final b h = new b();

        public b() {
            super(false, false, false, true, true, true, 71);
        }
    }

    /* compiled from: AnimateOperation.kt */
    /* loaded from: classes9.dex */
    public static final class c extends zw0 {
        public static final c h = new c();

        public c() {
            super(false, false, false, true, true, true, 71);
        }
    }

    /* compiled from: AnimateOperation.kt */
    /* loaded from: classes9.dex */
    public static final class d extends zw0 {
        public static final d h = new d();

        public d() {
            super(false, false, false, true, true, true, 71);
        }
    }

    /* compiled from: AnimateOperation.kt */
    /* loaded from: classes9.dex */
    public static final class e extends zw0 {
        public static final e h = new e();

        public e() {
            super(false, false, false, true, true, true, 71);
        }

        @Override // com.oplus.aiunit.vision.zw0
        public final boolean a(zw0 zw0) {
            boolean z;
            Intrinsics.checkNotNullParameter(zw0, "operation");
            if (Intrinsics.areEqual(zw0, h)) {
                z = true;
            } else {
                z = Intrinsics.areEqual(zw0, a.h);
            }
            if (z) {
                return true;
            }
            return Intrinsics.areEqual(zw0, i.h);
        }
    }

    /* compiled from: AnimateOperation.kt */
    @SourceDebugExtension({"SMAP\nAnimateOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimateOperation.kt\ncom/oplus/gallery/foundation/ui/animationcontrol/AnimateOperation$GroupOperation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,182:1\n1726#2,3:183\n*S KotlinDebug\n*F\n+ 1 AnimateOperation.kt\ncom/oplus/gallery/foundation/ui/animationcontrol/AnimateOperation$GroupOperation\n*L\n166#1:183,3\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class f extends zw0 {
        public final LinkedHashSet<zw0> h;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(LinkedHashSet<zw0> linkedHashSet) {
            super(((zw0) CollectionsKt.last(linkedHashSet)).f13161a, ((zw0) CollectionsKt.last(linkedHashSet)).b, ((zw0) CollectionsKt.last(linkedHashSet)).c, ((zw0) CollectionsKt.last(linkedHashSet)).d, ((zw0) CollectionsKt.last(linkedHashSet)).e, ((zw0) CollectionsKt.last(linkedHashSet)).f, 64);
            Intrinsics.checkNotNullParameter(linkedHashSet, "operations");
            this.h = linkedHashSet;
        }

        @Override // com.oplus.aiunit.vision.zw0
        public final boolean a(zw0 zw0) {
            Intrinsics.checkNotNullParameter(zw0, "operation");
            LinkedHashSet<zw0> linkedHashSet = this.h;
            if ((linkedHashSet instanceof Collection) && linkedHashSet.isEmpty()) {
                return true;
            }
            for (zw0 zw02 : linkedHashSet) {
                if (!zw02.a(zw0)) {
                    return false;
                }
            }
            return true;
        }
    }

    /* compiled from: AnimateOperation.kt */
    /* loaded from: classes9.dex */
    public static final class g extends zw0 {
        public static final g h = new g();

        public g() {
            super(false, false, false, false, false, false, 127);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return true;
        }

        public final int hashCode() {
            return 934096751;
        }

        public final String toString() {
            return "NoneOperation";
        }
    }

    /* compiled from: AnimateOperation.kt */
    /* loaded from: classes9.dex */
    public static final class h extends zw0 {
        public static final h h = new h();

        public h() {
            super(false, false, false, false, false, false, 127);
        }
    }

    /* compiled from: AnimateOperation.kt */
    /* loaded from: classes9.dex */
    public static final class i extends zw0 {
        public static final i h = new i();

        public i() {
            super(false, false, false, false, false, false, 127);
        }
    }

    /* compiled from: AnimateOperation.kt */
    /* loaded from: classes9.dex */
    public static final class j extends zw0 {
        public static final j h = new j();

        public j() {
            super(false, false, false, true, true, true, 71);
        }
    }

    /* compiled from: AnimateOperation.kt */
    /* loaded from: classes9.dex */
    public static final class k extends zw0 {
        public static final k h = new k();

        public k() {
            super(false, false, false, false, false, false, 127);
        }
    }

    /* compiled from: AnimateOperation.kt */
    /* loaded from: classes9.dex */
    public static final class l extends zw0 {
        public static final l h = new l();

        public l() {
            super(false, false, false, true, true, true, 71);
        }
    }

    /* compiled from: AnimateOperation.kt */
    /* loaded from: classes9.dex */
    public static final class m extends zw0 {
        public static final m h = new m();

        public m() {
            super(true, true, true, false, false, false, 120);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof m)) {
                return false;
            }
            m mVar = (m) obj;
            return true;
        }

        public final int hashCode() {
            return 751570653;
        }

        public final String toString() {
            return "UpdateClipRect";
        }
    }

    /* compiled from: AnimateOperation.kt */
    /* loaded from: classes9.dex */
    public static final class n extends zw0 {
        public static final n h = new n();

        public n() {
            super(false, false, false, false, false, false, 127);
        }
    }

    /* compiled from: AnimateOperation.kt */
    /* loaded from: classes9.dex */
    public static final class o extends zw0 {
        public static final o h = new o();

        public o() {
            super(false, false, false, false, false, false, 127);
        }
    }

    public zw0(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2) {
        z = (i2 & 1) != 0 ? false : z;
        z2 = (i2 & 2) != 0 ? false : z2;
        z3 = (i2 & 4) != 0 ? false : z3;
        z4 = (i2 & 8) != 0 ? false : z4;
        z5 = (i2 & 16) != 0 ? false : z5;
        z6 = (i2 & 32) != 0 ? false : z6;
        this.f13161a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
        this.g = false;
    }

    public boolean a(zw0 zw0) {
        Intrinsics.checkNotNullParameter(zw0, "operation");
        return true;
    }

    public final boolean b(zw0 zw0) {
        Intrinsics.checkNotNullParameter(zw0, "operation");
        if (Intrinsics.areEqual(this, zw0)) {
            return true;
        }
        if (this instanceof f) {
            return ((f) this).h.contains(zw0);
        }
        return false;
    }
}
