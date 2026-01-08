package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.k54;
import com.oplus.aiunit.vision.vy9;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Queries.kt */
@SourceDebugExtension({"SMAP\nQueries.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Queries.kt\ncom/oplus/gallery/cobox/ecs/system/query/CoEcsQueries\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,235:1\n1855#2,2:236\n1855#2,2:238\n1855#2,2:240\n1855#2,2:242\n1855#2,2:244\n*S KotlinDebug\n*F\n+ 1 Queries.kt\ncom/oplus/gallery/cobox/ecs/system/query/CoEcsQueries\n*L\n80#1:236,2\n149#1:238,2\n155#1:240,2\n161#1:242,2\n167#1:244,2\n*E\n"})
/* loaded from: classes8.dex */
public final class a54 {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashSet f1791a = new LinkedHashSet();
    public final e b = new e(this);
    public final f c = new f(this);
    public final g d = new g(this);
    public final b e = new b(this);
    public final c f = new c(this);
    public final d g = new d(this);
    public y06 h;

    /* compiled from: Queries.kt */
    /* loaded from: classes8.dex */
    public static final class a implements z9i {

        /* renamed from: a  reason: collision with root package name */
        public final LinkedHashSet f1792a = new LinkedHashSet();
        public final LinkedHashSet b = new LinkedHashSet();
        public final LinkedHashSet c = new LinkedHashSet();

        @Override // com.oplus.aiunit.vision.z9i
        public final a a(co4... co4Arr) {
            Intrinsics.checkNotNullParameter(co4Arr, "types");
            LinkedHashSet linkedHashSet = this.f1792a;
            linkedHashSet.clear();
            CollectionsKt.addAll(linkedHashSet, co4Arr);
            return this;
        }

        @Override // com.oplus.aiunit.vision.z9i
        public final a b(co4... co4Arr) {
            Intrinsics.checkNotNullParameter(co4Arr, "types");
            LinkedHashSet linkedHashSet = this.b;
            linkedHashSet.clear();
            CollectionsKt.addAll(linkedHashSet, co4Arr);
            return this;
        }

        public final a c(co4... co4Arr) {
            Intrinsics.checkNotNullParameter(co4Arr, "types");
            LinkedHashSet linkedHashSet = this.c;
            linkedHashSet.clear();
            CollectionsKt.addAll(linkedHashSet, co4Arr);
            return this;
        }
    }

    /* compiled from: Queries.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function2<ra7, co4<?>, Unit> {
        final /* synthetic */ a54 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(a54 a54) {
            super(2);
            this.this$0 = a54;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(ra7 ra7, co4<?> co4) {
            invoke(ra7, co4);
            return Unit.INSTANCE;
        }

        public final void invoke(ra7 ra7, co4<?> co4) {
            Intrinsics.checkNotNullParameter(ra7, Downloads.Impl.COLUMN_APP_DATA);
            Intrinsics.checkNotNullParameter(co4, "type");
            a54.a(this.this$0, ra7, co4);
        }
    }

    /* compiled from: Queries.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function2<ra7, co4<?>, Unit> {
        final /* synthetic */ a54 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(a54 a54) {
            super(2);
            this.this$0 = a54;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(ra7 ra7, co4<?> co4) {
            invoke(ra7, co4);
            return Unit.INSTANCE;
        }

        public final void invoke(ra7 ra7, co4<?> co4) {
            Intrinsics.checkNotNullParameter(ra7, Downloads.Impl.COLUMN_APP_DATA);
            Intrinsics.checkNotNullParameter(co4, "type");
            a54.a(this.this$0, ra7, co4);
        }
    }

    /* compiled from: Queries.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function2<ra7, co4<?>, Unit> {
        final /* synthetic */ a54 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(a54 a54) {
            super(2);
            this.this$0 = a54;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(ra7 ra7, co4<?> co4) {
            invoke(ra7, co4);
            return Unit.INSTANCE;
        }

        public final void invoke(ra7 ra7, co4<?> co4) {
            Intrinsics.checkNotNullParameter(ra7, Downloads.Impl.COLUMN_APP_DATA);
            Intrinsics.checkNotNullParameter(co4, "type");
            a54.a(this.this$0, ra7, co4);
        }
    }

    /* compiled from: Queries.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function1<ra7, Unit> {
        final /* synthetic */ a54 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(a54 a54) {
            super(1);
            this.this$0 = a54;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ra7 ra7) {
            invoke(ra7);
            return Unit.INSTANCE;
        }

        public final void invoke(ra7 ra7) {
            Intrinsics.checkNotNullParameter(ra7, Downloads.Impl.COLUMN_APP_DATA);
            for (e54 e54 : this.this$0.f1791a) {
                Intrinsics.checkNotNull(ra7, "null cannot be cast to non-null type com.oplus.gallery.cobox.ecs.entity.CoEcsEntity");
                e54.b((x44) ra7);
            }
        }
    }

    /* compiled from: Queries.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function1<ra7, Unit> {
        final /* synthetic */ a54 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(a54 a54) {
            super(1);
            this.this$0 = a54;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ra7 ra7) {
            invoke(ra7);
            return Unit.INSTANCE;
        }

        public final void invoke(ra7 ra7) {
            Intrinsics.checkNotNullParameter(ra7, Downloads.Impl.COLUMN_APP_DATA);
            for (e54 e54 : this.this$0.f1791a) {
                Intrinsics.checkNotNull(ra7, "null cannot be cast to non-null type com.oplus.gallery.cobox.ecs.entity.CoEcsEntity");
                x44 x44 = (x44) ra7;
                e54.getClass();
                Intrinsics.checkNotNullParameter(x44, Downloads.Impl.COLUMN_APP_DATA);
                Function1<? super m9i, Unit> function1 = e54.d;
                if (function1 != null) {
                    LinkedHashSet linkedHashSet = e54.b;
                    if (linkedHashSet.contains(x44) || e54.c.a(x44)) {
                        boolean add = linkedHashSet.add(x44);
                        k54 k54 = e54.e;
                        if (add) {
                            k54.f6155a.invoke((k54.a) linkedHashSet, (LinkedHashSet) x44);
                        } else {
                            k54.c.invoke((k54.d) linkedHashSet, (LinkedHashSet) x44);
                        }
                        function1.invoke(e54);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
    }

    /* compiled from: Queries.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function1<ra7, Unit> {
        final /* synthetic */ a54 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(a54 a54) {
            super(1);
            this.this$0 = a54;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ra7 ra7) {
            invoke(ra7);
            return Unit.INSTANCE;
        }

        public final void invoke(ra7 ra7) {
            Intrinsics.checkNotNullParameter(ra7, Downloads.Impl.COLUMN_APP_DATA);
            for (e54 e54 : this.this$0.f1791a) {
                Intrinsics.checkNotNull(ra7, "null cannot be cast to non-null type com.oplus.gallery.cobox.ecs.entity.CoEcsEntity");
                x44 x44 = (x44) ra7;
                e54.getClass();
                Intrinsics.checkNotNullParameter(x44, Downloads.Impl.COLUMN_APP_DATA);
                Function1<? super m9i, Unit> function1 = e54.d;
                if (function1 != null) {
                    LinkedHashSet linkedHashSet = e54.b;
                    if (linkedHashSet.remove(x44)) {
                        e54.e.b.invoke((k54.c) linkedHashSet, (LinkedHashSet) x44);
                        function1.invoke(e54);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
    }

    public static final void a(a54 a54, ra7 ra7, co4 co4) {
        boolean z;
        for (e54 e54 : a54.f1791a) {
            Intrinsics.checkNotNull(ra7, "null cannot be cast to non-null type com.oplus.gallery.cobox.ecs.entity.CoEcsEntity");
            x44 x44 = (x44) ra7;
            e54.getClass();
            Intrinsics.checkNotNullParameter(x44, Downloads.Impl.COLUMN_APP_DATA);
            Intrinsics.checkNotNullParameter(co4, "type");
            Function1<? super m9i, Unit> function1 = e54.d;
            if (function1 != null) {
                LinkedHashSet linkedHashSet = e54.b;
                boolean contains = linkedHashSet.contains(x44);
                f54 f54 = e54.c;
                if (contains) {
                    boolean a2 = f54.a(x44);
                    k54 k54 = e54.e;
                    boolean z2 = false;
                    boolean z3 = true;
                    if (!a2) {
                        linkedHashSet.remove(x44);
                        k54.b.invoke((k54.c) linkedHashSet, (LinkedHashSet) x44);
                        z = true;
                    } else {
                        z = false;
                    }
                    Intrinsics.checkNotNullParameter(co4, "type");
                    if (!f54.c.contains(co4) && (f54.f3995a.contains(co4) || f54.b.contains(co4))) {
                        z2 = true;
                    }
                    if (z2) {
                        k54.d.invoke((k54.b) x44, (x44) co4);
                    } else {
                        z3 = z;
                    }
                    if (z3) {
                        function1.invoke(e54);
                    }
                } else if (f54.a(x44)) {
                    e54.b(x44);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void b(e54 e54) {
        vy9.b a2;
        Intrinsics.checkNotNullParameter(e54, AIAskManager.KEY_QUERY);
        if (this.h == null) {
            cj.d("CoEcsQueries", null, d54.INSTANCE, 2);
        } else if (this.f1791a.contains(e54)) {
            if (!e54.b.isEmpty()) {
                cj.g("CoEcsQueries", null, b54.INSTANCE);
            }
            y06 y06 = this.h;
            if (y06 != null && (a2 = y06.a()) != null) {
                a2.a(new c54(e54));
            }
        }
    }
}
