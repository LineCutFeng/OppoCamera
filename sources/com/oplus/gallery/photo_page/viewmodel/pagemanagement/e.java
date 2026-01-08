package com.oplus.gallery.photo_page.viewmodel.pagemanagement;

import com.oplus.aiunit.vision.agf;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.tue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f14636a;
    public final a b;

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final d f14637a;
        public final d b;
        public final d c;
        public final Function0<Unit> d;
        public final Function0<Unit> e;

        public a() {
            this(null, null, 31);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f14637a, aVar.f14637a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && Intrinsics.areEqual(this.e, aVar.e)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            int hashCode2 = this.c.hashCode();
            int hashCode3 = this.d.hashCode();
            return this.e.hashCode() + ((hashCode3 + ((hashCode2 + ((hashCode + (this.f14637a.hashCode() * 31)) * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "DecorationAnimator(defaultParam=" + this.f14637a + ", halfImmersiveHideParam=" + this.b + ", pageExitParam=" + this.c + ", onStart=" + this.d + ", onEnd=" + this.e + ')';
        }

        public a(agf.c cVar, Function0 function0, int i) {
            d dVar;
            d dVar2 = null;
            if ((i & 1) != 0) {
                dVar = bq4.e("is_product_light", false, 6) ? d.d : d.c;
            } else {
                dVar = null;
            }
            d dVar3 = (i & 2) != 0 ? d.e : null;
            dVar2 = (i & 4) != 0 ? d.f : dVar2;
            Function0 function02 = (i & 8) != 0 ? c.INSTANCE : cVar;
            function0 = (i & 16) != 0 ? d.INSTANCE : function0;
            Intrinsics.checkNotNullParameter(dVar, "defaultParam");
            Intrinsics.checkNotNullParameter(dVar3, "halfImmersiveHideParam");
            Intrinsics.checkNotNullParameter(dVar2, "pageExitParam");
            Intrinsics.checkNotNullParameter(function02, "onStart");
            Intrinsics.checkNotNullParameter(function0, "onEnd");
            this.f14637a = dVar;
            this.b = dVar3;
            this.c = dVar2;
            this.d = function02;
            this.e = function0;
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends e {
        public static final b f = new b(new a(null, null, 31), true, null, null, 12);
        public static final b g = new b(new a(null, null, 31), false, null, null, 12);
        public final boolean c;
        public final Float d;
        public final String e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar, boolean z, Float f2, String str, int i) {
            super(false, aVar);
            f2 = (i & 4) != 0 ? null : f2;
            str = (i & 8) != 0 ? null : str;
            Intrinsics.checkNotNullParameter(aVar, "animator");
            this.c = z;
            this.d = f2;
            this.e = str;
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends e {
        public static final c d = new c(new a(null, null, 31), null);
        public final String c;

        public /* synthetic */ c() {
            throw null;
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(a aVar, String str) {
            super(true, aVar);
            Intrinsics.checkNotNullParameter(aVar, "animator");
            this.c = str;
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d {
        public static final d c = new d(0.3f);
        public static final d d = new d(0.1f);
        public static final d e = new d(0.25f);
        public static final d f = new d(0.06f);
        public static final d g = new d(0.1f);

        /* renamed from: a  reason: collision with root package name */
        public final float f14638a = 0.0f;
        public final float b;

        public d(float f2) {
            this.b = f2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (Float.compare(this.f14638a, dVar.f14638a) == 0 && Float.compare(this.b, dVar.b) == 0) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Float.hashCode(this.b) + (Float.hashCode(this.f14638a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SpringAnimationParam(bounce=");
            sb.append(this.f14638a);
            sb.append(", response=");
            return tue.b(sb, this.b, ')');
        }
    }

    public e(boolean z, a aVar) {
        this.f14636a = z;
        this.b = aVar;
    }
}
