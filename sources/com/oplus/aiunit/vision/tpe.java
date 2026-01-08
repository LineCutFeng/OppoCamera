package com.oplus.aiunit.vision;

import androidx.annotation.MainThread;
import com.oplus.gallery.foundation.archv2.lifecycle.SectionLifecycleDispatcher;
import com.oplus.gallery.foundation.archv2.section.Section;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PageNavigatorImpl.kt */
@SourceDebugExtension({"SMAP\nPageNavigatorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageNavigatorImpl.kt\ncom/oplus/gallery/foundation/archv2/PageNavigatorImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,287:1\n1#2:288\n1855#3,2:289\n1855#3,2:291\n1855#3,2:297\n125#4:293\n152#4,3:294\n*S KotlinDebug\n*F\n+ 1 PageNavigatorImpl.kt\ncom/oplus/gallery/foundation/archv2/PageNavigatorImpl\n*L\n106#1:289,2\n163#1:291,2\n191#1:297,2\n191#1:293\n191#1:294,3\n*E\n"})
/* loaded from: classes9.dex */
public final class tpe {

    /* renamed from: a  reason: collision with root package name */
    public final SectionLifecycleDispatcher f10457a;
    public final Map<Integer, g7a> b;
    public final snj c;
    public final Lazy d = LazyKt.lazy(new wpe(this));
    public final Stack<a> e = new Stack<>();
    public final Object f = new Object();

    /* compiled from: PageNavigatorImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f10458a;
        public final List<doj> b;
        public final int c;

        public a(int i, List<doj> list, int i2) {
            Intrinsics.checkNotNullParameter(list, "sectionSpecs");
            this.f10458a = i;
            this.b = list;
            this.c = i2;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f10458a == (aVar = (a) obj).f10458a && Intrinsics.areEqual(this.b, aVar.b) && this.c == aVar.c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.c) + ra3.a(this.b, Integer.hashCode(this.f10458a) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CompositedPage(strategyID=");
            sb.append(this.f10458a);
            sb.append(", sectionSpecs=");
            sb.append(this.b);
            sb.append(", pageLevel=");
            return kj1.a(sb, this.c, ')');
        }
    }

    /* compiled from: PageNavigatorImpl.kt */
    @SourceDebugExtension({"SMAP\nPageNavigatorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageNavigatorImpl.kt\ncom/oplus/gallery/foundation/archv2/PageNavigatorImpl$PageCompositor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,287:1\n1855#2,2:288\n1855#2,2:290\n*S KotlinDebug\n*F\n+ 1 PageNavigatorImpl.kt\ncom/oplus/gallery/foundation/archv2/PageNavigatorImpl$PageCompositor\n*L\n252#1:288,2\n267#1:290,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final snj f10459a;
        public final SectionLifecycleDispatcher b;

        public b(snj snj, SectionLifecycleDispatcher sectionLifecycleDispatcher) {
            Intrinsics.checkNotNullParameter(snj, "sectionPool");
            Intrinsics.checkNotNullParameter(sectionLifecycleDispatcher, "lifecycleDispatcher");
            this.f10459a = snj;
            this.b = sectionLifecycleDispatcher;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: com.oplus.aiunit.vision.dla<java.lang.Class<? extends com.oplus.gallery.foundation.archv2.section.Section>, com.oplus.gallery.foundation.archv2.section.Section> */
        /* JADX WARN: Multi-variable type inference failed */
        @MainThread
        public final void a(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "page");
            snj snj = this.f10459a;
            if (snj.f) {
                kg8.K("PageNavigatorImpl", "assemble: failed, sectionPool is released.", null);
                return;
            }
            for (doj doj : aVar.b) {
                Section b = snj.b(doj.f3367a);
                this.b.b(b);
                dla<Class<? extends Section>, Section> dla = b.f13955a;
                if (dla != 0) {
                    dla.c(b.getClass(), b);
                }
                b.c0();
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.dla<java.lang.Class<? extends com.oplus.gallery.foundation.archv2.section.Section>, com.oplus.gallery.foundation.archv2.section.Section> */
        /* JADX WARN: Multi-variable type inference failed */
        @MainThread
        public final void b(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "page");
            snj snj = this.f10459a;
            if (snj.f) {
                kg8.K("PageNavigatorImpl", "disassemble: failed, sectionPool is released.", null);
                return;
            }
            for (doj doj : aVar.b) {
                Section b = snj.b(doj.f3367a);
                dla<Class<? extends Section>, Section> dla = b.f13955a;
                if (dla != 0) {
                    dla.b(b.getClass(), b);
                }
                b.d0();
            }
        }
    }

    /* compiled from: PageNavigatorImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $after;
        final /* synthetic */ Section $it;
        final /* synthetic */ tpe this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(tpe tpe, Section section, Function1<? super Boolean, Unit> function1) {
            super(0);
            this.this$0 = tpe;
            this.$it = section;
            this.$after = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.f10457a.g(this.$it);
            if (this.this$0.c.b.isEmpty() && !(!this.this$0.f10457a.b.isEmpty())) {
                this.$after.invoke(Boolean.TRUE);
            }
        }
    }

    public tpe(SectionLifecycleDispatcher sectionLifecycleDispatcher, Map map, snj snj) {
        Intrinsics.checkNotNullParameter(sectionLifecycleDispatcher, "lifecycleDispatcher");
        Intrinsics.checkNotNullParameter(map, "compositeStrategies");
        Intrinsics.checkNotNullParameter(snj, "sectionPool");
        this.f10457a = sectionLifecycleDispatcher;
        this.b = map;
        this.c = snj;
    }

    public final void a() {
        snj snj = this.c;
        if (!snj.f) {
            Collection<Section> values = snj.c.values();
            Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
            Set set = CollectionsKt.toSet(values);
            SectionLifecycleDispatcher sectionLifecycleDispatcher = this.f10457a;
            sectionLifecycleDispatcher.e(set);
            Collection<Section> values2 = snj.b.values();
            Intrinsics.checkNotNullExpressionValue(values2, "<get-values>(...)");
            sectionLifecycleDispatcher.d(CollectionsKt.toSet(values2));
            return;
        }
        kg8.K("PageNavigatorImpl", "dispatchReassembleLifecycle: dispatch failed, sectionPool is released.", null);
    }

    public final b b() {
        return (b) this.d.getValue();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public final a c() {
        boolean z;
        synchronized (this.f) {
            if (this.e.size() <= 0) {
                z = true;
            } else {
                z = false;
            }
        }
        a aVar = null;
        if (!z) {
            synchronized (this.f) {
                try {
                    Result.Companion companion = Result.Companion;
                    Object r3 = Result.m99constructorimpl(this.e.peek());
                    if (!Result.m105isFailureimpl(r3)) {
                        aVar = r3;
                    }
                    aVar = aVar;
                }
            }
        }
        return aVar;
    }

    public final void d(Function1<? super Boolean, Unit> function1) {
        HashMap<Class<? extends Section>, Section> hashMap;
        snj snj = this.c;
        HashMap<Class<? extends Section>, Section> hashMap2 = snj.d;
        ArrayList arrayList = new ArrayList(hashMap2.size());
        for (Map.Entry<Class<? extends Section>, Section> entry : hashMap2.entrySet()) {
            arrayList.add(entry.getValue());
        }
        Iterator it = arrayList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            hashMap = snj.b;
            if (!hasNext) {
                break;
            }
            Section section = (Section) it.next();
            if (section.m()) {
                section.N(new c(this, section, function1));
            } else {
                SectionLifecycleDispatcher sectionLifecycleDispatcher = this.f10457a;
                sectionLifecycleDispatcher.g(section);
                if (hashMap.isEmpty() && !(!sectionLifecycleDispatcher.b.isEmpty())) {
                    function1.invoke(Boolean.TRUE);
                }
            }
        }
        HashMap<Class<? extends Section>, Section> hashMap3 = snj.d;
        for (Map.Entry<Class<? extends Section>, Section> entry2 : hashMap3.entrySet()) {
            snj.g.remove(entry2.getKey());
        }
        hashMap3.clear();
        if (!hashMap.isEmpty()) {
            function1.invoke(Boolean.FALSE);
        }
    }
}
