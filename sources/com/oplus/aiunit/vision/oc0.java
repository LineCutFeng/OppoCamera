package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import android.util.SparseArray;
import com.oplus.aiunit.vision.bf0;
import com.oplus.aiunit.vision.y6j;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import com.oplus.gallery.foundation.database.trigger.operator.task.OperationTaskType;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: AlbumCacheOperationTask.kt */
@SourceDebugExtension({"SMAP\nAlbumCacheOperationTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumCacheOperationTask.kt\ncom/oplus/gallery/foundation/database/trigger/operator/task/AlbumCacheOperationTask\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 SparseArray.kt\nandroidx/core/util/SparseArrayKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 7 Cursor.kt\nandroidx/core/database/CursorKt\n*L\n1#1,616:1\n215#2:617\n216#2:620\n215#2,2:630\n1855#3,2:618\n1855#3,2:632\n1855#3,2:634\n56#4:621\n76#4,4:622\n76#4,4:626\n56#4:636\n76#4,4:637\n1#5:641\n37#6,2:642\n73#7:644\n*S KotlinDebug\n*F\n+ 1 AlbumCacheOperationTask.kt\ncom/oplus/gallery/foundation/database/trigger/operator/task/AlbumCacheOperationTask\n*L\n185#1:617\n185#1:620\n288#1:630,2\n187#1:618,2\n306#1:632,2\n322#1:634,2\n220#1:621\n223#1:622,4\n246#1:626,4\n419#1:636\n425#1:637,4\n494#1:642,2\n546#1:644\n*E\n"})
/* loaded from: classes9.dex */
public final class oc0 implements mga {

    /* renamed from: a  reason: collision with root package name */
    public final Map<OperationType, List<Pair<ContentValues, ContentValues>>> f7977a;
    public final nga b;
    public final Lazy c = LazyKt.lazy(pc0.INSTANCE);

    /* compiled from: AlbumCacheOperationTask.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f7978a;

        static {
            int[] iArr = new int[OperationType.values().length];
            try {
                iArr[OperationType.INSERT_LOCAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OperationType.DELETE_LOCAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OperationType.UPDATE_LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f7978a = iArr;
        }
    }

    /* compiled from: AlbumCacheOperationTask.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function1<OperationType, List<Pair<? extends y6j, ? extends y6j>>> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        public final List<Pair<y6j, y6j>> invoke(OperationType operationType) {
            Intrinsics.checkNotNullParameter(operationType, "it");
            return new ArrayList();
        }
    }

    /* compiled from: AlbumCacheOperationTask.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j) {
            super(0);
            this.$time = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "run: start sync " + this.$time;
        }
    }

    /* compiled from: AlbumCacheOperationTask.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function1<cge, Unit> {
        final /* synthetic */ Ref.ObjectRef<cge> $compatRootAlbum;

        /* compiled from: AlbumCacheOperationTask.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ cge $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(cge cge) {
                super(0);
                this.$it = cge;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "run:query compatAlbum " + this.$it;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Ref.ObjectRef<cge> objectRef) {
            super(1);
            this.$compatRootAlbum = objectRef;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(cge cge) {
            invoke(cge);
            return Unit.INSTANCE;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.aiunit.vision.cge */
        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(cge cge) {
            this.$compatRootAlbum.element = cge;
            kg8.c("AlbumCacheOperationTask", 3, new a(cge));
        }
    }

    /* compiled from: AlbumCacheOperationTask.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ long $exeEndTime;
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j, long j2) {
            super(0);
            this.$time = j;
            this.$exeEndTime = j2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("run: end sync ");
            sb.append(this.$time);
            sb.append(" cost=");
            long j = this.$time;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, " listenerCost=");
            return wr3.a(this.$exeEndTime, sb);
        }
    }

    public oc0(Map map, bf0.q.a aVar) {
        Intrinsics.checkNotNullParameter(map, "contentMap");
        this.f7977a = map;
        this.b = aVar;
        OperationTaskType operationTaskType = OperationTaskType.ALBUM_SET_SYNC;
    }

    public static void a(LinkedHashMap linkedHashMap, Cursor cursor, cge cge) {
        int i;
        Integer num;
        Integer num2 = (Integer) linkedHashMap.get("bucket_id");
        if (num2 != null) {
            i = num2.intValue();
        } else {
            i = -1;
        }
        if (m65.J(Integer.valueOf(i))) {
            if (cursor.isNull(i)) {
                num = null;
            } else {
                num = Integer.valueOf(cursor.getInt(i));
            }
            if (num != null) {
                String u = m65.u((Integer) linkedHashMap.get("bucket_path"), cursor);
                Intrinsics.checkNotNullExpressionValue(u, "getNotNullString(...)");
                dge dge = new dge(m65.B(Integer.valueOf(i), cursor), com.oplus.gallery.standard_lib.file.utils.a.i(u), u, null, 8);
                dge.d(cursor, linkedHashMap);
                cge.a(dge);
                cge.b(dge.f13971a);
            }
        }
    }

    public static void c(StringBuilder sb, ContentValues contentValues, String str) {
        StringBuilder b2 = zm7.b(str, "[bId=");
        b2.append(contentValues.get("bucket_id"));
        b2.append(",cId=");
        b2.append(contentValues.get("cshot_id"));
        b2.append(",mId=");
        b2.append(contentValues.get(GalleryOpenProvider.COLUMN_MEDIA_ID));
        b2.append(",inv=");
        b2.append(contentValues.get("invalid"));
        b2.append(",pend=");
        b2.append(contentValues.get("is_pending"));
        b2.append(",fav=");
        b2.append(contentValues.get("is_favorite"));
        b2.append(",trs=");
        b2.append(contentValues.get("is_trashed"));
        b2.append(",tagF=");
        b2.append(contentValues.get("tagflags"));
        b2.append(FileHighlighter.PARAMS_DIVIDER);
        b2.append(contentValues.getAsString("bucket_path"));
        b2.append(FileHighlighter.PARAMS_DIVIDER);
        b2.append(que.b.a(contentValues.getAsString(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME)));
        b2.append("]; ");
        sb.append(b2.toString());
    }

    public static void d(SparseArray sparseArray) {
        sparseArray.put(pr4.a(), "/.AllPicture");
        sparseArray.put(pr4.i(), "/.EnhanceText");
        sparseArray.put(pr4.k(), "/.Favorites");
        sparseArray.put(pr4.b(), "/.AllVideos");
        sparseArray.put(pr4.h(), "/.AllDolbySet");
        sparseArray.put(pr4.o(), "/.AllOliveSet");
        sparseArray.put(pr4.l(), "/.AllGifSet");
        sparseArray.put(pr4.q(), "/.PortraitBlur");
        sparseArray.put(pr4.r(), "/.AllRawSet");
        sparseArray.put(pr4.g(), "/.AllCShotSet");
        sparseArray.put(pr4.p(), "/.AllPanorama");
        sparseArray.put(pr4.j(), "/.AllFastVideo");
        sparseArray.put(pr4.x(), "/.AllSlowMotion");
        sparseArray.put(pr4.m(), "/.AllLogVideo");
        sparseArray.put(pr4.s(), pr4.w);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: android.util.SparseArray<java.lang.String> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v7, types: [T, java.lang.String] */
    public final void b(SparseArray<String> sparseArray, SparseArray<Map<OperationType, List<Pair<y6j, y6j>>>> sparseArray2, y6j y6j, y6j y6j2, OperationType operationType) {
        Pair pair;
        boolean z;
        if (operationType != OperationType.UPDATE_LOCAL || !Intrinsics.areEqual(y6j, y6j2)) {
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = y6j.b;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = y6j.c;
            if (!m65.I(y6j.l)) {
                pair = new Pair(Integer.valueOf(intRef.element), objectRef.element);
            } else {
                String str = y6j.f12431a;
                String f = dm0.f(str, (String[]) this.c.getValue());
                if (f == null || f.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    kg8.c("AlbumCacheOperationTask", 3, new rc0(operationType, intRef, objectRef));
                    pair = new Pair(Integer.valueOf(intRef.element), objectRef.element);
                } else {
                    if (dm0.k(f)) {
                        objectRef.element = oj5.i.c();
                        intRef.element = com.oplus.gallery.standard_lib.file.utils.a.e(f);
                    } else {
                        String substring = str.substring(f.length() + 1);
                        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                        String str2 = tt7.c;
                        Intrinsics.checkNotNullExpressionValue(str2, "separator");
                        int i = StringsKt__StringsKt.indexOf$default((CharSequence) substring, str2, 0, false, 6, (Object) null);
                        if (i > 0) {
                            String substring2 = substring.substring(0, i);
                            Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                            objectRef.element = com.oplus.gallery.standard_lib.file.utils.a.j(f) + str2 + substring2;
                            intRef.element = com.oplus.gallery.standard_lib.file.utils.a.e(f + str2 + substring2);
                        }
                    }
                    pair = new Pair(Integer.valueOf(intRef.element), objectRef.element);
                }
            }
            int intValue = ((Number) pair.getFirst()).intValue();
            sparseArray.put(intValue, pair.getSecond());
            Map<OperationType, List<Pair<y6j, y6j>>> map = sparseArray2.get(intValue);
            if (map != null) {
                map.computeIfAbsent(operationType, new nc0(b.INSTANCE, 0)).add(new Pair<>(y6j, y6j2));
            } else {
                sparseArray2.put(intValue, MapsKt.mutableMapOf(new Pair(operationType, CollectionsKt.mutableListOf(new Pair(y6j, y6j2)))));
            }
        }
    }

    public final void e(List<Pair<ContentValues, ContentValues>> list, SparseArray<Map<OperationType, List<Pair<y6j, y6j>>>> sparseArray, SparseArray<String> sparseArray2, OperationType operationType) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            b(sparseArray2, sparseArray, y6j.a.a((ContentValues) ((Pair) it.next()).getFirst()), null, operationType);
        }
    }

    /* JADX WARN: Type inference failed for: r8v3, types: [T, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v21, types: [T, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v17, types: [T, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v22, types: [T, java.lang.StringBuilder] */
    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r7v31 com.oplus.aiunit.vision.cge), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char)] */
    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: com.oplus.gallery.foundation.database.trigger.operator.OperationType : 0x0a58: INVOKE  (r6v2 com.oplus.gallery.foundation.database.trigger.operator.OperationType A[REMOVE]) = 
      (r4v10 java.util.Map$Entry<com.oplus.gallery.foundation.database.trigger.operator.OperationType, java.util.List<kotlin.Pair<android.content.ContentValues, android.content.ContentValues>>>)
     type: INTERFACE call: java.util.Map.Entry.getKey():java.lang.Object), (wrap: char : ?: SGET   com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR char)] */
    /* JADX WARNING: Can't wrap try/catch for region: R(60:2|(1:4)|5|(2:6|(3:8|(2:333|(2:332|(1:335)(4:329|12|(6:15|(1:17)|18|(2:20|(2:22|341)(1:340))(4:23|(1:25)(1:26)|27|339)|28|13)|336))(3:328|29|337))(3:331|30|338)|334)(1:330))|31|(1:33)(1:34)|35|(1:37)(7:38|(3:40|(2:42|343)(1:344)|43)|342|44|(1:46)(1:47)|(1:49)(1:50)|51)|52|(1:54)(1:55)|56|(3:58|(6:60|(1:62)(1:63)|(1:67)|68|(4:70|(1:72)|73|346)(1:347)|74)|345)|75|(4:77|(3:78|(2:80|(2:81|(2:83|(2:353|85))(0)))(2:352|89)|87)|(6:91|(1:93)|94|(3:96|(1:98)|99)(1:100)|101|350)(9:102|(1:104)|(1:108)|109|(1:111)(1:112)|113|(1:115)|116|349)|117)|348|118|(4:121|(3:356|123|359)(1:358)|357|119)|355|124|(11:126|(2:129|127)|360|130|(2:133|131)|361|134|(6:136|(4:139|(3:362|141|366)(1:365)|364|137)|363|142|(4:145|(3:367|147|(3:369|149|373)(1:372))(1:371)|370|143)|368)|150|(4:153|(3:377|155|(3:375|157|380)(1:379))(3:376|158|381)|378|151)|374)|159|(36:(1:162)|180|(7:183|(1:185)(5:186|(4:188|(3:192|(1:194)(1:195)|(2:199|(1:202)(4:204|(1:206)(1:207)|(1:209)|210)))|200|(0)(0))(2:211|(1:213))|214|(2:216|389)(1:390)|217)|203|214|(0)(0)|217|181)|388|218|(1:220)(1:221)|(1:223)|224|(3:226|(2:229|227)|391)|230|(3:232|(2:235|233)|392)|236|(3:238|(2:241|239)|393)|242|(3:244|(2:247|245)|394)|248|(3:250|(2:253|251)|395)|254|(1:256)(10:257|(2:260|258)|396|261|326|262|(1:264)(1:265)|266|269|(1:271))|272|324|273|(1:275)|276|277|(3:322|279|(1:281))|283|284|(1:290)|291|296|(1:298)|299|(1:301)|302|(1:404)(6:304|(4:307|(6:310|(1:312)|313|(3:398|315|402)(1:401)|400|308)|399|305)|397|316|(1:318)|(2:320|321)(1:403)))|163|(6:165|(1:169)|170|(4:173|(4:176|(3:383|178|387)(1:386)|385|174)|384|171)|382|179)|180|(1:181)|388|218|(0)(0)|(0)|224|(0)|230|(0)|236|(0)|242|(0)|248|(0)|254|(0)(0)|272|324|273|(0)|276|277|(0)|283|284|(1:286)|290|291|296|(0)|299|(0)|302|(0)(0)) */
    /* JADX WARNING: Code restructure failed: missing block: B:282:0x09c9, code lost:
        if ((!r4.isEmpty()) == false) goto L_0x09d0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:293:0x09f3, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:294:0x09f4, code lost:
        r2 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x02c9, code lost:
        r5 = new kotlin.Pair(r7, null);
        r7 = null;
     */
    /* JADX WARNING: Removed duplicated region for block: B:183:0x06b5  */
    /* JADX WARNING: Removed duplicated region for block: B:202:0x06fa  */
    /* JADX WARNING: Removed duplicated region for block: B:204:0x0703  */
    /* JADX WARNING: Removed duplicated region for block: B:216:0x074c  */
    /* JADX WARNING: Removed duplicated region for block: B:220:0x0770  */
    /* JADX WARNING: Removed duplicated region for block: B:221:0x0772  */
    /* JADX WARNING: Removed duplicated region for block: B:223:0x0775  */
    /* JADX WARNING: Removed duplicated region for block: B:226:0x078c  */
    /* JADX WARNING: Removed duplicated region for block: B:232:0x07cb  */
    /* JADX WARNING: Removed duplicated region for block: B:238:0x0812  */
    /* JADX WARNING: Removed duplicated region for block: B:244:0x0852  */
    /* JADX WARNING: Removed duplicated region for block: B:250:0x088d  */
    /* JADX WARNING: Removed duplicated region for block: B:256:0x08d2  */
    /* JADX WARNING: Removed duplicated region for block: B:257:0x08d6  */
    /* JADX WARNING: Removed duplicated region for block: B:275:0x09af A[Catch: all -> 0x09f3, TryCatch #1 {all -> 0x09f3, blocks: (B:273:0x099f, B:275:0x09af, B:276:0x09b5), top: B:324:0x099f }] */
    /* JADX WARNING: Removed duplicated region for block: B:298:0x0a05  */
    /* JADX WARNING: Removed duplicated region for block: B:301:0x0a20  */
    /* JADX WARNING: Removed duplicated region for block: B:304:0x0a35  */
    /* JADX WARNING: Removed duplicated region for block: B:322:0x09bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:390:0x075c A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:404:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
        // Method dump skipped, instructions count: 2794
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.oc0.run():void");
    }
}
