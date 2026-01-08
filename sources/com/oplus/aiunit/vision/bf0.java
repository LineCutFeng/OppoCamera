package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Looper;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.aiunit.vision.tfj;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.foundation.database.album.AlbumSetSyncUtilKt$loadCShotAlbumMap$1$1$2;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import com.oplus.gallery.foundation.database.trigger.operator.entry.CShotAlbum;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.LongRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.Job;

/* compiled from: AlbumDataOperationProcessor.kt */
@SourceDebugExtension({"SMAP\nAlbumDataOperationProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumDataOperationProcessor.kt\ncom/oplus/gallery/foundation/database/trigger/operator/AlbumDataOperationProcessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,784:1\n1#2:785\n215#3:786\n216#3:789\n1855#4,2:787\n*S KotlinDebug\n*F\n+ 1 AlbumDataOperationProcessor.kt\ncom/oplus/gallery/foundation/database/trigger/operator/AlbumDataOperationProcessor\n*L\n755#1:786\n755#1:789\n756#1:787,2\n*E\n"})
/* loaded from: classes9.dex */
public final class bf0 extends ksd implements aoa {
    public static final /* synthetic */ int x = 0;
    public boolean p;
    public int t;
    public Long u;
    public Long v;
    public int w;
    public final String m = "AlbumDataOperationProcessor";
    public final Lazy n = LazyKt.lazy(p.INSTANCE);
    public final Lazy o = LazyKt.lazy(e.INSTANCE);
    public final Object q = new Object();
    public final Lazy r = LazyKt.lazy(new q(this));
    public final Lazy s = LazyKt.lazy(b.INSTANCE);

    /* compiled from: AlbumDataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2336a;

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
            f2336a = iArr;
        }
    }

    /* compiled from: AlbumDataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Map<OperationType, List<Pair<? extends ContentValues, ? extends ContentValues>>>> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        /* Return type fixed from 'java.util.Map<com.oplus.gallery.foundation.database.trigger.operator.OperationType, java.util.List<kotlin.Pair<android.content.ContentValues, android.content.ContentValues>>>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Map<OperationType, List<Pair<? extends ContentValues, ? extends ContentValues>>> invoke() {
            return new LinkedHashMap();
        }
    }

    /* compiled from: AlbumDataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ CShotAlbum $existedAlbum;
        final /* synthetic */ bf0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(bf0 bf0, CShotAlbum cShotAlbum) {
            super(0);
            this.this$0 = bf0;
            this.$existedAlbum = cShotAlbum;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "calculateAlbumCountWhenValidChanged: valid to invalid " + bf0.l(this.this$0, this.$existedAlbum);
        }
    }

    /* compiled from: AlbumDataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ ContentValues $content;
        final /* synthetic */ String $relativePath;
        final /* synthetic */ long $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j, String str, ContentValues contentValues) {
            super(0);
            this.$this_apply = j;
            this.$relativePath = str;
            this.$content = contentValues;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkAndFillCShotId:make cshot id " + this.$this_apply + "->" + this.$relativePath + que.b.a(this.$content.getAsString(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME));
        }
    }

    /* compiled from: AlbumDataOperationProcessor.kt */
    @SourceDebugExtension({"SMAP\nAlbumDataOperationProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumDataOperationProcessor.kt\ncom/oplus/gallery/foundation/database/trigger/operator/AlbumDataOperationProcessor$existCShotMap$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,784:1\n1#2:785\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Map<Integer, CShotAlbum>> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Map<Integer, CShotAlbum> invoke() {
            Map map;
            Object obj;
            String g;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Lazy lazy = dm0.f3326a;
            try {
                Result.Companion companion = Result.Companion;
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                g = r8j.g(context, "CShotCacheSPName", "cshotCache", null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (g != null) {
                kg8.c("AlbumSetSyncUtil", 5, new fm0(g));
                map = (Map) ydb.b(g, new AlbumSetSyncUtilKt$loadCShotAlbumMap$1$1$2());
                if (map == null) {
                    map = Collections.emptyMap();
                    Intrinsics.checkNotNullExpressionValue(map, "emptyMap(...)");
                } else {
                    Intrinsics.checkNotNull(map);
                }
                linkedHashMap.putAll(map);
                return linkedHashMap;
            }
            obj = Result.m99constructorimpl(null);
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                kg8.m("AlbumSetSyncUtil", 3, r2, gm0.INSTANCE);
            }
            map = Collections.emptyMap();
            Intrinsics.checkNotNullExpressionValue(map, "emptyMap(...)");
            linkedHashMap.putAll(map);
            return linkedHashMap;
        }
    }

    /* compiled from: AlbumDataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function1<OperationType, List<Pair<? extends ContentValues, ? extends ContentValues>>> {
        public static final f INSTANCE = new f();

        public f() {
            super(1);
        }

        public final List<Pair<ContentValues, ContentValues>> invoke(OperationType operationType) {
            Intrinsics.checkNotNullParameter(operationType, "it");
            return new ArrayList();
        }
    }

    /* compiled from: AlbumDataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function1<OperationType, List<Pair<? extends ContentValues, ? extends ContentValues>>> {
        public static final g INSTANCE = new g();

        public g() {
            super(1);
        }

        public final List<Pair<ContentValues, ContentValues>> invoke(OperationType operationType) {
            Intrinsics.checkNotNullParameter(operationType, "it");
            return new ArrayList();
        }
    }

    /* compiled from: AlbumDataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ CShotAlbum $album;
        final /* synthetic */ bf0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(bf0 bf0, CShotAlbum cShotAlbum) {
            super(0);
            this.this$0 = bf0;
            this.$album = cShotAlbum;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "interceptBatchData: dissolve CShot " + bf0.l(this.this$0, this.$album);
        }
    }

    /* compiled from: AlbumDataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ Pair<ContentValues, ContentValues> $contentPair;
        final /* synthetic */ bf0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(bf0 bf0, Pair<ContentValues, ContentValues> pair) {
            super(0);
            this.this$0 = bf0;
            this.$contentPair = pair;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("interceptBatchData:drop ");
            bf0 bf0 = this.this$0;
            int i = bf0.x;
            bf0.getClass();
            sb.append(bf0.p(this.$contentPair.getFirst(), EventType.CityFenceExtra.BUNDLE_KEY_NEW));
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            this.this$0.getClass();
            sb.append(bf0.p(this.$contentPair.getFirst(), EventType.CityFenceExtra.BUNDLE_KEY_OLD));
            return sb.toString();
        }
    }

    /* compiled from: AlbumDataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ ContentValues $rowNewContent;
        final /* synthetic */ ContentValues $rowOldContent;
        final /* synthetic */ bf0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(bf0 bf0, ContentValues contentValues, ContentValues contentValues2) {
            super(0);
            this.this$0 = bf0;
            this.$rowNewContent = contentValues;
            this.$rowOldContent = contentValues2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("interceptCShotIfNeed:split update ");
            bf0 bf0 = this.this$0;
            ContentValues contentValues = this.$rowNewContent;
            int i = bf0.x;
            bf0.getClass();
            sb.append(bf0.p(contentValues, EventType.CityFenceExtra.BUNDLE_KEY_NEW));
            sb.append(",\n ");
            bf0 bf02 = this.this$0;
            ContentValues contentValues2 = this.$rowOldContent;
            bf02.getClass();
            sb.append(bf0.p(contentValues2, EventType.CityFenceExtra.BUNDLE_KEY_OLD));
            return sb.toString();
        }
    }

    /* compiled from: AlbumDataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ Pair<ContentValues, ContentValues> $newRowPair;
        final /* synthetic */ OperationType $operationType;
        final /* synthetic */ bf0 $this_run;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(bf0 bf0, Pair<ContentValues, ContentValues> pair, OperationType operationType) {
            super(0);
            this.$this_run = bf0;
            this.$newRowPair = pair;
            this.$operationType = operationType;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("interceptCShotIfNeed: addCShot  ");
            bf0 bf0 = this.$this_run;
            String obj = this.$operationType.toString();
            int i = bf0.x;
            bf0.getClass();
            sb.append(bf0.p(this.$newRowPair.getFirst(), obj));
            return sb.toString();
        }
    }

    /* compiled from: AlbumDataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ bf0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(bf0 bf0) {
            super(0);
            this.this$0 = bf0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onBatchEnd:dropCount=" + this.this$0.w + " maxT=" + this.this$0.u;
        }
    }

    /* compiled from: AlbumDataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function1<OperationType, List<Pair<? extends ContentValues, ? extends ContentValues>>> {
        public static final m INSTANCE = new m();

        public m() {
            super(1);
        }

        public final List<Pair<ContentValues, ContentValues>> invoke(OperationType operationType) {
            Intrinsics.checkNotNullParameter(operationType, "it");
            return new ArrayList();
        }
    }

    /* compiled from: AlbumDataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ Bundle $arguments;
        final /* synthetic */ int $event;
        final /* synthetic */ Long $lastValidMinGenTime;
        final /* synthetic */ Long $lastValidMinQueryTime;
        final /* synthetic */ bf0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(int i, Long l, bf0 bf0, Long l2, Bundle bundle) {
            super(0);
            this.$event = i;
            this.$lastValidMinGenTime = l;
            this.this$0 = bf0;
            this.$lastValidMinQueryTime = l2;
            this.$arguments = bundle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "receiveEvent:" + this.$event + " time:" + this.$lastValidMinGenTime + "->" + this.this$0.v + FileHighlighter.PARAMS_DIVIDER + this.$lastValidMinQueryTime + "->" + this.this$0.u + FileHighlighter.PARAMS_DIVIDER + this.$arguments;
        }
    }

    /* compiled from: AlbumDataOperationProcessor.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.database.trigger.operator.AlbumDataOperationProcessor$saveCShotAlbumMapAsync$1", f = "AlbumDataOperationProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class o extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<Integer, CShotAlbum> $cloneCShotMap;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(Map<Integer, CShotAlbum> map, Continuation<? super o> continuation) {
            super(2, continuation);
            this.$cloneCShotMap = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new o(this.$cloneCShotMap, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                dm0.p(this.$cloneCShotMap);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((o) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AlbumDataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function0<ud0<oc0>> {
        public static final p INSTANCE = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ud0<oc0> invoke() {
            return new ud0<>();
        }
    }

    /* compiled from: AlbumDataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<a> {
        final /* synthetic */ bf0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(bf0 bf0) {
            super(0);
            this.this$0 = bf0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }

        /* compiled from: AlbumDataOperationProcessor.kt */
        /* loaded from: classes9.dex */
        public static final class a implements nga {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ bf0 f2337a;

            public a(bf0 bf0) {
                this.f2337a = bf0;
            }

            @Override // com.oplus.aiunit.vision.nga
            public final void a() {
                if (this.f2337a.d().isEmpty()) {
                    bf0 bf0 = this.f2337a;
                    synchronized (bf0.q) {
                        bf0.p = false;
                        dm0.o(false);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }

            @Override // com.oplus.aiunit.vision.nga
            public final void onStart() {
            }
        }
    }

    /* compiled from: AlbumDataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class r extends Lambda implements Function0<String> {
        public static final r INSTANCE = new r();

        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateExistedContentIfNeed: address same return";
        }
    }

    /* compiled from: AlbumDataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class s extends Lambda implements Function0<String> {
        public static final s INSTANCE = new s();

        public s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateExistedContentIfNeed: null:first add";
        }
    }

    public bf0() {
        super("AlbumDataOperationProcessor");
    }

    public static final String l(bf0 bf0, CShotAlbum cShotAlbum) {
        ContentValues contentValues;
        bf0.getClass();
        StringBuilder sb = new StringBuilder("A[");
        sb.append(cShotAlbum.getOperationType());
        sb.append(",count=");
        sb.append(cShotAlbum.getTotalCount());
        sb.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
        sb.append(cShotAlbum.getUpdateCount());
        sb.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
        sb.append(cShotAlbum.getLocalCount());
        sb.append(", ");
        sb.append(cShotAlbum.getCShotId());
        sb.append("->");
        sb.append(cShotAlbum.getBucketId());
        sb.append(",\n");
        Pair<ContentValues, ContentValues> rowContent = cShotAlbum.getRowContent();
        ContentValues contentValues2 = null;
        if (rowContent != null) {
            contentValues = rowContent.getFirst();
        } else {
            contentValues = null;
        }
        sb.append(p(contentValues, EventType.CityFenceExtra.BUNDLE_KEY_NEW));
        sb.append('\n');
        Pair<ContentValues, ContentValues> rowContent2 = cShotAlbum.getRowContent();
        if (rowContent2 != null) {
            contentValues2 = rowContent2.getSecond();
        }
        sb.append(p(contentValues2, EventType.CityFenceExtra.BUNDLE_KEY_OLD));
        sb.append(']');
        return sb.toString();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004b, code lost:
        if (r2 == null) goto L_0x004d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Long n(android.content.ContentValues r7) {
        /*
            r0 = 0
            if (r7 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.lang.String r1 = "cshot_id"
            java.lang.Long r2 = r7.getAsLong(r1)
            if (r2 == 0) goto L_0x0017
            long r3 = r2.longValue()
            boolean r3 = com.oplus.aiunit.vision.m65.I(r3)
            if (r3 == 0) goto L_0x0017
            return r2
        L_0x0017:
            java.lang.String r2 = "bucket_path"
            java.lang.String r2 = r7.getAsString(r2)
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x004d
            int r5 = r2.length()
            if (r5 <= r4) goto L_0x0029
            r5 = r4
            goto L_0x002a
        L_0x0029:
            r5 = r3
        L_0x002a:
            if (r5 == 0) goto L_0x002d
            goto L_0x002e
        L_0x002d:
            r2 = r0
        L_0x002e:
            if (r2 == 0) goto L_0x004d
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r2 = r2.substring(r4)
            java.lang.String r6 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r6)
            r5.append(r2)
            r2 = 47
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            if (r2 != 0) goto L_0x004f
        L_0x004d:
            java.lang.String r2 = ""
        L_0x004f:
            int r5 = r2.length()
            if (r5 <= 0) goto L_0x0056
            r3 = r4
        L_0x0056:
            if (r3 == 0) goto L_0x0089
            boolean r3 = com.oplus.aiunit.vision.m65.L(r2)
            if (r3 == 0) goto L_0x0089
            java.lang.String r3 = "_data"
            java.lang.String r3 = r7.getAsString(r3)
            java.lang.Integer r3 = com.oplus.gallery.standard_lib.file.utils.a.d(r3)
            if (r3 == 0) goto L_0x0089
            int r0 = r3.intValue()
            long r3 = (long) r0
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            long r3 = r0.longValue()
            java.lang.Long r5 = java.lang.Long.valueOf(r3)
            r7.put(r1, r5)
            com.oplus.aiunit.vision.bf0$d r1 = new com.oplus.aiunit.vision.bf0$d
            r1.<init>(r3, r2, r7)
            java.lang.String r7 = "AlbumDataOperationProcessor"
            r2 = 3
            com.oplus.aiunit.vision.kg8.c(r7, r2, r1)
        L_0x0089:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bf0.n(android.content.ContentValues):java.lang.Long");
    }

    public static String p(ContentValues contentValues, String str) {
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        Integer num6;
        String str2;
        StringBuilder b2 = zm7.b(str, "[invalid=");
        String str3 = null;
        if (contentValues != null) {
            num = contentValues.getAsInteger("invalid");
        } else {
            num = null;
        }
        b2.append(num);
        b2.append(",trash=");
        if (contentValues != null) {
            num2 = contentValues.getAsInteger("is_trashed");
        } else {
            num2 = null;
        }
        b2.append(num2);
        b2.append(",fav=");
        if (contentValues != null) {
            num3 = contentValues.getAsInteger("is_favorite");
        } else {
            num3 = null;
        }
        b2.append(num3);
        b2.append(",pending=");
        if (contentValues != null) {
            num4 = contentValues.getAsInteger("is_pending");
        } else {
            num4 = null;
        }
        b2.append(num4);
        b2.append(FileHighlighter.PARAMS_DIVIDER);
        if (contentValues != null) {
            num5 = contentValues.getAsInteger("cshot_id");
        } else {
            num5 = null;
        }
        b2.append(num5);
        b2.append("->");
        if (contentValues != null) {
            num6 = contentValues.getAsInteger("bucket_id");
        } else {
            num6 = null;
        }
        b2.append(num6);
        b2.append(FileHighlighter.PARAMS_DIVIDER);
        if (contentValues != null) {
            str2 = contentValues.getAsString("bucket_path");
        } else {
            str2 = null;
        }
        b2.append(str2);
        b2.append(' ');
        que que = que.b;
        if (contentValues != null) {
            str3 = contentValues.getAsString(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME);
        }
        b2.append(que.a(str3));
        b2.append("];");
        return b2.toString();
    }

    public static boolean r(ContentValues contentValues) {
        if (contentValues == null) {
            return true;
        }
        Integer asInteger = contentValues.getAsInteger("is_pending");
        if (asInteger != null && 1 == asInteger.intValue()) {
            return true;
        }
        return false;
    }

    public static boolean s(Integer num, Integer num2) {
        if (Intrinsics.areEqual(num, num2)) {
            return true;
        }
        if (num == null || num2 == null) {
            return false;
        }
        if (!m65.K(num.intValue()) || !m65.K(num2.intValue())) {
            return false;
        }
        return true;
    }

    public static void u(CShotAlbum cShotAlbum, Pair pair) {
        ContentValues contentValues;
        int i2;
        boolean z;
        if (cShotAlbum.getRowContent() == pair) {
            kg8.c("AlbumDataOperationProcessor", 5, r.INSTANCE);
            return;
        }
        Pair<ContentValues, ContentValues> rowContent = cShotAlbum.getRowContent();
        ContentValues contentValues2 = null;
        if (rowContent != null) {
            contentValues = rowContent.getFirst();
        } else {
            contentValues = null;
        }
        if (contentValues == null) {
            cShotAlbum.setRowContent(pair);
            kg8.c("AlbumDataOperationProcessor", 3, s.INSTANCE);
            return;
        }
        ContentValues contentValues3 = (ContentValues) pair.getFirst();
        String asString = contentValues.getAsString(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME);
        if (asString != null) {
            String asString2 = contentValues3.getAsString(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME);
            boolean z2 = false;
            if (asString2 != null) {
                i2 = asString2.compareTo(asString);
            } else {
                i2 = 0;
            }
            if (i2 < 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                asString = null;
            }
            if (asString != null) {
                contentValues.putAll(contentValues3);
                Pair<ContentValues, ContentValues> rowContent2 = cShotAlbum.getRowContent();
                if (rowContent2 != null) {
                    contentValues2 = rowContent2.getSecond();
                }
                ContentValues contentValues4 = (ContentValues) pair.getSecond();
                if (contentValues4 != null && !contentValues4.isEmpty()) {
                    z2 = true;
                }
                if (!z2) {
                    if (contentValues2 != null) {
                        contentValues2.clear();
                    }
                } else if (contentValues2 != null) {
                    contentValues2.putAll((ContentValues) pair.getSecond());
                }
            }
        }
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r9v1 com.oplus.gallery.foundation.database.trigger.operator.OperationType), (wrap: char : ?: SGET   com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR char), (wrap: int : 0x010b: INVOKE  (r5v8 int A[REMOVE]) = (r8v6 java.util.List) type: INTERFACE call: java.util.List.size():int), (';' char)] */
    @Override // com.oplus.aiunit.vision.aoa
    public final void b(int i2, Bundle bundle) {
        Long l2;
        long j2;
        long j3;
        Long l3 = this.v;
        Long l4 = null;
        if (bundle != null) {
            l2 = Long.valueOf(bundle.getLong("maxGenTime"));
        } else {
            l2 = null;
        }
        this.v = l2;
        if (l2 != null) {
            j2 = l2.longValue();
        } else {
            j2 = -1;
        }
        Long l5 = this.v;
        if (bundle != null) {
            l4 = Long.valueOf(bundle.getLong("maxQueryTime"));
        }
        this.u = l4;
        if (l4 != null) {
            j3 = l4.longValue();
        } else {
            j3 = -1;
        }
        kg8.c("AlbumDataOperationProcessor", 3, new n(i2, l3, this, l5, bundle));
        int i3 = 2;
        if (1 == i2) {
            if (((Map) this.s.getValue()).isEmpty()) {
                kg8.c("AlbumDataOperationProcessor", 3, ef0.INSTANCE);
            } else if (j2 > -1) {
                ArrayList arrayList = new ArrayList();
                StringBuilder sb = new StringBuilder();
                for (Map.Entry entry : ((Map) this.s.getValue()).entrySet()) {
                    OperationType operationType = (OperationType) entry.getKey();
                    List<Pair> list = (List) entry.getValue();
                    for (Pair pair : list) {
                        long j4 = 0;
                        if (a.f2336a[operationType.ordinal()] == i3) {
                            Long asLong = ((ContentValues) pair.getFirst()).getAsLong("opRowTime");
                            if (asLong != null) {
                                j4 = asLong.longValue();
                            }
                            if (j4 > j3) {
                                arrayList.add(new Pair(operationType, pair));
                            }
                        } else {
                            Long asLong2 = ((ContentValues) pair.getFirst()).getAsLong("generation_modified");
                            if (asLong2 != null) {
                                j4 = asLong2.longValue();
                            }
                            if (j4 > j2) {
                                arrayList.add(new Pair(operationType, pair));
                            }
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(operationType);
                        sb2.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
                        sb2.append(list.size());
                        sb2.append(';');
                        sb.append(sb2.toString());
                        i3 = 2;
                    }
                }
                if (!arrayList.isEmpty()) {
                    a(new w35(arrayList, LongRange.Companion.getEMPTY()));
                }
                kg8.c("AlbumDataOperationProcessor", 3, new cf0(arrayList, sb));
                ((Map) this.s.getValue()).clear();
            }
        } else if (2 == i2) {
            ((ud0) this.n.getValue()).f();
            if (d().isEmpty()) {
                kg8.c("AlbumDataOperationProcessor", 3, ff0.INSTANCE);
            } else if (j2 > -1) {
                gf0 gf0 = new gf0(this, j3, j2);
                Intrinsics.checkNotNullParameter(gf0, "filter");
                synchronized (this.b) {
                    Iterator<Map.Entry<OperationType, List<Pair<ContentValues, ContentValues>>>> it = d().entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry<OperationType, List<Pair<ContentValues, ContentValues>>> next = it.next();
                        List<Pair<ContentValues, ContentValues>> value = next.getValue();
                        value.removeIf(new r45(new w45(gf0, next.getKey()), 0));
                        if (value.isEmpty()) {
                            it.remove();
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                }
                kg8.c("AlbumDataOperationProcessor", 3, new hf0(j2));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ksd, com.oplus.aiunit.vision.s45
    public final void c(Map<OperationType, List<Pair<ContentValues, ContentValues>>> map) {
        Intrinsics.checkNotNullParameter(map, "batchMap");
        Lazy lazy = this.n;
        ((ud0) lazy.getValue()).d(-1, new oc0(map, (q.a) this.r.getValue()));
        ((ud0) lazy.getValue()).a("execute");
    }

    @Override // com.oplus.aiunit.vision.ksd, com.oplus.aiunit.vision.s45
    public final String e() {
        return this.m;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0034, code lost:
        if (r6 <= r4) goto L_0x0048;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0046, code lost:
        if (r6 <= r4) goto L_0x0048;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0048, code lost:
        r0 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x004a, code lost:
        r0 = false;
     */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0133 A[RETURN] */
    @Override // com.oplus.aiunit.vision.s45
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean f(com.oplus.gallery.foundation.database.trigger.operator.OperationType r10, kotlin.Pair<android.content.ContentValues, android.content.ContentValues> r11, java.util.Map<com.oplus.gallery.foundation.database.trigger.operator.OperationType, java.util.List<kotlin.Pair<android.content.ContentValues, android.content.ContentValues>>> r12) {
        /*
        // Method dump skipped, instructions count: 308
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bf0.f(com.oplus.gallery.foundation.database.trigger.operator.OperationType, kotlin.Pair, java.util.Map):boolean");
    }

    @Override // com.oplus.aiunit.vision.s45
    public final boolean g() {
        u2a u2a = bh0.f2364a;
        if (u2a != null) {
            return u2a.a();
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.s45
    public final Looper h() {
        Looper looper = ((HandlerThread) dm0.f3326a.getValue()).getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        return looper;
    }

    @Override // com.oplus.aiunit.vision.s45
    public final void i(long j2) {
        boolean z;
        if (this.w > 0) {
            kg8.c("AlbumDataOperationProcessor", 3, new l(this));
            this.w = 0;
        }
        Long l2 = this.u;
        if (l2 != null) {
            if (j2 > l2.longValue()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                l2 = null;
            }
            if (l2 != null) {
                l2.longValue();
                this.t++;
            }
        }
        if (this.t > 1) {
            kg8.c("AlbumDataOperationProcessor", 3, new if0(this));
            this.t = 0;
            this.u = null;
            this.v = null;
        }
    }

    @Override // com.oplus.aiunit.vision.s45
    public final void j(long j2) {
        boolean z = true;
        if (!this.p) {
            synchronized (this.q) {
                this.p = true;
                dm0.o(true);
                Unit unit = Unit.INSTANCE;
            }
        }
        Long l2 = this.v;
        if (l2 != null) {
            if (l2.longValue() <= j2) {
                z = false;
            }
            if (!z) {
                l2 = null;
            }
            if (l2 != null) {
                l2.longValue();
                kg8.c("AlbumDataOperationProcessor", 3, new if0(this));
                this.t = 0;
                this.u = null;
                this.v = null;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.s45
    public final void k(OperationType operationType, Pair<ContentValues, ContentValues> pair) {
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        Intrinsics.checkNotNullParameter(pair, "contentPair");
        ((List) ((Map) this.s.getValue()).computeIfAbsent(operationType, new xe0(m.INSTANCE, 0))).add(pair);
    }

    public final void m(CShotAlbum cShotAlbum, boolean z) {
        if (z) {
            cShotAlbum.setTotalCount(cShotAlbum.getTotalCount() - 1);
            kg8.c("AlbumDataOperationProcessor", 5, new c(this, cShotAlbum));
            return;
        }
        cShotAlbum.setTotalCount(cShotAlbum.getTotalCount() + 1);
        cShotAlbum.setUpdateCount(cShotAlbum.getUpdateCount() + 1);
    }

    public final Map<Integer, CShotAlbum> o() {
        return (Map) this.o.getValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:175:0x0328, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.getAsInteger("is_trashed"), r11.getAsInteger("is_trashed")) == false) goto L_0x032c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x0294  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00c7 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean q(com.oplus.gallery.foundation.database.trigger.operator.OperationType r19, kotlin.Pair<android.content.ContentValues, android.content.ContentValues> r20, java.util.Map<com.oplus.gallery.foundation.database.trigger.operator.OperationType, java.util.List<kotlin.Pair<android.content.ContentValues, android.content.ContentValues>>> r21) {
        /*
        // Method dump skipped, instructions count: 1010
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bf0.q(com.oplus.gallery.foundation.database.trigger.operator.OperationType, kotlin.Pair, java.util.Map):boolean");
    }

    public final void t() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(o());
        y41 y41 = y41.f12395a;
        Dispatchers dispatchers = Dispatchers.INSTANCE;
        tfj.p pVar = tfj.f10336a;
        Intrinsics.checkNotNullParameter(dispatchers, "<this>");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41, (ExecutorCoroutineDispatcher) tfj.j.getValue(), null, new o(linkedHashMap, null), 2, null);
    }
}
