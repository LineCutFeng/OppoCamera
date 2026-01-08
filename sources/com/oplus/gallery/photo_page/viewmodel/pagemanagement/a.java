package com.oplus.gallery.photo_page.viewmodel.pagemanagement;

import com.google.android.material.internal.ViewUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public final int f14635a;

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* renamed from: com.oplus.gallery.photo_page.viewmodel.pagemanagement.a$a  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0896a extends a {
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends a {
        public static final b b = new b();

        public b() {
            super(ViewUtils.EDGE_TO_EDGE_FLAGS);
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends a {
        public static final c b = new c();

        public c() {
            super(512);
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends a {
        public static final d b = new d();

        public d() {
            super(256);
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends a {
        public static final e b = new e();

        public e() {
            super(2);
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f extends a {
        public static final f b = new f();

        public f() {
            super(1024);
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g extends a {
        public static final g b = new g();

        public g() {
            super(128);
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class h extends a {
        public static final h b = new h();

        public h() {
            super(0);
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class i extends a {
        public static final i b = new i();

        public i() {
            super(Integer.MAX_VALUE);
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class j extends a {
        public static final j b = new j();

        public j() {
            super(32);
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class k extends a {
        public static final k b = new k();

        public k() {
            super(64);
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class l extends a {
        public static final l b = new l();

        public l() {
            super(16);
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class m extends a {
        public static final m b = new m();

        public m() {
            super(4);
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class n extends a {
        public static final n b = new n();

        public n() {
            super(1);
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class o extends a {
        public static final o b = new o();

        public o() {
            super(8);
        }
    }

    public a(int i2) {
        this.f14635a = i2;
    }

    public final boolean a(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "other");
        int i2 = this.f14635a;
        int i3 = aVar.f14635a;
        if ((i2 & i3) == i3) {
            return true;
        }
        return false;
    }

    public final a b(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "other");
        int i2 = aVar.f14635a;
        if (i2 == 0) {
            return this;
        }
        return new C0896a(this.f14635a & (~i2));
    }

    public final a c(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "other");
        int i2 = aVar.f14635a;
        if (i2 == 0) {
            return this;
        }
        return new C0896a(this.f14635a | i2);
    }

    public final boolean equals(Object obj) {
        a aVar;
        if (obj instanceof a) {
            aVar = (a) obj;
        } else {
            aVar = null;
        }
        if (aVar == null || this.f14635a != aVar.f14635a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f14635a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PageOperationState(flags=");
        String num = Integer.toString(this.f14635a, CharsKt.checkRadix(2));
        Intrinsics.checkNotNullExpressionValue(num, "toString(...)");
        sb.append(num);
        sb.append(')');
        return sb.toString();
    }
}
