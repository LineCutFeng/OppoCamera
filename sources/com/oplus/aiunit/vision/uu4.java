package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.gxc;
import com.oplus.aiunit.vision.pu4;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CopyFileOperation.kt */
@SourceDebugExtension({"SMAP\nCopyFileOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CopyFileOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/CopyFileOperation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,663:1\n1855#2,2:664\n1549#2:667\n1620#2,3:668\n1855#2,2:671\n1855#2,2:673\n1855#2,2:675\n1855#2,2:677\n1855#2,2:679\n1855#2,2:681\n1747#2,3:683\n1#3:666\n13309#4:686\n13309#4,2:687\n13310#4:689\n*S KotlinDebug\n*F\n+ 1 CopyFileOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/CopyFileOperation\n*L\n108#1:664,2\n271#1:667\n271#1:668,3\n295#1:671,2\n342#1:673,2\n395#1:675,2\n435#1:677,2\n482#1:679,2\n530#1:681,2\n580#1:683,3\n595#1:686\n600#1:687,2\n595#1:689\n*E\n"})
/* loaded from: classes8.dex */
public abstract class uu4 extends gxc<Unit> implements ev7 {
    public boolean i;
    public int j;
    public long k;
    public int l;
    public long m;
    public pu4 n;
    public LinkedHashMap o;
    public ArrayList p;
    public final mdi q;
    public Function1<? super List<gw9>, Unit> r;

    /* compiled from: CopyFileOperation.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.CopyFileOperation", f = "CopyFileOperation.kt", i = {}, l = {538}, m = "checkFastCShotQuickImage", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ uu4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(uu4 uu4, Continuation<? super a> continuation) {
            super(continuation);
            this.this$0 = uu4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.p(null, null, null, null, null, null, this);
        }
    }

    /* compiled from: CopyFileOperation.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ ArrayList<Integer> $quickMediaIdList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ArrayList<Integer> arrayList) {
            super(0);
            this.$quickMediaIdList = arrayList;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return z53.b(this.$quickMediaIdList, new StringBuilder("[checkFastCShotQuickImage] quickMediaIdList size = "));
        }
    }

    /* compiled from: CopyFileOperation.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.CopyFileOperation$checkFastCShotQuickImage$4", f = "CopyFileOperation.kt", i = {0}, l = {541}, m = "invokeSuspend", n = {"remainQuickMediaIdList"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nCopyFileOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CopyFileOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/CopyFileOperation$checkFastCShotQuickImage$4\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,663:1\n1855#2,2:664\n*S KotlinDebug\n*F\n+ 1 CopyFileOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/CopyFileOperation$checkFastCShotQuickImage$4\n*L\n543#1:664,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bucketId;
        final /* synthetic */ Function2<Boolean, ArrayList<zj1>, Unit> $callback;
        final /* synthetic */ ArrayList<Integer> $quickMediaIdList;
        final /* synthetic */ String $targetAlbumName;
        final /* synthetic */ fue $targetAlbumPath;
        Object L$0;
        int label;
        final /* synthetic */ uu4 this$0;

        /* compiled from: CopyFileOperation.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ ArrayList<zj1> $cShotList;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ArrayList<zj1> arrayList) {
                super(0);
                this.$cShotList = arrayList;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[checkFastCShotQuickImage] cShotList size = ");
                ArrayList<zj1> arrayList = this.$cShotList;
                sb.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
                return sb.toString();
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.util.ArrayList<com.oplus.aiunit.vision.zj1>, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(uu4 uu4, ArrayList<Integer> arrayList, String str, fue fue, String str2, Function2<? super Boolean, ? super ArrayList<zj1>, Unit> function2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = uu4;
            this.$quickMediaIdList = arrayList;
            this.$targetAlbumName = str;
            this.$targetAlbumPath = fue;
            this.$bucketId = str2;
            this.$callback = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, this.$quickMediaIdList, this.$targetAlbumName, this.$targetAlbumPath, this.$bucketId, this.$callback, continuation);
        }

        /* JADX WARNING: Removed duplicated region for block: B:11:0x0024  */
        /* JADX WARNING: Removed duplicated region for block: B:16:0x0045  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x006f  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 1
                if (r1 == 0) goto L_0x001b
                if (r1 != r2) goto L_0x0013
                java.lang.Object r1 = r6.L$0
                java.util.ArrayList r1 = (java.util.ArrayList) r1
                kotlin.ResultKt.throwOnFailure(r7)
                goto L_0x0036
            L_0x0013:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L_0x001b:
                kotlin.ResultKt.throwOnFailure(r7)
            L_0x001e:
                com.oplus.aiunit.vision.uu4 r7 = r6.this$0
                boolean r7 = r7.i
                if (r7 != 0) goto L_0x00a2
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r6.L$0 = r1
                r6.label = r2
                r3 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r3, r6)
                if (r7 != r0) goto L_0x0036
                return r0
            L_0x0036:
                com.oplus.aiunit.vision.uu4 r7 = r6.this$0
                com.oplus.aiunit.vision.mdi r7 = r7.q
                java.util.ArrayList<java.lang.Integer> r3 = r6.$quickMediaIdList
                r7.getClass()
                java.util.List r7 = com.oplus.aiunit.vision.mdi.g(r3)
                if (r7 == 0) goto L_0x0069
                java.lang.Iterable r7 = (java.lang.Iterable) r7
                java.util.Iterator r7 = r7.iterator()
            L_0x004b:
                boolean r3 = r7.hasNext()
                if (r3 == 0) goto L_0x0069
                java.lang.Object r3 = r7.next()
                com.oplus.aiunit.vision.qlc r3 = (com.oplus.aiunit.vision.qlc) r3
                boolean r4 = com.oplus.aiunit.vision.kr7.g(r3)
                if (r4 == 0) goto L_0x004b
                int r3 = r3.F()
                java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
                r1.add(r3)
                goto L_0x004b
            L_0x0069:
                int r7 = r1.size()
                if (r7 != 0) goto L_0x001e
                com.oplus.aiunit.vision.uu4 r7 = r6.this$0
                java.lang.String r0 = r6.$targetAlbumName
                com.oplus.aiunit.vision.fue r1 = r6.$targetAlbumPath
                java.lang.String r3 = r6.$bucketId
                java.util.ArrayList r7 = r7.p
                r4 = 0
                java.util.ArrayList r7 = com.oplus.aiunit.vision.uu4.x(r0, r1, r3, r7, r4)
                com.oplus.aiunit.vision.uu4$c$a r0 = new com.oplus.aiunit.vision.uu4$c$a
                r0.<init>(r7)
                java.lang.String r1 = "CopyFileOperation"
                r3 = 3
                com.oplus.aiunit.vision.kg8.c(r1, r3, r0)
                kotlin.jvm.functions.Function2<java.lang.Boolean, java.util.ArrayList<com.oplus.aiunit.vision.zj1>, kotlin.Unit> r0 = r6.$callback
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
                com.oplus.aiunit.vision.uu4 r3 = r6.this$0
                com.oplus.aiunit.vision.gxc$b r5 = new com.oplus.aiunit.vision.gxc$b
                r5.<init>(r4, r7)
                java.util.ArrayList r7 = r3.q(r5, r2)
                r0.invoke(r1, r7)
                java.util.ArrayList<java.lang.Integer> r6 = r6.$quickMediaIdList
                r6.clear()
            L_0x00a2:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uu4.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: CopyFileOperation.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ gxc.b $operationList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(gxc.b bVar) {
            super(0);
            this.$operationList = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[checkFileSameAndTotalSize] operationList list size = ");
            ArrayList<zj1> arrayList = this.$operationList.f4829a;
            Integer num = null;
            sb.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
            sb.append(",operationList cShotList size = ");
            ArrayList<zj1> arrayList2 = this.$operationList.b;
            if (arrayList2 != null) {
                num = Integer.valueOf(arrayList2.size());
            }
            sb.append(num);
            return sb.toString();
        }
    }

    /* compiled from: CopyFileOperation.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ gxc.b $operationList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(gxc.b bVar) {
            super(0);
            this.$operationList = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[copyFile] operationList.list = ");
            ArrayList<zj1> arrayList = this.$operationList.f4829a;
            Integer num = null;
            sb.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
            sb.append(", operationList.cShotList = ");
            ArrayList<zj1> arrayList2 = this.$operationList.b;
            if (arrayList2 != null) {
                num = Integer.valueOf(arrayList2.size());
            }
            sb.append(num);
            return sb.toString();
        }
    }

    /* compiled from: CopyFileOperation.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ ArrayList<zj1> $filteredEntryList;
        final /* synthetic */ uu4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(uu4 uu4, ArrayList<zj1> arrayList) {
            super(0);
            this.this$0 = uu4;
            this.$filteredEntryList = arrayList;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[copyFile] totalFileSize = ");
            sb.append(this.this$0.k);
            sb.append(",filteredEntryList.size = ");
            return z53.b(this.$filteredEntryList, sb);
        }
    }

    /* compiled from: CopyFileOperation.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[copyFile] all cShot quick loading";
        }
    }

    /* compiled from: CopyFileOperation.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.CopyFileOperation$copyFile$7", f = "CopyFileOperation.kt", i = {}, l = {261}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $applicationContext;
        final /* synthetic */ String $bucketId;
        final /* synthetic */ gxc.b $operationList;
        final /* synthetic */ Ref.IntRef $succeedCount;
        final /* synthetic */ List<zj1> $succeedDataList;
        final /* synthetic */ String $targetAlbumName;
        final /* synthetic */ fue $targetAlbumPath;
        int label;
        final /* synthetic */ uu4 this$0;

        /* compiled from: CopyFileOperation.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function2<Boolean, ArrayList<zj1>, Unit> {
            final /* synthetic */ Ref.IntRef $succeedCount;
            final /* synthetic */ List<zj1> $succeedDataList;
            final /* synthetic */ uu4 this$0;

            /* compiled from: CopyFileOperation.kt */
            /* renamed from: com.oplus.aiunit.vision.uu4$h$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0492a extends Lambda implements Function0<String> {
                final /* synthetic */ Ref.IntRef $succeedCount;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0492a(Ref.IntRef intRef) {
                    super(0);
                    this.$succeedCount = intRef;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[copyFile] checkQuickList callback succeedCount = " + this.$succeedCount.element;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(uu4 uu4, Ref.IntRef intRef, List<zj1> list) {
                super(2);
                this.this$0 = uu4;
                this.$succeedCount = intRef;
                this.$succeedDataList = list;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, ArrayList<zj1> arrayList) {
                invoke(bool.booleanValue(), arrayList);
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z, ArrayList<zj1> arrayList) {
                Intrinsics.checkNotNullParameter(arrayList, "loadList");
                uu4 uu4 = this.this$0;
                pu4 pu4 = uu4.n;
                if (pu4 != null) {
                    pu4.f = uu4.k;
                }
                Pair t = uu4.t(z, arrayList);
                Ref.IntRef intRef = this.$succeedCount;
                List<zj1> list = this.$succeedDataList;
                intRef.element = ((Number) t.getFirst()).intValue() + intRef.element;
                list.addAll((Collection) t.getSecond());
                kg8.c("CopyFileOperation", 3, new C0492a(this.$succeedCount));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(uu4 uu4, Context context, gxc.b bVar, String str, fue fue, String str2, Ref.IntRef intRef, List<zj1> list, Continuation<? super h> continuation) {
            super(2, continuation);
            this.this$0 = uu4;
            this.$applicationContext = context;
            this.$operationList = bVar;
            this.$targetAlbumName = str;
            this.$targetAlbumPath = fue;
            this.$bucketId = str2;
            this.$succeedCount = intRef;
            this.$succeedDataList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.this$0, this.$applicationContext, this.$operationList, this.$targetAlbumName, this.$targetAlbumPath, this.$bucketId, this.$succeedCount, this.$succeedDataList, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                uu4 uu4 = this.this$0;
                Context context = this.$applicationContext;
                gxc.b bVar = this.$operationList;
                String str = this.$targetAlbumName;
                fue fue = this.$targetAlbumPath;
                String str2 = this.$bucketId;
                a aVar = new a(uu4, this.$succeedCount, this.$succeedDataList);
                this.label = 1;
                if (uu4.n(uu4, context, bVar, str, fue, str2, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: CopyFileOperation.kt */
    /* loaded from: classes8.dex */
    public static final class i implements pu4.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Ref.ObjectRef<StorageLimitHelper.State> f10983a;
        public final /* synthetic */ Ref.IntRef b;
        public final /* synthetic */ Ref.LongRef c;
        public final /* synthetic */ Ref.IntRef d;
        public final /* synthetic */ Function1<Integer, Unit> e;
        public final /* synthetic */ Ref.IntRef f;

        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        public i(Ref.ObjectRef<StorageLimitHelper.State> objectRef, Ref.IntRef intRef, Ref.LongRef longRef, Ref.IntRef intRef2, Function1<? super Integer, Unit> function1, Ref.IntRef intRef3) {
            this.f10983a = objectRef;
            this.b = intRef;
            this.c = longRef;
            this.d = intRef2;
            this.e = function1;
            this.f = intRef3;
        }

        @Override // com.oplus.aiunit.vision.pu4.b
        public final void a(int i) {
            Ref.IntRef intRef = this.d;
            if (intRef.element > i) {
                kg8.G(3, "CopyFileOperation", yge.a(new StringBuilder("[copyFile] copyFile lastProgress = "), intRef.element, "，progress =", i));
                return;
            }
            intRef.element = i;
            Function1<Integer, Unit> function1 = this.e;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(i));
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.gallery.foundation.util.storage.StorageLimitHelper$State */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.pu4.b
        public final void b(StorageLimitHelper.State state, int i, long j) {
            Intrinsics.checkNotNullParameter(state, "state");
            this.f10983a.element = state;
            this.b.element = i;
            this.c.element = j;
        }

        @Override // com.oplus.aiunit.vision.pu4.b
        public final void c(int i) {
            this.f.element = i;
        }
    }

    public uu4() {
        this(0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object n(com.oplus.aiunit.vision.uu4 r16, android.content.Context r17, com.oplus.aiunit.vision.gxc.b r18, java.lang.String r19, com.oplus.aiunit.vision.fue r20, java.lang.String r21, com.oplus.aiunit.vision.uu4.h.a r22, kotlin.coroutines.Continuation r23) {
        /*
        // Method dump skipped, instructions count: 199
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uu4.n(com.oplus.aiunit.vision.uu4, android.content.Context, com.oplus.aiunit.vision.gxc$b, java.lang.String, com.oplus.aiunit.vision.fue, java.lang.String, com.oplus.aiunit.vision.uu4$h$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:33:0x0034 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.Closeable] */
    public static ArrayList x(String str, fue fue, String str2, List list, ArrayList arrayList) {
        Throwable th;
        Cursor cursor;
        Exception e2;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            if (list.isEmpty()) {
                kg8.c("CopyFileHelper", 3, qu4.INSTANCE);
                return arrayList2;
            }
            try {
                return pu4.a.c(list, str, fue, str2);
            } catch (Exception e3) {
                kg8.H("CopyFileHelper", 3, new ru4(e3));
                return arrayList2;
            }
        } else {
            Closeable closeable = null;
            if (arrayList == 0) {
                return null;
            }
            ArrayList arrayList3 = new ArrayList();
            try {
                if (arrayList.isEmpty()) {
                    kg8.K("CopyFileHelper", "loadBackupEntryByIds, galleryIds is empty!", null);
                } else {
                    try {
                        cursor = pu4.a.d(arrayList);
                        try {
                            arrayList3 = pu4.a.b(cursor, str, fue, str2);
                        } catch (Exception e4) {
                            e2 = e4;
                            kg8.P("CopyFileHelper", e2, null, 4);
                            arrayList = cursor;
                            yfa.a(arrayList);
                            return arrayList3;
                        }
                    } catch (Exception e5) {
                        e2 = e5;
                        cursor = null;
                    } catch (Throwable th2) {
                        th = th2;
                        yfa.a(closeable);
                        throw th;
                    }
                    arrayList = cursor;
                    yfa.a(arrayList);
                }
                return arrayList3;
            } catch (Throwable th3) {
                th = th3;
                closeable = arrayList;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x0104 A[Catch: all -> 0x01b1, TryCatch #0 {all -> 0x01b1, blocks: (B:6:0x0044, B:7:0x0050, B:9:0x0056, B:11:0x0062, B:13:0x0083, B:15:0x0096, B:16:0x0098, B:18:0x00a4, B:21:0x00ab, B:23:0x00b6, B:24:0x00b9, B:26:0x00c5, B:28:0x00d7, B:30:0x00e1, B:32:0x00f0, B:34:0x00f7, B:37:0x00fe, B:39:0x0104, B:41:0x010b, B:44:0x0112, B:47:0x013c, B:49:0x015d, B:51:0x0173, B:52:0x017c), top: B:59:0x0044 }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0110  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x013a A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0173 A[Catch: all -> 0x01b1, TryCatch #0 {all -> 0x01b1, blocks: (B:6:0x0044, B:7:0x0050, B:9:0x0056, B:11:0x0062, B:13:0x0083, B:15:0x0096, B:16:0x0098, B:18:0x00a4, B:21:0x00ab, B:23:0x00b6, B:24:0x00b9, B:26:0x00c5, B:28:0x00d7, B:30:0x00e1, B:32:0x00f0, B:34:0x00f7, B:37:0x00fe, B:39:0x0104, B:41:0x010b, B:44:0x0112, B:47:0x013c, B:49:0x015d, B:51:0x0173, B:52:0x017c), top: B:59:0x0044 }] */
    @Override // com.oplus.aiunit.vision.ev7
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.z3j a(java.util.List<com.oplus.aiunit.vision.fue> r32, java.lang.String r33, com.oplus.aiunit.vision.fue r34, java.lang.String r35, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r36) {
        /*
        // Method dump skipped, instructions count: 452
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uu4.a(java.util.List, java.lang.String, com.oplus.aiunit.vision.fue, java.lang.String, kotlin.jvm.functions.Function1):com.oplus.aiunit.vision.z3j");
    }

    @Override // com.oplus.aiunit.vision.ev7
    public void b() {
        this.i = true;
        pu4.j = true;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public boolean h() {
        return true;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public /* bridge */ /* synthetic */ Unit j() {
        v();
        return Unit.INSTANCE;
    }

    public final boolean o(zj1 zj1, tt7 tt7) {
        tt7 tt72;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        tt7[] u;
        boolean z5;
        List list;
        long j = zj1.o;
        if (!(j == 0 || j == -1 || !m65.L(com.oplus.gallery.standard_lib.file.utils.a.t(zj1.n, true)))) {
            tt7 n = tt7.n();
            List list2 = null;
            if (n != null) {
                tt72 = n.n();
            } else {
                tt72 = null;
            }
            String o = com.oplus.gallery.standard_lib.file.utils.a.o(zj1.n);
            if (tt72 == null || !tt72.p()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                if (this.o == null) {
                    tt7[] u2 = tt72.u();
                    this.o = new LinkedHashMap();
                    if (u2 != null) {
                        for (tt7 tt73 : u2) {
                            if (tt73.p() && (u = tt73.u()) != null) {
                                Intrinsics.checkNotNull(u);
                                for (tt7 tt74 : u) {
                                    if (tt74.q()) {
                                        String j2 = tt74.j();
                                        long t = tt74.t();
                                        LinkedHashMap linkedHashMap = this.o;
                                        if (linkedHashMap == null || !linkedHashMap.containsKey(j2)) {
                                            z5 = false;
                                        } else {
                                            z5 = true;
                                        }
                                        if (z5) {
                                            LinkedHashMap linkedHashMap2 = this.o;
                                            if (linkedHashMap2 != null) {
                                                list = (List) linkedHashMap2.get(j2);
                                            } else {
                                                list = null;
                                            }
                                            if (list != null) {
                                                list.add(Long.valueOf(t));
                                            }
                                        } else {
                                            List mutableListOf = CollectionsKt.mutableListOf(Long.valueOf(t));
                                            LinkedHashMap linkedHashMap3 = this.o;
                                            if (linkedHashMap3 != null) {
                                                Intrinsics.checkNotNull(j2);
                                                List list3 = (List) linkedHashMap3.put(j2, mutableListOf);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                LinkedHashMap linkedHashMap4 = this.o;
                if (linkedHashMap4 == null || !linkedHashMap4.containsKey(o)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    LinkedHashMap linkedHashMap5 = this.o;
                    if (linkedHashMap5 != null) {
                        list2 = (List) linkedHashMap5.get(o);
                    }
                    long j3 = zj1.i;
                    if (list2 != null) {
                        List<Number> list4 = list2;
                        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                            for (Number number : list4) {
                                if (number.longValue() == j3) {
                                    z4 = true;
                                    continue;
                                } else {
                                    z4 = false;
                                    continue;
                                }
                                if (z4) {
                                    z3 = true;
                                    break;
                                }
                            }
                        }
                    }
                }
                z3 = false;
                if (z3) {
                    this.j++;
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object p(android.content.Context r15, java.util.ArrayList<com.oplus.aiunit.vision.zj1> r16, java.lang.String r17, com.oplus.aiunit.vision.fue r18, java.lang.String r19, kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.util.ArrayList<com.oplus.aiunit.vision.zj1>, kotlin.Unit> r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            r14 = this;
            r1 = r14
            r0 = r21
            boolean r2 = r0 instanceof com.oplus.aiunit.vision.uu4.a
            if (r2 == 0) goto L_0x0016
            r2 = r0
            com.oplus.aiunit.vision.uu4$a r2 = (com.oplus.aiunit.vision.uu4.a) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0016
            int r3 = r3 - r4
            r2.label = r3
            goto L_0x001b
        L_0x0016:
            com.oplus.aiunit.vision.uu4$a r2 = new com.oplus.aiunit.vision.uu4$a
            r2.<init>(r14, r0)
        L_0x001b:
            r8 = r2
            java.lang.Object r0 = r8.result
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r8.label
            r10 = 1
            if (r2 == 0) goto L_0x0036
            if (r2 != r10) goto L_0x002e
            kotlin.ResultKt.throwOnFailure(r0)
            goto L_0x00ae
        L_0x002e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0036:
            java.util.ArrayList r2 = com.oplus.aiunit.vision.tu4.a(r0)
            if (r16 == 0) goto L_0x0069
            java.util.Iterator r0 = r16.iterator()
        L_0x0040:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0069
            java.lang.Object r3 = r0.next()
            com.oplus.aiunit.vision.zj1 r3 = (com.oplus.aiunit.vision.zj1) r3
            java.lang.String r4 = r3.d
            java.lang.Long r5 = r3.r
            java.lang.String r6 = "mTagFlags"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            long r5 = r5.longValue()
            boolean r4 = com.oplus.aiunit.vision.kr7.f(r5, r4)
            if (r4 == 0) goto L_0x0040
            int r3 = r3.b
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
            r2.add(r3)
            goto L_0x0040
        L_0x0069:
            com.oplus.aiunit.vision.uu4$b r0 = new com.oplus.aiunit.vision.uu4$b
            r0.<init>(r2)
            java.lang.String r3 = "CopyFileOperation"
            r4 = 3
            com.oplus.aiunit.vision.kg8.c(r3, r4, r0)
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L_0x007d
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L_0x007d:
            com.oplus.aiunit.vision.mdi r0 = r1.q
            r0.getClass()
            r0 = r15
            com.oplus.aiunit.vision.mdi.e(r15, r2)
            int r0 = r2.size()
            long r3 = (long) r0
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r5
            r0 = 2
            long r5 = (long) r0
            long r3 = r3 * r5
            r5 = 30000(0x7530, double:1.4822E-319)
            long r11 = r3 + r5
            com.oplus.aiunit.vision.uu4$c r13 = new com.oplus.aiunit.vision.uu4$c
            r7 = 0
            r0 = r13
            r1 = r14
            r3 = r17
            r4 = r18
            r5 = r19
            r6 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.label = r10
            java.lang.Object r0 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r11, r13, r8)
            if (r0 != r9) goto L_0x00ae
            return r9
        L_0x00ae:
            kotlin.Unit r0 = (kotlin.Unit) r0
            if (r0 != 0) goto L_0x00b5
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L_0x00b5:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uu4.p(android.content.Context, java.util.ArrayList, java.lang.String, com.oplus.aiunit.vision.fue, java.lang.String, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:71:0x01b0, code lost:
        if (r18 != false) goto L_0x01b4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList<com.oplus.aiunit.vision.zj1> q(com.oplus.aiunit.vision.gxc.b r17, boolean r18) {
        /*
        // Method dump skipped, instructions count: 459
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uu4.q(com.oplus.aiunit.vision.gxc$b, boolean):java.util.ArrayList");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object r(android.content.Context r15, java.util.ArrayList r16, java.lang.String r17, com.oplus.aiunit.vision.fue r18, java.lang.String r19, com.oplus.aiunit.vision.uu4.h.a r20, kotlin.coroutines.Continuation r21) {
        /*
            r14 = this;
            r1 = r14
            r0 = r21
            boolean r2 = r0 instanceof com.oplus.aiunit.vision.vu4
            if (r2 == 0) goto L_0x0016
            r2 = r0
            com.oplus.aiunit.vision.vu4 r2 = (com.oplus.aiunit.vision.vu4) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0016
            int r3 = r3 - r4
            r2.label = r3
            goto L_0x001b
        L_0x0016:
            com.oplus.aiunit.vision.vu4 r2 = new com.oplus.aiunit.vision.vu4
            r2.<init>(r14, r0)
        L_0x001b:
            r8 = r2
            java.lang.Object r0 = r8.result
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r8.label
            r10 = 1
            if (r2 == 0) goto L_0x0036
            if (r2 != r10) goto L_0x002e
            kotlin.ResultKt.throwOnFailure(r0)
            goto L_0x00ae
        L_0x002e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0036:
            java.util.ArrayList r2 = com.oplus.aiunit.vision.tu4.a(r0)
            if (r16 == 0) goto L_0x0069
            java.util.Iterator r0 = r16.iterator()
        L_0x0040:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0069
            java.lang.Object r3 = r0.next()
            com.oplus.aiunit.vision.zj1 r3 = (com.oplus.aiunit.vision.zj1) r3
            java.lang.String r4 = r3.d
            java.lang.Long r5 = r3.r
            java.lang.String r6 = "mTagFlags"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            long r5 = r5.longValue()
            boolean r4 = com.oplus.aiunit.vision.kr7.f(r5, r4)
            if (r4 == 0) goto L_0x0040
            int r3 = r3.b
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
            r2.add(r3)
            goto L_0x0040
        L_0x0069:
            com.oplus.aiunit.vision.wu4 r0 = new com.oplus.aiunit.vision.wu4
            r0.<init>(r2)
            java.lang.String r3 = "CopyFileOperation"
            r4 = 3
            com.oplus.aiunit.vision.kg8.c(r3, r4, r0)
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L_0x007d
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L_0x007d:
            com.oplus.aiunit.vision.mdi r0 = r1.q
            r0.getClass()
            r0 = r15
            com.oplus.aiunit.vision.mdi.e(r15, r2)
            int r0 = r2.size()
            long r3 = (long) r0
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r5
            r0 = 2
            long r5 = (long) r0
            long r3 = r3 * r5
            r5 = 30000(0x7530, double:1.4822E-319)
            long r11 = r3 + r5
            com.oplus.aiunit.vision.xu4 r13 = new com.oplus.aiunit.vision.xu4
            r7 = 0
            r0 = r13
            r1 = r14
            r3 = r17
            r4 = r18
            r5 = r19
            r6 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.label = r10
            java.lang.Object r0 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r11, r13, r8)
            if (r0 != r9) goto L_0x00ae
            return r9
        L_0x00ae:
            kotlin.Unit r0 = (kotlin.Unit) r0
            if (r0 != 0) goto L_0x00b5
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L_0x00b5:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uu4.r(android.content.Context, java.util.ArrayList, java.lang.String, com.oplus.aiunit.vision.fue, java.lang.String, com.oplus.aiunit.vision.uu4$h$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.oplus.gallery.foundation.util.storage.StorageLimitHelper$State] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x011c  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0151  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0193  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.z3j s(android.content.Context r43, com.oplus.aiunit.vision.gxc.b r44, java.lang.String r45, com.oplus.aiunit.vision.fue r46, java.lang.String r47, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r48) {
        /*
        // Method dump skipped, instructions count: 497
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uu4.s(android.content.Context, com.oplus.aiunit.vision.gxc$b, java.lang.String, com.oplus.aiunit.vision.fue, java.lang.String, kotlin.jvm.functions.Function1):com.oplus.aiunit.vision.z3j");
    }

    public final Pair t(boolean z, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        synchronized (this) {
            int i2 = 0;
            while (true) {
                boolean z2 = true;
                if (!(!arrayList.isEmpty())) {
                    Unit unit = Unit.INSTANCE;
                    return new Pair(Integer.valueOf(i2), arrayList2);
                } else if (this.i) {
                    return new Pair(Integer.valueOf(i2), arrayList2);
                } else {
                    ArrayList<zj1> arrayList3 = new ArrayList<>();
                    if (arrayList.size() >= 200) {
                        arrayList3.addAll(arrayList.subList(0, 200));
                    } else {
                        arrayList3.addAll(arrayList);
                    }
                    arrayList.removeAll(CollectionsKt.toSet(arrayList3));
                    if (!arrayList.isEmpty() || !z) {
                        z2 = false;
                    }
                    pu4 pu4 = this.n;
                    if (pu4 != null) {
                        Pair<Integer, List<zj1>> b2 = pu4.b(arrayList3, z2, z);
                        i2 += b2.getFirst().intValue();
                        arrayList2.addAll(b2.getSecond());
                    }
                }
            }
        }
    }

    public abstract void u();

    public final z3j w(Context context, z3j z3j, int i2, int i3, int i4) {
        StorageLimitHelper.State state;
        int i5;
        if (z3j.b > 0) {
            u();
            z8d.k(context);
        }
        if (this.i) {
            this.i = false;
            return new z3j(6, z3j.b, 0, 0, null, null, false, 0, 0, 0, 1020);
        } else if (z3j.g) {
            return new z3j(5, 0, 0, 0, null, null, false, i2, 0, 0, 894);
        } else {
            int i6 = z3j.b;
            if (i2 != i6 && (state = z3j.f) != StorageLimitHelper.State.OK) {
                int i7 = z3j.i;
                if (i2 == i7) {
                    i5 = 0;
                } else {
                    i5 = i7;
                }
                return new z3j(4, 0, 0, z3j.d, z3j.e, state, false, 0, i5, z3j.j, Downloads.Impl.STATUS_INSUFFICIENT_SPACE_ERROR);
            } else if (i2 == i3 && i2 == 1 && i4 == i3) {
                return new z3j(2, 0, z3j.c, 0, null, null, false, 0, 0, 0, 1018);
            } else {
                if (i3 == 0) {
                    return new z3j(0, i6, 0, 0, null, null, false, 0, 0, 0, 1020);
                }
                return new z3j(0, 0, 0, 0, null, null, false, 0, 0, 0, AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES);
            }
        }
    }

    public final void y(List<? extends qlc> list, boolean z, long j) {
        if (list != null) {
            for (qlc qlc : list) {
                int i2 = 52428800;
                if (z) {
                    long j2 = this.k;
                    if (vlc.r(qlc)) {
                        i2 = 20971520;
                    } else if (!qf0.c(qlc.b)) {
                        i2 = 10485760;
                    }
                    this.k = j2 - ((long) i2);
                } else {
                    long j3 = this.k;
                    if (vlc.r(qlc)) {
                        i2 = 20971520;
                    } else if (!qf0.c(qlc.b)) {
                        i2 = 10485760;
                    }
                    this.k = j3 + ((long) i2);
                }
                long j4 = this.k;
                if (j < j4) {
                    this.l++;
                    this.m = j4 - j;
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uu4(boolean z, Map<String, ? extends Object> map, Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        super(z, map, function2, null);
        Intrinsics.checkNotNullParameter(map, "paramMap");
        this.q = new mdi();
    }

    public /* synthetic */ uu4(int i2) {
        this(false, new HashMap(), null);
    }

    @Override // com.oplus.aiunit.vision.fy2
    public void cancel() {
    }

    public void v() {
    }
}
