package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.n8h;
import com.oplus.gallery.business_lib.model.data.filter.DataFilterType$DataFilterProperty;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ExtOrderIdsPictureAlbum.kt */
@SourceDebugExtension({"SMAP\nExtOrderIdsPictureAlbum.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtOrderIdsPictureAlbum.kt\ncom/oplus/gallery/business_lib/model/data/picture/set/ExtOrderIdsPictureAlbum\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,359:1\n1855#2,2:360\n1603#2,9:369\n1855#2:378\n1856#2:380\n1612#2:381\n1855#2:382\n1856#2:384\n1194#2,2:385\n1222#2,4:387\n1603#2,9:391\n1855#2:400\n1856#2:402\n1612#2:403\n1194#2,2:404\n1222#2,4:406\n1855#2:410\n1856#2:412\n1603#2,9:413\n1855#2:422\n1856#2:424\n1612#2:425\n526#3:362\n511#3,6:363\n1#4:379\n1#4:383\n1#4:401\n1#4:411\n1#4:423\n37#5,2:426\n*S KotlinDebug\n*F\n+ 1 ExtOrderIdsPictureAlbum.kt\ncom/oplus/gallery/business_lib/model/data/picture/set/ExtOrderIdsPictureAlbum\n*L\n83#1:360,2\n139#1:369,9\n139#1:378\n139#1:380\n139#1:381\n143#1:382\n143#1:384\n262#1:385,2\n262#1:387,4\n264#1:391,9\n264#1:400\n264#1:402\n264#1:403\n281#1:404,2\n281#1:406,4\n282#1:410\n282#1:412\n288#1:413,9\n288#1:422\n288#1:424\n288#1:425\n94#1:362\n94#1:363,6\n139#1:379\n264#1:401\n288#1:423\n288#1:426,2\n*E\n"})
/* loaded from: classes8.dex */
public class nl7 extends n8h {
    public static final /* synthetic */ int C = 0;
    public final ArrayList A = new ArrayList();
    public final ConcurrentHashMap<Long, Long> B = new ConcurrentHashMap<>();

    /* compiled from: ExtOrderIdsPictureAlbum.kt */
    @SourceDebugExtension({"SMAP\nExtOrderIdsPictureAlbum.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtOrderIdsPictureAlbum.kt\ncom/oplus/gallery/business_lib/model/data/picture/set/ExtOrderIdsPictureAlbum$collectLocalAndMediaIdMapIfNeed$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,359:1\n1#2:360\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends mz1<Long> {
        public final /* synthetic */ nl7 d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<Long> list, nl7 nl7) {
            super(list, 1000);
            this.d = nl7;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<java.lang.Long>] */
        @Override // com.oplus.aiunit.vision.mz1
        public final List<Long> b(List<? extends Long> list) {
            Intrinsics.checkNotNullParameter(list, "items");
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = olc.f8104a;
            aVar.g = m65.E(GalleryOpenProvider.COLUMN_MEDIA_ID, list);
            aVar.m = new olc();
            Map<? extends Long, ? extends Long> map = (Map) aVar.b().a();
            if (map != null) {
                this.d.B.putAll(map);
            }
            return CollectionsKt.emptyList();
        }
    }

    /* compiled from: ExtOrderIdsPictureAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ List<Long> $needQueryMediaIdList;
        final /* synthetic */ long $startTime;
        final /* synthetic */ nl7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(nl7 nl7, List<Long> list, long j) {
            super(0);
            this.this$0 = nl7;
            this.$needQueryMediaIdList = list;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[collectLocalAndMediaIdMapIfNeed] size = ");
            sb.append(this.this$0.B.size());
            sb.append(", need query size = ");
            sb.append(this.$needQueryMediaIdList.size());
            sb.append(" costTime = ");
            return gg8.a(System.currentTimeMillis(), this.$startTime, sb);
        }
    }

    /* compiled from: ExtOrderIdsPictureAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $hint;
        final /* synthetic */ fue $path;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(fue fue, int i) {
            super(0);
            this.$path = fue;
            this.$hint = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getIndexOfItem] return, localId<0, path = " + this.$path + ", hint = " + this.$hint;
        }
    }

    /* compiled from: ExtOrderIdsPictureAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $hint;
        final /* synthetic */ int $index;
        final /* synthetic */ fue $path;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i, long j, fue fue, int i2) {
            super(0);
            this.$index = i;
            this.$startTime = j;
            this.$path = fue;
            this.$hint = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[getIndexOfItem] index = ");
            sb.append(this.$index);
            sb.append(", costTime = ");
            mu7.b(System.currentTimeMillis(), this.$startTime, sb, ", path = ");
            sb.append(this.$path);
            sb.append(", hint = ");
            sb.append(this.$hint);
            return sb.toString();
        }
    }

    /* compiled from: ExtOrderIdsPictureAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ int $count;
        final /* synthetic */ List<qlc> $itemList;
        final /* synthetic */ List<Long> $pageLocalIdList;
        final /* synthetic */ int $start;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(List<qlc> list, int i, int i2, List<Long> list2, long j) {
            super(0);
            this.$itemList = list;
            this.$start = i;
            this.$count = i2;
            this.$pageLocalIdList = list2;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[getSubMediaItem] itemList = ");
            nd5.a(this.$itemList, sb, ", start = ");
            sb.append(this.$start);
            sb.append(", count = ");
            sb.append(this.$count);
            sb.append(", inputList = ");
            List<Long> list = this.$pageLocalIdList;
            sb.append(list != null ? Integer.valueOf(list.size()) : null);
            sb.append(" costTime = ");
            return gg8.a(System.currentTimeMillis(), this.$startTime, sb);
        }
    }

    /* compiled from: ExtOrderIdsPictureAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ int $count;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i, long j) {
            super(0);
            this.$count = i;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[querySubMediaItemCount] count = ");
            sb.append(this.$count);
            sb.append(" costTime = ");
            return gg8.a(System.currentTimeMillis(), this.$startTime, sb);
        }
    }

    /* compiled from: ExtOrderIdsPictureAlbum.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.model.data.picture.set.ExtOrderIdsPictureAlbum$setInputEntry$2", f = "ExtOrderIdsPictureAlbum.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ nl7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(nl7 nl7, Continuation<? super h> continuation) {
            super(2, continuation);
            this.this$0 = nl7;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                nl7 nl7 = this.this$0;
                int i = nl7.C;
                nl7.I0();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nl7(Context context, fue fue) {
        super(context, fue);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fue, "path");
    }

    public static List L0(int i, int i2, List list) {
        boolean z;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z || i < 0 || i2 <= 0) {
            return null;
        }
        return list.subList(i, RangesKt.coerceAtMost(i2 + i, list.size()));
    }

    public static ArrayList M0(List list, List list2) {
        boolean z = false;
        if (!list.isEmpty()) {
            List list3 = list2;
            if (list3 == null || list3.isEmpty()) {
                z = true;
            }
            if (!z) {
                ArrayList arrayList = new ArrayList();
                List list4 = list;
                LinkedHashMap linkedHashMap = new LinkedHashMap(z53.a(list4, 16));
                for (Object obj : list4) {
                    linkedHashMap.put(Long.valueOf((long) ((qlc) obj).z()), obj);
                }
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    qlc qlc = (qlc) linkedHashMap.get(Long.valueOf(((Number) it.next()).longValue()));
                    if (qlc != null) {
                        arrayList.add(qlc);
                    }
                }
                return arrayList;
            }
        }
        return new ArrayList();
    }

    @Override // com.oplus.aiunit.vision.n8h, com.oplus.aiunit.vision.wmc
    public final Uri[] F(int i, int i2) {
        List list;
        a K0 = K0();
        if (K0 != null) {
            list = CollectionsKt.toMutableList((Collection) new ArrayList(K0.f7640a));
        } else {
            list = null;
        }
        List<Number> L0 = L0(i, i2, list);
        if (L0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Number number : L0) {
            Uri contentUri = MediaStore.Files.getContentUri("external", number.longValue());
            if (contentUri != null) {
                arrayList.add(contentUri);
            }
        }
        return (Uri[]) arrayList.toArray(new Uri[0]);
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<fue> I(int i, int i2) {
        Boolean bool;
        List<Number> L0 = L0(i, i2, J0());
        String E = m65.E("_id", L0);
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{"_id", "media_type"};
        aVar.g = E;
        aVar.m = new w51();
        List list = (List) qci.a(aVar);
        Intrinsics.checkNotNull(list);
        List list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(z53.a(list2, 16));
        for (Object obj : list2) {
            String str = ((fue) obj).b;
            Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
            linkedHashMap.put(Long.valueOf(Long.parseLong(str)), obj);
        }
        ArrayList arrayList = new ArrayList();
        if (L0 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Number number : L0) {
                fue fue = (fue) linkedHashMap.get(Long.valueOf(number.longValue()));
                if (fue != null) {
                    bool = Boolean.valueOf(arrayList.add(fue));
                } else {
                    bool = null;
                }
                if (bool != null) {
                    arrayList2.add(bool);
                }
            }
        }
        return arrayList;
    }

    public final void I0() {
        boolean z;
        synchronized (this.B) {
            ConcurrentHashMap<Long, Long> concurrentHashMap = this.B;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<Long, Long> entry : concurrentHashMap.entrySet()) {
                if (entry.getValue().longValue() == -1) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            List list = CollectionsKt.toList(linkedHashMap.keySet());
            if (!list.isEmpty()) {
                long currentTimeMillis = System.currentTimeMillis();
                new b(list, this).a();
                kg8.c("ExtOrderIdsPictureAlbum", 3, new c(this, list, currentTimeMillis));
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final ArrayList J0() {
        ArrayList arrayList;
        synchronized (this.A) {
            arrayList = new ArrayList(this.A);
        }
        return arrayList;
    }

    public final a K0() {
        n8h.a aVar = this.y;
        if (aVar instanceof a) {
            return (a) aVar;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.n8h, com.oplus.aiunit.vision.wmc
    public final List<qlc> M(int i, int i2) {
        String[] strArr;
        boolean z;
        ArrayList arrayList;
        s6o.b();
        long currentTimeMillis = System.currentTimeMillis();
        List L0 = L0(i, i2, CollectionsKt.toMutableList((Collection) J0()));
        String E = m65.E("_id", L0);
        Map<DataFilterType$DataFilterProperty, Set<Integer>> j0 = j0();
        Intrinsics.checkNotNullExpressionValue(j0, "getAllFilters(...)");
        String a2 = eu4.a((HashMap) j0);
        ebi.a aVar = new ebi.a();
        boolean z2 = false;
        aVar.f6623a = 0;
        aVar.b = 0;
        a K0 = K0();
        if (K0 != null) {
            strArr = K0.getProjection();
        } else {
            strArr = null;
        }
        aVar.f = strArr;
        if (a2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            E = R();
        }
        aVar.g = m65.b(E, a2);
        aVar.m = new wlc();
        List list = (List) qci.a(aVar);
        if (list != null) {
            if (a2.length() == 0) {
                z2 = true;
            }
            if (z2) {
                arrayList = M0(list, L0);
            } else {
                arrayList = M0(list, J0());
            }
        } else {
            arrayList = new ArrayList();
        }
        kg8.c("ExtOrderIdsPictureAlbum", 3, new f(arrayList, i, i2, L0, currentTimeMillis));
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.n8h, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "ExtOrderIdsPictureAlbum";
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public String R() {
        return m65.E("_id", J0());
    }

    @Override // com.oplus.aiunit.vision.n8h, com.oplus.aiunit.vision.wmc
    public final void d0(kda kda) {
        this.y = (n8h.a) kda;
        a K0 = K0();
        if (K0 != null) {
            Iterator it = new ArrayList(K0.f7640a).iterator();
            while (it.hasNext()) {
                this.B.put(Long.valueOf(((Number) it.next()).longValue()), -1L);
            }
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO().plus(new CoroutineName("collectLocalId")), null, new h(this, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return super.h() & -18014398509481985L;
    }

    @Override // com.oplus.aiunit.vision.n8h, com.oplus.aiunit.vision.wmc
    public final int x(fue fue, int i) {
        Integer num;
        Intrinsics.checkNotNullParameter(fue, "path");
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.Companion;
            String str = fue.b;
            Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
            num = Result.m99constructorimpl(Integer.valueOf(Integer.parseInt(str)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(num);
        if (r1 != null) {
            kg8.l("ExtOrderIdsPictureAlbum", 3, "[getIndexOfItem] parse id fail, path = " + fue + ", error = ", r1);
        }
        if (Result.m105isFailureimpl(num)) {
            num = -1;
        }
        long intValue = (long) ((Number) num).intValue();
        if (intValue <= 0) {
            kg8.c("ExtOrderIdsPictureAlbum", 3, new d(fue, i));
            return -1;
        }
        int indexOf = J0().indexOf(Long.valueOf(intValue));
        kg8.c("ExtOrderIdsPictureAlbum", 3, new e(indexOf, currentTimeMillis, fue, i));
        return indexOf;
    }

    @Override // com.oplus.aiunit.vision.shc
    public final void x0() {
        long currentTimeMillis = System.currentTimeMillis();
        I0();
        Collection<Long> values = this.B.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Long l : values) {
            if (l != null) {
                arrayList.add(l);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        new ol7(arrayList, linkedHashSet).a();
        ArrayList arrayList2 = new ArrayList();
        a K0 = K0();
        if (K0 != null) {
            Iterator it = new ArrayList(K0.f7640a).iterator();
            while (it.hasNext()) {
                Long l2 = this.B.get(Long.valueOf(((Number) it.next()).longValue()));
                if (l2 == null || l2.longValue() != -1) {
                    if (CollectionsKt.contains(linkedHashSet, l2) && l2 != null) {
                        arrayList2.add(Long.valueOf(l2.longValue()));
                    }
                }
            }
        }
        synchronized (this.A) {
            this.A.clear();
            this.A.addAll(arrayList2);
        }
        kg8.c("ExtOrderIdsPictureAlbum", 3, new pl7(linkedHashSet, this, currentTimeMillis));
    }

    @Override // com.oplus.aiunit.vision.n8h, com.oplus.aiunit.vision.shc
    public Integer y0() {
        long currentTimeMillis = System.currentTimeMillis();
        int size = J0().size();
        kg8.c("ExtOrderIdsPictureAlbum", 3, new g(size, currentTimeMillis));
        return Integer.valueOf(size);
    }

    /* compiled from: ExtOrderIdsPictureAlbum.kt */
    @SourceDebugExtension({"SMAP\nExtOrderIdsPictureAlbum.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtOrderIdsPictureAlbum.kt\ncom/oplus/gallery/business_lib/model/data/picture/set/ExtOrderIdsPictureAlbum$OrderIdsPictureInputEntry\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,359:1\n1603#2,9:360\n1855#2:369\n1856#2:371\n1612#2:372\n1#3:370\n*S KotlinDebug\n*F\n+ 1 ExtOrderIdsPictureAlbum.kt\ncom/oplus/gallery/business_lib/model/data/picture/set/ExtOrderIdsPictureAlbum$OrderIdsPictureInputEntry\n*L\n319#1:360,9\n319#1:369\n319#1:371\n319#1:372\n319#1:370\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a implements n8h.a {

        /* renamed from: a  reason: collision with root package name */
        public final List<Long> f7640a;

        public a(List<Long> list) {
            Intrinsics.checkNotNullParameter(list, "inputMediaIdList");
            this.f7640a = list;
        }

        @Override // com.oplus.aiunit.vision.n8h.a
        public final String a() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final int d() {
            return 3;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String e() {
            return "";
        }

        @Override // com.oplus.aiunit.vision.kda
        public final kda f(kda kda) {
            return new a(new ArrayList(this.f7640a));
        }

        @Override // com.oplus.aiunit.vision.n8h.a
        public final String g() {
            return "";
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String getOrder() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String[] getProjection() {
            String[] h0 = qwb.h0();
            Intrinsics.checkNotNullExpressionValue(h0, "getProjection(...)");
            return h0;
        }

        public a(String str) {
            Intrinsics.checkNotNullParameter(str, "inputMediaIdString");
            ArrayList arrayList = new ArrayList();
            for (String str2 : StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, (Object) null)) {
                Long longOrNull = StringsKt.toLongOrNull(StringsKt.trim((CharSequence) str2).toString());
                if (longOrNull != null) {
                    arrayList.add(longOrNull);
                }
            }
            this.f7640a = CollectionsKt.toMutableList((Collection) arrayList);
        }

        @Override // com.oplus.aiunit.vision.kda
        public final void b(String str) {
        }
    }
}
