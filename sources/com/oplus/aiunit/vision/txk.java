package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.sxk;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WindowStateMachine.kt */
/* loaded from: classes10.dex */
public final class txk {

    /* renamed from: a  reason: collision with root package name */
    public static final txk f10568a = new txk();
    public static final Map<sxk, a<? extends sxk>> b;

    /* compiled from: WindowStateMachine.kt */
    /* loaded from: classes10.dex */
    public static final class a<T> {

        /* renamed from: a  reason: collision with root package name */
        public final List<T> f10569a;
        public final List<T> b;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends T> */
        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends T> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends T> list, List<? extends T> list2) {
            Intrinsics.checkNotNullParameter(list, "upgradeDepends");
            Intrinsics.checkNotNullParameter(list2, "downgradeDepends");
            this.f10569a = list;
            this.b = list2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f10569a, aVar.f10569a) && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f10569a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("DependencyNode(upgradeDepends=");
            sb.append(this.f10569a);
            sb.append(", downgradeDepends=");
            return irl.a(sb, this.b, ')');
        }
    }

    static {
        sxk.c cVar = sxk.c.b;
        List emptyList = CollectionsKt.emptyList();
        sxk.b bVar = sxk.b.b;
        Pair pair = TuplesKt.to(cVar, new a(emptyList, CollectionsKt.listOf(bVar)));
        List emptyList2 = CollectionsKt.emptyList();
        sxk.a aVar = sxk.a.b;
        sxk.f fVar = sxk.f.b;
        Pair pair2 = TuplesKt.to(bVar, new a(emptyList2, CollectionsKt.listOf((Object[]) new sxk[]{aVar, fVar})));
        Pair pair3 = TuplesKt.to(fVar, new a(CollectionsKt.listOf(bVar), CollectionsKt.emptyList()));
        sxk.e eVar = sxk.e.b;
        Pair pair4 = TuplesKt.to(eVar, new a(CollectionsKt.listOf(bVar), CollectionsKt.listOf(aVar)));
        List listOf = CollectionsKt.listOf(eVar);
        sxk.d dVar = sxk.d.b;
        b = MapsKt.mapOf(pair, pair2, pair3, pair4, TuplesKt.to(aVar, new a(listOf, CollectionsKt.listOf(dVar))), TuplesKt.to(dVar, new a(CollectionsKt.listOf(aVar), CollectionsKt.emptyList())));
    }
}
