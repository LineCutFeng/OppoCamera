package com.oplus.gallery.framework.abilities.caching.xqip;

import com.oplus.aiunit.vision.av2;
import com.oplus.aiunit.vision.g5a;
import com.oplus.aiunit.vision.gam;
import com.oplus.aiunit.vision.irl;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.ra3;
import com.oplus.aiunit.vision.tmc;
import com.oplus.aiunit.vision.ux1;
import com.oplus.aiunit.vision.w65;
import com.oplus.aiunit.vision.yca;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;

/* compiled from: XqipCacheProcessor.kt */
@SourceDebugExtension({"SMAP\nXqipCacheProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XqipCacheProcessor.kt\ncom/oplus/gallery/framework/abilities/caching/xqip/XqipCacheDataLoader\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,825:1\n17#2,6:826\n1855#3,2:832\n*S KotlinDebug\n*F\n+ 1 XqipCacheProcessor.kt\ncom/oplus/gallery/framework/abilities/caching/xqip/XqipCacheDataLoader\n*L\n672#1:826,6\n687#1:832,2\n*E\n"})
/* loaded from: classes9.dex */
public final class XqipCacheDataLoader extends AbsLoadTask<a> {
    public final yca k;
    public int l;
    public final LoadType n;
    public final av2 o;
    public final String r;
    public final String j = "XQIP";
    public final String m = null;
    public final CompletableDeferred<a> p = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
    public int q = -1;

    /* compiled from: XqipCacheProcessor.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/framework/abilities/caching/xqip/XqipCacheDataLoader$LoadType;", "", "(Ljava/lang/String;I)V", "COUNT", "TIMENODE", "MEDIAITEM", "ALL", "NONE", "cachingability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class LoadType extends Enum<LoadType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ LoadType[] $VALUES;
        public static final LoadType COUNT = new LoadType("COUNT", 0);
        public static final LoadType TIMENODE = new LoadType("TIMENODE", 1);
        public static final LoadType MEDIAITEM = new LoadType("MEDIAITEM", 2);
        public static final LoadType ALL = new LoadType("ALL", 3);
        public static final LoadType NONE = new LoadType("NONE", 4);

        private static final /* synthetic */ LoadType[] $values() {
            return new LoadType[]{COUNT, TIMENODE, MEDIAITEM, ALL, NONE};
        }

        static {
            LoadType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private LoadType(String str, int i) {
        }

        public static EnumEntries<LoadType> getEntries() {
            return $ENTRIES;
        }

        public static LoadType valueOf(String str) {
            return (LoadType) Enum.valueOf(LoadType.class, str);
        }

        public static LoadType[] values() {
            return (LoadType[]) $VALUES.clone();
        }
    }

    /* compiled from: XqipCacheProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f14076a;
        public final List<qlc> b;
        public final List<gam> c;

        public a() {
            this(0, null, null, 7);
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f14076a == (aVar = (a) obj).f14076a && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.c.hashCode() + ra3.a(this.b, Integer.hashCode(this.f14076a) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("DataResult(count=");
            sb.append(this.f14076a);
            sb.append(", itemList=");
            sb.append(this.b);
            sb.append(", timeNodeList=");
            return irl.a(sb, this.c, ')');
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.qlc> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(int i, List<? extends qlc> list, List<gam> list2) {
            Intrinsics.checkNotNullParameter(list, "itemList");
            Intrinsics.checkNotNullParameter(list2, "timeNodeList");
            this.f14076a = i;
            this.b = list;
            this.c = list2;
        }

        public /* synthetic */ a(int i, List list, List list2, int i2) {
            this((i2 & 1) != 0 ? -1 : i, (i2 & 2) != 0 ? CollectionsKt.emptyList() : list, (i2 & 4) != 0 ? CollectionsKt.emptyList() : list2);
        }
    }

    /* compiled from: XqipCacheProcessor.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14077a;

        static {
            int[] iArr = new int[LoadType.values().length];
            try {
                iArr[LoadType.COUNT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoadType.TIMENODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoadType.MEDIAITEM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LoadType.ALL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LoadType.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f14077a = iArr;
        }
    }

    /* compiled from: XqipCacheProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ long $loadTimeNodeCost;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j) {
            super(0);
            this.$loadTimeNodeCost = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return tmc.a(new StringBuilder("loadTimeNodes loadTimeNodeCost="), this.$loadTimeNodeCost, " ms.");
        }
    }

    public XqipCacheDataLoader(yca yca, int i, LoadType loadType, av2 av2) {
        Intrinsics.checkNotNullParameter("XQIP", "name");
        Intrinsics.checkNotNullParameter(yca, "taskOwner");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(av2, "cachePrepareOptions");
        this.k = yca;
        this.l = i;
        this.n = loadType;
        this.o = av2;
        this.r = av2.toString();
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final String a() {
        return this.m;
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final String b() {
        return this.r;
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final int d() {
        return this.l;
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final yca e() {
        return this.k;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final void g(a aVar) {
        a aVar2 = aVar;
        super.g(aVar2);
        CompletableDeferred<a> completableDeferred = this.p;
        if (aVar2 != null) {
            completableDeferred.complete(aVar2);
            return;
        }
        kg8.i("XqipCacheDataLoader", e.INSTANCE, 2);
        completableDeferred.complete(new a(0, null, null, 7));
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final String getName() {
        return this.j;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final a h() {
        a aVar;
        List<qlc> list;
        List<qlc> list2;
        kg8.i("XqipCacheDataLoader", new f(this), 2);
        int i = b.f14077a[this.n.ordinal()];
        int i2 = -1;
        av2 av2 = this.o;
        if (i == 1) {
            if (this.q == -1) {
                com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar2 = av2.f2100a.get();
                if (aVar2 != null) {
                    i2 = aVar2.getCount();
                }
                this.q = i2;
            }
            aVar = new a(this.q, null, null, 6);
        } else if (i == 2) {
            aVar = new a(0, null, o(), 3);
        } else if (i == 3) {
            int first = av2.b.getFirst();
            int count = CollectionsKt.count(av2.b);
            com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar3 = av2.f2100a.get();
            if (aVar3 == null || (list = aVar3.getItems(first, count)) == null) {
                list = CollectionsKt.emptyList();
            }
            return new a(0, list, null, 5);
        } else if (i == 4) {
            if (this.q == -1) {
                com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar4 = av2.f2100a.get();
                if (aVar4 != null) {
                    i2 = aVar4.getCount();
                }
                this.q = i2;
            }
            int i3 = this.q;
            int first2 = av2.b.getFirst();
            int count2 = CollectionsKt.count(av2.b);
            com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar5 = av2.f2100a.get();
            if (aVar5 == null || (list2 = aVar5.getItems(first2, count2)) == null) {
                list2 = CollectionsKt.emptyList();
            }
            return new a(i3, list2, o());
        } else if (i == 5) {
            kg8.i("XqipCacheDataLoader", g.INSTANCE, 2);
            return null;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return aVar;
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final void j(int i) {
        this.l = i;
    }

    public final List<gam> o() {
        ux1 ux1;
        int i;
        com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar = this.o.f2100a.get();
        if (aVar instanceof ux1) {
            ux1 = (ux1) aVar;
        } else {
            ux1 = null;
        }
        if (ux1 != null) {
            CollectionsKt.emptyList();
            long currentTimeMillis = System.currentTimeMillis();
            List<gam> h = ux1.h(TimeNodeType.MONTH);
            int i2 = 0;
            for (gam gam : h) {
                int k = w65.k(gam.e);
                g5a.g.K.getClass();
                int i3 = g5a.g.a.c;
                int i4 = k / i3;
                if (w65.k(gam.e) % i3 > 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                int i5 = i4 + i + i2;
                IntRange until = RangesKt.until(i2, i5);
                Intrinsics.checkNotNullParameter(until, "<set-?>");
                gam.f = until;
                i2 = i5;
            }
            kg8.i("XqipCacheDataLoader", new c(System.currentTimeMillis() - currentTimeMillis), 2);
            if (h != null) {
                return h;
            }
        }
        return CollectionsKt.emptyList();
    }
}
