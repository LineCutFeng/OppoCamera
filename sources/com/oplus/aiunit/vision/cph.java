package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.jt1;
import com.oplus.gallery.business_lib.timeline.diff.ElementAdapter;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PresentationManager.kt */
@SourceDebugExtension({"SMAP\nPresentationManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresentationManager.kt\ncom/oplus/gallery/business_lib/timeline/presentation/PresentationManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,391:1\n1855#2,2:392\n1855#2,2:401\n1855#2,2:403\n215#3:394\n216#3:396\n215#3,2:397\n215#3,2:399\n215#3,2:405\n1#4:395\n*S KotlinDebug\n*F\n+ 1 PresentationManager.kt\ncom/oplus/gallery/business_lib/timeline/presentation/PresentationManager\n*L\n71#1:392,2\n218#1:401,2\n240#1:403,2\n102#1:394\n102#1:396\n109#1:397,2\n116#1:399,2\n262#1:405,2\n*E\n"})
/* loaded from: classes8.dex */
public final class cph implements okl {

    /* renamed from: a  reason: collision with root package name */
    public final TimelineView f2942a;
    public final jt1.a b;
    public jt1<?> d;
    public jt1<?> e;
    public Function2<? super String, ? super String, Unit> f;
    public int i;
    public final LinkedHashMap c = new LinkedHashMap();
    public tna g = new h19();
    public boolean h = true;
    public final a j = new a(this);
    public final ArrayList<ElementAdapter.b> k = new ArrayList<>();

    /* compiled from: PresentationManager.kt */
    @SourceDebugExtension({"SMAP\nPresentationManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresentationManager.kt\ncom/oplus/gallery/business_lib/timeline/presentation/PresentationManager$innerElementAnimationListener$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,391:1\n1855#2,2:392\n1855#2,2:394\n*S KotlinDebug\n*F\n+ 1 PresentationManager.kt\ncom/oplus/gallery/business_lib/timeline/presentation/PresentationManager$innerElementAnimationListener$1\n*L\n286#1:392,2\n292#1:394,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a implements ElementAdapter.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ cph f2943a;

        public a(cph cph) {
            this.f2943a = cph;
        }

        @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter.b
        public final void onFinish() {
            for (ElementAdapter.b bVar : this.f2943a.k) {
                bVar.onFinish();
            }
        }

        @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter.b
        public final void onStart() {
            for (ElementAdapter.b bVar : this.f2943a.k) {
                bVar.onStart();
            }
        }
    }

    /* compiled from: PresentationManager.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<jt1<?>, Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(jt1<?> jt1) {
            invoke(jt1);
            return Unit.INSTANCE;
        }

        public final void invoke(jt1<?> jt1) {
            Intrinsics.checkNotNullParameter(jt1, "it");
            jt1.H(true);
        }
    }

    /* compiled from: PresentationManager.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<jt1<?>, Unit> {
        public static final c INSTANCE = new c();

        public c() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(jt1<?> jt1) {
            invoke(jt1);
            return Unit.INSTANCE;
        }

        public final void invoke(jt1<?> jt1) {
            Intrinsics.checkNotNullParameter(jt1, "it");
            jt1.H(false);
        }
    }

    public cph(TimelineView timelineView, jt1.a aVar) {
        Intrinsics.checkNotNullParameter(timelineView, "timelineView");
        Intrinsics.checkNotNullParameter(aVar, "layoutListener");
        this.f2942a = timelineView;
        this.b = aVar;
        v67 v67 = new v67();
        this.d = v67;
        this.e = v67;
    }

    @Override // com.oplus.aiunit.vision.okl
    public final void a(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "fromType");
        Intrinsics.checkNotNullParameter(str2, "toType");
        c(b.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.okl
    public final void b(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "fromType");
        Intrinsics.checkNotNullParameter(str2, "toType");
        c(c.INSTANCE);
    }

    public final void c(Function1<? super jt1<?>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, TrackHelper.KEY_ACTION_NAME);
        jt1<?> jt1 = this.d;
        Intrinsics.checkNotNullParameter(jt1, "presentation");
        LinkedHashMap linkedHashMap = this.c;
        if (linkedHashMap.containsKey(jt1.i.f4628a)) {
            function1.invoke(this.d);
        }
        if (!Intrinsics.areEqual(this.e, this.d)) {
            jt1<?> jt12 = this.e;
            Intrinsics.checkNotNullParameter(jt12, "presentation");
            if (linkedHashMap.containsKey(jt12.i.f4628a)) {
                function1.invoke(this.e);
            }
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            jt1 jt13 = (jt1) entry.getValue();
            if (!Intrinsics.areEqual(jt13, this.d) && !Intrinsics.areEqual(jt13, this.e)) {
                function1.invoke(jt13);
            }
        }
    }

    public final jt1<?> d(String str) {
        Intrinsics.checkNotNullParameter(str, "type");
        return (jt1) this.c.get(str);
    }

    public final boolean e(ArrayList arrayList) {
        boolean z;
        Intrinsics.checkNotNullParameter(arrayList, "types");
        Iterator it = arrayList.iterator();
        while (true) {
            boolean z2 = true;
            while (it.hasNext()) {
                String str = (String) it.next();
                if (z2) {
                    Intrinsics.checkNotNullParameter(str, "type");
                    jt1<?> d = d(str);
                    if (d == null || d.i().b() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        break;
                    }
                }
                z2 = false;
            }
            return z2;
        }
    }

    public final jt1<?> f(String str) {
        Intrinsics.checkNotNullParameter(str, "type");
        return (jt1) this.c.get(str);
    }

    public final void g() {
        jt1<?> jt1;
        if (((float) Math.abs(this.d.i().A - this.i)) >= ((float) this.f2942a.getHeight()) * 0.5f) {
            for (String str : this.g.b(this.d.i.f4628a)) {
                if (!Intrinsics.areEqual(str, this.d.i.f4628a) && (jt1 = (jt1) this.c.get(str)) != null) {
                    this.g.c(this.d, jt1);
                    jt1.y = false;
                }
            }
            this.i = this.d.i().A;
        }
    }
}
