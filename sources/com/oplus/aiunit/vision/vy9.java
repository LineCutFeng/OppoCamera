package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HierarchyBroker.kt */
@SourceDebugExtension({"SMAP\nHierarchyBroker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HierarchyBroker.kt\ncom/oplus/gallery/cobox/ecs/hierarchy/HierarchyBroker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,392:1\n1855#2,2:393\n1855#2,2:395\n1855#2,2:404\n372#3,7:397\n*S KotlinDebug\n*F\n+ 1 HierarchyBroker.kt\ncom/oplus/gallery/cobox/ecs/hierarchy/HierarchyBroker\n*L\n97#1:393,2\n179#1:395,2\n240#1:404,2\n210#1:397,7\n*E\n"})
/* loaded from: classes8.dex */
public final class vy9 {
    public final LinkedHashMap c;

    /* renamed from: a  reason: collision with root package name */
    public final b f11474a = new b(this);
    public final a b = new a(this);
    public final LinkedHashMap d = new LinkedHashMap();

    /* compiled from: HierarchyBroker.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final vy9 f11475a;
        public final w44 b = new w44();

        public a(vy9 vy9) {
            Intrinsics.checkNotNullParameter(vy9, "hierarchy");
            this.f11475a = vy9;
        }

        public final <T extends nn4<?>> Set<T> a(co4<T> co4) {
            Set<T> set;
            Intrinsics.checkNotNullParameter(co4, "type");
            vy9 vy9 = this.f11475a;
            vy9.getClass();
            Intrinsics.checkNotNullParameter(co4, "type");
            synchronized (vy9.d) {
                Object obj = vy9.d.get(co4);
                if (obj instanceof Set) {
                    set = (Set) obj;
                } else {
                    set = null;
                }
                if (set == null) {
                    set = SetsKt.emptySet();
                }
            }
            return set;
        }
    }

    /* compiled from: HierarchyBroker.kt */
    /* loaded from: classes8.dex */
    public static final class b implements qa7 {

        /* renamed from: a  reason: collision with root package name */
        public final vy9 f11476a;
        public final z44 b = new z44();

        public b(vy9 vy9) {
            Intrinsics.checkNotNullParameter(vy9, "hierarchy");
            this.f11476a = vy9;
        }

        @Override // com.oplus.aiunit.vision.qa7
        public final void a(Function2<? super String, ? super ra7, Unit> function2) {
            Intrinsics.checkNotNullParameter(function2, TrackHelper.KEY_ACTION_NAME);
            this.f11476a.c(function2);
        }

        public final void b() {
            vy9 vy9 = this.f11476a;
            vy9.getClass();
            vy9.c(new xy9(vy9));
            vy9.a(vy9.c);
        }

        public final boolean c(String str, Function2<? super va7, ? super ra7, Unit> function2) {
            Intrinsics.checkNotNullParameter(str, "name");
            Intrinsics.checkNotNullParameter(function2, "configScope");
            vy9 vy9 = this.f11476a;
            vy9.getClass();
            Intrinsics.checkNotNullParameter(str, "name");
            x44 x44 = (x44) vy9.c.get(str);
            if (x44 == null) {
                return false;
            }
            Intrinsics.checkNotNullParameter(x44, Downloads.Impl.COLUMN_APP_DATA);
            Intrinsics.checkNotNullParameter(function2, "configScope");
            function2.invoke(new i54(vy9, x44, x44.b), x44);
            return true;
        }

        public final x44 d(String str, String str2, Function2 function2) {
            Intrinsics.checkNotNullParameter(str, "name");
            Intrinsics.checkNotNullParameter(str2, "parent");
            Intrinsics.checkNotNullParameter(function2, "configScope");
            return this.f11476a.b(str, str2, function2);
        }

        public final void e(Function1<? super qb7, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "sceneScope");
            vy9 vy9 = this.f11476a;
            vy9.getClass();
            Intrinsics.checkNotNullParameter(function1, "sceneScope");
            function1.invoke(new j54(vy9));
        }

        @Override // com.oplus.aiunit.vision.qa7
        public final x44 get(String str) {
            Intrinsics.checkNotNullParameter(str, "name");
            vy9 vy9 = this.f11476a;
            vy9.getClass();
            Intrinsics.checkNotNullParameter(str, "name");
            return (x44) vy9.c.get(str);
        }
    }

    /* compiled from: HierarchyBroker.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<nn4<?>, Unit> {
        public static final c INSTANCE = new c();

        public c() {
            super(1);
        }

        public final void invoke(nn4<?> nn4) {
            Intrinsics.checkNotNullParameter(nn4, "it");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(nn4<?> nn4) {
            invoke(nn4);
            return Unit.INSTANCE;
        }
    }

    public vy9() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a(linkedHashMap);
        this.c = linkedHashMap;
    }

    public final void a(LinkedHashMap linkedHashMap) {
        synchronized (linkedHashMap) {
            if (!(!linkedHashMap.isEmpty())) {
                linkedHashMap.put("", new x44(this, new y44("", "")));
                Unit unit = Unit.INSTANCE;
            } else {
                throw new IllegalStateException("Only empty entities can append default root entity");
            }
        }
    }

    public final x44 b(String str, String str2, Function2<? super i54, ? super x44, Unit> function2) {
        x44 x44;
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "parent");
        Intrinsics.checkNotNullParameter(function2, "configScope");
        synchronized (this.c) {
            if (!this.c.containsKey(str)) {
                x44 = new x44(this, new y44(str, str2));
                this.c.put(str, x44);
                x44 x442 = (x44) this.c.get(x44.b.b);
                if (x442 != null) {
                    x442.b.c.add(x44.b.f12396a);
                } else {
                    y44 y44 = x44.b;
                    String str3 = y44.b;
                    String str4 = y44.f12396a;
                    new IllegalArgumentException("The parent('" + str3 + "') of entity('" + str4 + "') not found");
                }
            } else {
                throw new IllegalArgumentException("The name of Entity '" + str + "' is conflicted");
            }
        }
        this.f11474a.b.f12837a.a(new bz9(x44));
        Intrinsics.checkNotNullParameter(x44, Downloads.Impl.COLUMN_APP_DATA);
        Intrinsics.checkNotNullParameter(function2, "configScope");
        function2.invoke(new i54(this, x44, x44.b), x44);
        return x44;
    }

    public final void c(Function2<? super String, ? super x44, Unit> function2) {
        Set<String> set;
        Intrinsics.checkNotNullParameter(function2, TrackHelper.KEY_ACTION_NAME);
        synchronized (this.c) {
            set = CollectionsKt.toSet(this.c.keySet());
        }
        for (String str : set) {
            x44 x44 = (x44) this.c.get(str);
            if (x44 != null) {
                function2.invoke(str, x44);
            }
        }
    }

    public final void d(x44 x44, nn4<?> nn4) {
        Intrinsics.checkNotNullParameter(x44, Downloads.Impl.COLUMN_APP_DATA);
        Intrinsics.checkNotNullParameter(nn4, "component");
        synchronized (this.d) {
            x44.b.d.remove(nn4.a(), nn4);
            Set set = (Set) this.d.get(nn4.a());
            if (set != null) {
                set.remove(nn4);
            }
            c cVar = c.INSTANCE;
            Intrinsics.checkNotNullParameter(cVar, "<set-?>");
            nn4.f7662a = cVar;
            Unit unit = Unit.INSTANCE;
        }
        this.b.b.b.a(new az9(x44, nn4.a()));
    }

    public final void e(x44 x44) {
        Set<co4> set;
        Intrinsics.checkNotNullParameter(x44, Downloads.Impl.COLUMN_APP_DATA);
        synchronized (x44.b.d) {
            set = CollectionsKt.toSet(x44.b.d.keySet());
        }
        for (co4 co4 : set) {
            nn4<?> nn4 = x44.b.d.get(co4);
            if (nn4 != null) {
                d(x44, nn4);
            }
        }
    }

    public final void f(x44 x44) {
        Intrinsics.checkNotNullParameter(x44, Downloads.Impl.COLUMN_APP_DATA);
        synchronized (this.c) {
            if (this.c.containsKey(x44.b.f12396a)) {
                e(x44);
                for (String str : CollectionsKt.toSet(x44.b.c)) {
                    Intrinsics.checkNotNullParameter(str, "name");
                    x44 x442 = (x44) this.c.get(str);
                    if (x442 != null && !Intrinsics.areEqual(x442, x44)) {
                        f(x442);
                    }
                }
                x44 x443 = (x44) this.c.get(x44.b.b);
                if (x443 != null) {
                    x443.b.c.remove(x44.b.f12396a);
                }
                this.c.remove(x44.b.f12396a, x44);
            } else {
                x44 = null;
            }
        }
        if (x44 != null) {
            this.f11474a.b.b.a(new dz9(x44));
        }
    }
}
