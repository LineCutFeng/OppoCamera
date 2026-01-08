package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ev0;
import com.oplus.gallery.framework.abilities.search.SearchAbilityImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: SearchImpl.kt */
/* loaded from: classes9.dex */
public final class wjj {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ev0.b f11724a;

    /* compiled from: SearchImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $version;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$version = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getMMModelVersion. version: " + this.$version;
        }
    }

    /* compiled from: SearchImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.BooleanRef $abilityIsSupport;
        final /* synthetic */ Ref.BooleanRef $featureIsSupport;
        final /* synthetic */ boolean $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2) {
            super(0);
            this.$result = z;
            this.$featureIsSupport = booleanRef;
            this.$abilityIsSupport = booleanRef2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isCaptionSearchEnabled, result = " + this.$result + ", featureIsSupport = " + this.$featureIsSupport.element + ", abilityIsSupport = " + this.$abilityIsSupport.element;
        }
    }

    /* compiled from: SearchImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.BooleanRef $abilityIsSupport;
        final /* synthetic */ Ref.BooleanRef $featureIsSupport;
        final /* synthetic */ boolean $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2) {
            super(0);
            this.$result = z;
            this.$featureIsSupport = booleanRef;
            this.$abilityIsSupport = booleanRef2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isMultiModalSearchEnabled, result = " + this.$result + ", featureIsSupport = " + this.$featureIsSupport.element + ", abilityIsSupport = " + this.$abilityIsSupport.element;
        }
    }

    /* compiled from: SearchImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.BooleanRef $abilityIsSupport;
        final /* synthetic */ Ref.BooleanRef $featureIsSupport;
        final /* synthetic */ boolean $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2) {
            super(0);
            this.$result = z;
            this.$featureIsSupport = booleanRef;
            this.$abilityIsSupport = booleanRef2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isOcrSemanticSearchEnabled, result = " + this.$result + ", featureIsSupport = " + this.$featureIsSupport.element + ", abilityIsSupport = " + this.$abilityIsSupport.element;
        }
    }

    public wjj(ev0.b bVar) {
        this.f11724a = bVar;
    }

    public final String a() {
        String a2;
        ev0.b bVar = this.f11724a;
        if (bVar == null || (a2 = bVar.a()) == null) {
            return "";
        }
        return a2;
    }

    public final String b() {
        String b2;
        ev0.b bVar = this.f11724a;
        if (bVar == null || (b2 = bVar.b()) == null) {
            return "";
        }
        return b2;
    }

    public final String c() {
        String c2;
        ev0.b bVar = this.f11724a;
        if (bVar == null || (c2 = bVar.c()) == null) {
            return "";
        }
        return c2;
    }

    public final String d() {
        String str;
        uda uda = SearchAbilityImpl.t;
        if (uda == null || (str = uda.o()) == null) {
            str = "";
        }
        kg8.c("Search.SearchImpl", 3, new a(str));
        Intrinsics.checkNotNull(str);
        return str;
    }

    public final String e() {
        String d2;
        ev0.b bVar = this.f11724a;
        if (bVar == null || (d2 = bVar.d()) == null) {
            return "";
        }
        return d2;
    }

    public final long f() {
        Long e;
        ev0.b bVar = this.f11724a;
        if (bVar == null || (e = bVar.e()) == null) {
            return 2000;
        }
        return e.longValue();
    }

    public final String g() {
        String f;
        ev0.b bVar = this.f11724a;
        if (bVar == null || (f = bVar.f()) == null) {
            return "";
        }
        return f;
    }

    public final String h() {
        String g;
        ev0.b bVar = this.f11724a;
        if (bVar == null || (g = bVar.g()) == null) {
            return "";
        }
        return g;
    }

    public final boolean i() {
        Boolean l6;
        if (bi8.V() && yij.f12569a == 1) {
            return true;
        }
        m7a m7a = SearchAbilityImpl.s;
        if (m7a == null || (l6 = m7a.l6("feature_is_support_andes_search", false)) == null) {
            return false;
        }
        return l6.booleanValue();
    }

    public final boolean j() {
        boolean z;
        boolean z2;
        Boolean l6;
        Boolean l62;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        boolean z3 = true;
        if (!bi8.V() || yij.f12569a != 1 || !yij.f) {
            m7a m7a = SearchAbilityImpl.s;
            if (m7a == null || (l62 = m7a.l6("feature_is_support_caption", false)) == null) {
                z = false;
            } else {
                z = l62.booleanValue();
            }
            booleanRef.element = z;
            m7a m7a2 = SearchAbilityImpl.s;
            if (m7a2 == null || (l6 = m7a2.l6("ability_is_support_caption_embedding", false)) == null) {
                z2 = false;
            } else {
                z2 = l6.booleanValue();
            }
            booleanRef2.element = z2;
            if (!booleanRef.element || !z2) {
                z3 = false;
            }
        }
        kg8.c("Search.SearchImpl", 3, new b(z3, booleanRef, booleanRef2));
        return z3;
    }

    public final boolean k() {
        if (!bi8.V() || yij.f12569a != 1 || !yij.c) {
            return false;
        }
        return true;
    }

    public final boolean l() {
        boolean z;
        boolean z2;
        Boolean l6;
        Boolean l62;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        boolean z3 = true;
        if (!bi8.V() || yij.f12569a != 1 || !yij.b) {
            m7a m7a = SearchAbilityImpl.s;
            if (m7a == null || (l62 = m7a.l6("feature_is_support_multimodal", false)) == null) {
                z = false;
            } else {
                z = l62.booleanValue();
            }
            booleanRef.element = z;
            m7a m7a2 = SearchAbilityImpl.s;
            if (m7a2 == null || (l6 = m7a2.l6("ability_is_support_multimodal", false)) == null) {
                z2 = false;
            } else {
                z2 = l6.booleanValue();
            }
            booleanRef2.element = z2;
            if (!booleanRef.element || !z2) {
                z3 = false;
            }
        }
        kg8.c("Search.SearchImpl", 3, new c(z3, booleanRef, booleanRef2));
        return z3;
    }

    public final boolean m() {
        boolean z;
        boolean z2;
        Boolean l6;
        Boolean l62;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        boolean z3 = true;
        if (!bi8.V() || yij.f12569a != 1 || !yij.e) {
            m7a m7a = SearchAbilityImpl.s;
            if (m7a == null || (l62 = m7a.l6("feature_is_support_ocrembedding", false)) == null) {
                z = false;
            } else {
                z = l62.booleanValue();
            }
            booleanRef.element = z;
            m7a m7a2 = SearchAbilityImpl.s;
            if (m7a2 == null || (l6 = m7a2.l6("ability_is_support_ocr_embedding", false)) == null) {
                z2 = false;
            } else {
                z2 = l6.booleanValue();
            }
            booleanRef2.element = z2;
            if (!booleanRef.element || !z2) {
                z3 = false;
            }
        }
        kg8.c("Search.SearchImpl", 3, new d(z3, booleanRef, booleanRef2));
        return z3;
    }
}
