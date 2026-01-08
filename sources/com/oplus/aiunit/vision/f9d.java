package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import com.oplus.aiunit.vision.gxc;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MoveFileOperation.kt */
@SourceDebugExtension({"SMAP\nMoveFileOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoveFileOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/MoveFileOperation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,440:1\n1855#2,2:441\n1855#2,2:443\n1855#2,2:445\n1855#2,2:447\n288#2,2:449\n*S KotlinDebug\n*F\n+ 1 MoveFileOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/MoveFileOperation\n*L\n115#1:441,2\n216#1:443,2\n297#1:445,2\n340#1:447,2\n379#1:449,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class f9d extends gxc<Unit> implements ev7 {
    public final ArrayList<Integer> i;
    public final mdi j;
    public ArrayList k;
    public boolean l;

    /* compiled from: MoveFileOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ f9d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(f9d f9d) {
            super(0);
            this.this$0 = f9d;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[addToAlbum] cShotMediaItemList = ");
            ArrayList arrayList = this.this$0.k;
            sb.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
            return sb.toString();
        }
    }

    /* compiled from: MoveFileOperation.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $filterCount;
        final /* synthetic */ int $totalCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, Ref.IntRef intRef) {
            super(0);
            this.$totalCount = i;
            this.$filterCount = intRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "moveToNewAlbum, totalCount: " + this.$totalCount + " filterCount: " + this.$filterCount.element;
        }
    }

    /* compiled from: MoveFileOperation.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.MoveFileOperation$moveFile$4", f = "MoveFileOperation.kt", i = {}, l = {245}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bucketId;
        final /* synthetic */ Context $context;
        final /* synthetic */ z8d $helper;
        final /* synthetic */ gxc.b $operationList;
        final /* synthetic */ Ref.IntRef $succeedCount;
        final /* synthetic */ String $targetAlbumName;
        final /* synthetic */ fue $targetAlbumPath;
        int label;
        final /* synthetic */ f9d this$0;

        /* compiled from: MoveFileOperation.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<ArrayList<zj1>, Unit> {
            final /* synthetic */ Context $context;
            final /* synthetic */ z8d $helper;
            final /* synthetic */ Ref.IntRef $succeedCount;
            final /* synthetic */ f9d this$0;

            /* compiled from: MoveFileOperation.kt */
            /* renamed from: com.oplus.aiunit.vision.f9d$c$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0179a extends Lambda implements Function0<String> {
                final /* synthetic */ ArrayList<zj1> $finalList;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0179a(ArrayList<zj1> arrayList) {
                    super(0);
                    this.$finalList = arrayList;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return z53.b(this.$finalList, new StringBuilder("[moveFile] finalList.size ="));
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref.IntRef intRef, f9d f9d, Context context, z8d z8d) {
                super(1);
                this.$succeedCount = intRef;
                this.this$0 = f9d;
                this.$context = context;
                this.$helper = z8d;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ArrayList<zj1> arrayList) {
                invoke(arrayList);
                return Unit.INSTANCE;
            }

            /* JADX WARNING: Code restructure failed: missing block: B:15:0x0069, code lost:
                r11 = kotlin.Unit.INSTANCE;
             */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void invoke(java.util.ArrayList<com.oplus.aiunit.vision.zj1> r12) {
                /*
                    r11 = this;
                    java.lang.String r0 = "finalList"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                    java.lang.String r0 = "MoveFileOperation"
                    com.oplus.aiunit.vision.f9d$c$a$a r1 = new com.oplus.aiunit.vision.f9d$c$a$a
                    r1.<init>(r12)
                    r2 = 3
                    com.oplus.aiunit.vision.kg8.c(r0, r2, r1)
                    kotlin.jvm.internal.Ref$IntRef r0 = r11.$succeedCount
                    int r1 = r0.element
                    com.oplus.aiunit.vision.f9d r2 = r11.this$0
                    android.content.Context r3 = r11.$context
                    com.oplus.aiunit.vision.z8d r11 = r11.$helper
                    r2.getClass()
                    com.oplus.aiunit.vision.or7 r4 = com.oplus.aiunit.vision.or7.a()
                    java.lang.String r5 = "getInstance(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
                    monitor-enter(r4)
                    r5 = 0
                    r6 = r5
                L_0x0029:
                    boolean r7 = r12.isEmpty()     // Catch: all -> 0x0070
                    r8 = 1
                    r7 = r7 ^ r8
                    if (r7 == 0) goto L_0x0069
                    boolean r7 = r2.l     // Catch: all -> 0x0070
                    if (r7 == 0) goto L_0x0037
                    monitor-exit(r4)
                    goto L_0x006c
                L_0x0037:
                    java.util.ArrayList r7 = new java.util.ArrayList     // Catch: all -> 0x0070
                    r7.<init>()     // Catch: all -> 0x0070
                    int r9 = r12.size()     // Catch: all -> 0x0070
                    r10 = 200(0xc8, float:2.8E-43)
                    if (r9 < r10) goto L_0x004e
                    java.util.List r9 = r12.subList(r5, r10)     // Catch: all -> 0x0070
                    java.util.Collection r9 = (java.util.Collection) r9     // Catch: all -> 0x0070
                    r7.addAll(r9)     // Catch: all -> 0x0070
                    goto L_0x0051
                L_0x004e:
                    r7.addAll(r12)     // Catch: all -> 0x0070
                L_0x0051:
                    r12.removeAll(r7)     // Catch: all -> 0x0070
                    boolean r9 = com.oplus.aiunit.vision.z8d.d     // Catch: all -> 0x0070
                    java.lang.String r9 = "pref_move_add"
                    r10 = 0
                    com.oplus.aiunit.vision.r8j.h(r3, r10, r9, r8)     // Catch: all -> 0x0070
                    int r7 = r11.i(r7)     // Catch: all -> 0x0070
                    int r6 = r6 + r7
                    java.lang.String r7 = "pref_move_add"
                    com.oplus.aiunit.vision.r8j.h(r3, r10, r7, r5)     // Catch: all -> 0x0070
                    goto L_0x0029
                L_0x0069:
                    kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0070
                    monitor-exit(r4)
                L_0x006c:
                    int r1 = r1 + r6
                    r0.element = r1
                    return
                L_0x0070:
                    r11 = move-exception
                    monitor-exit(r4)
                    throw r11
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f9d.c.a.invoke(java.util.ArrayList):void");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(f9d f9d, Context context, gxc.b bVar, String str, fue fue, String str2, Ref.IntRef intRef, z8d z8d, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = f9d;
            this.$context = context;
            this.$operationList = bVar;
            this.$targetAlbumName = str;
            this.$targetAlbumPath = fue;
            this.$bucketId = str2;
            this.$succeedCount = intRef;
            this.$helper = z8d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, this.$context, this.$operationList, this.$targetAlbumName, this.$targetAlbumPath, this.$bucketId, this.$succeedCount, this.$helper, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                f9d f9d = this.this$0;
                Context context = this.$context;
                gxc.b bVar = this.$operationList;
                String str = this.$targetAlbumName;
                fue fue = this.$targetAlbumPath;
                String str2 = this.$bucketId;
                a aVar = new a(this.$succeedCount, f9d, context, this.$helper);
                this.label = 1;
                if (f9d.n(f9d, context, bVar, str, fue, str2, aVar, this) == coroutine_suspended) {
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
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MoveFileOperation.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $succeedCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Ref.IntRef intRef) {
            super(0);
            this.$succeedCount = intRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[moveFile] succeedCount =" + this.$succeedCount.element;
        }
    }

    public f9d() {
        this(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r5v10. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r1v7. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Type inference failed for: r1v12, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0120, code lost:
        if (r3 == r4) goto L_0x01cb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x01c9, code lost:
        if (r0 == r4) goto L_0x01cb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:?, code lost:
        return r4;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0128  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x013b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object n(com.oplus.aiunit.vision.f9d r23, android.content.Context r24, com.oplus.aiunit.vision.gxc.b r25, java.lang.String r26, com.oplus.aiunit.vision.fue r27, java.lang.String r28, com.oplus.aiunit.vision.f9d.c.a r29, kotlin.coroutines.Continuation r30) {
        /*
        // Method dump skipped, instructions count: 471
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f9d.n(com.oplus.aiunit.vision.f9d, android.content.Context, com.oplus.aiunit.vision.gxc$b, java.lang.String, com.oplus.aiunit.vision.fue, java.lang.String, com.oplus.aiunit.vision.f9d$c$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void o(Context context, ArrayList arrayList, Integer num) {
        boolean z;
        if (ps7.j()) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (hh2.e(context)) {
                z = true;
                if (z || (num != null && num.intValue() == 2)) {
                    kg8.K("MoveFileOperation", "addCardCaseTypeToEntryIfNeed, not need add, isCardCaseOpen = " + z + ", srcPageType = " + num, null);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    zj1 zj1 = (zj1) it.next();
                    String str = zj1.d;
                    Intrinsics.checkNotNullExpressionValue(str, "mFilePath");
                    if (w63.d(str)) {
                        zj1.p = -1;
                    } else {
                        String str2 = zj1.n;
                        Intrinsics.checkNotNullExpressionValue(str2, "mTargetFilePath");
                        if (w63.d(str2)) {
                            zj1.p = 0;
                        }
                    }
                }
                return;
            }
        }
        z = false;
        if (z) {
        }
        kg8.K("MoveFileOperation", "addCardCaseTypeToEntryIfNeed, not need add, isCardCaseOpen = " + z + ", srcPageType = " + num, null);
    }

    public static String p(ArrayList arrayList) {
        Object obj;
        String str;
        boolean z;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            String str2 = ((zj1) obj).n;
            if (str2 == null || str2.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                break;
            }
        }
        zj1 zj1 = (zj1) obj;
        if (zj1 == null || (str = zj1.n) == null) {
            return null;
        }
        String str3 = tt7.c;
        Intrinsics.checkNotNullExpressionValue(str3, "separator");
        String substring = str.substring(0, StringsKt__StringsKt.lastIndexOf$default(str, str3, 0, false, 6, (Object) null));
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        if (!d61.c(substring)) {
            kg8.e("MoveFileOperation", "moveToNewAlbum, target dir is not exist then create target file dir.", null);
            pv7.s(substring);
        }
        return substring;
    }

    public static ArrayList v(String str, fue fue, String str2, List list, ArrayList arrayList) {
        Cursor cursor = null;
        if (list != null) {
            if (zt4.f13129a == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            boolean z = z8d.d;
            ArrayList arrayList2 = new ArrayList();
            if (list.isEmpty()) {
                kg8.K("MoveFileHelper", "loadBackupEntryByIds, cShotMediaItemList is empty!", null);
            } else {
                try {
                    return z8d.b(fue, str, str2, list);
                } catch (Exception e) {
                    kg8.M("MoveFileHelper", e);
                }
            }
            return arrayList2;
        } else if (arrayList == null) {
            return null;
        } else {
            if (zt4.f13129a == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            boolean z2 = z8d.d;
            ArrayList arrayList3 = new ArrayList();
            try {
                if (arrayList.isEmpty()) {
                    kg8.K("MoveFileHelper", "loadBackupEntryByIds, galleryIds is empty!", null);
                } else {
                    try {
                        cursor = z8d.c(arrayList);
                        arrayList3 = z8d.a(cursor, str, fue, str2);
                    } catch (Exception e2) {
                        kg8.M("MoveFileHelper", e2);
                    }
                }
                return arrayList3;
            } finally {
                yfa.a(cursor);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ev7
    public final z3j a(List<fue> list, String str, fue fue, String str2, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(list, "paths");
        return r(list, str, null, null, str2);
    }

    @Override // com.oplus.aiunit.vision.ev7
    public final void b() {
        this.l = true;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public Pair<String, String> e() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public String f() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public boolean h() {
        return true;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public /* bridge */ /* synthetic */ Unit j() {
        t();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.oplus.gallery.foundation.util.storage.OplusEnvironment$StorageType] */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.oplus.gallery.foundation.util.storage.StorageLimitHelper$State] */
    public final z3j q(Context context, gxc.b bVar, String str, fue fue, String str2) {
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = OplusEnvironment.StorageType.PHONE_STORAGE;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = StorageLimitHelper.State.OK;
        Object unused = BuildersKt__BuildersKt.runBlocking$default(null, new c(this, context, bVar, str, fue, str2, intRef, new z8d(context, 0, new wj8(objectRef, objectRef2)), null), 1, null);
        kg8.c("MoveFileOperation", 3, new d(intRef));
        return new z3j(0, intRef.element, 0, 0, (OplusEnvironment.StorageType) objectRef.element, (StorageLimitHelper.State) objectRef2.element, false, 0, 0, 0, 973);
    }

    /* JADX WARNING: Removed duplicated region for block: B:44:0x011a A[Catch: Exception -> 0x00ad, all -> 0x00aa, TryCatch #0 {Exception -> 0x00ad, blocks: (B:6:0x0049, B:7:0x0052, B:9:0x0058, B:11:0x0066, B:14:0x008a, B:16:0x00a3, B:23:0x00b0, B:25:0x00bb, B:26:0x00c2, B:29:0x00d9, B:35:0x00f7, B:37:0x0106, B:39:0x010d, B:42:0x0114, B:44:0x011a, B:46:0x0121, B:49:0x012a, B:51:0x0135, B:53:0x0139, B:57:0x015c, B:59:0x0166, B:62:0x0170, B:65:0x0188, B:66:0x018b), top: B:74:0x0049, outer: #1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0128  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x015c A[Catch: Exception -> 0x00ad, all -> 0x00aa, TRY_ENTER, TryCatch #0 {Exception -> 0x00ad, blocks: (B:6:0x0049, B:7:0x0052, B:9:0x0058, B:11:0x0066, B:14:0x008a, B:16:0x00a3, B:23:0x00b0, B:25:0x00bb, B:26:0x00c2, B:29:0x00d9, B:35:0x00f7, B:37:0x0106, B:39:0x010d, B:42:0x0114, B:44:0x011a, B:46:0x0121, B:49:0x012a, B:51:0x0135, B:53:0x0139, B:57:0x015c, B:59:0x0166, B:62:0x0170, B:65:0x0188, B:66:0x018b), top: B:74:0x0049, outer: #1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0164  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0186 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.z3j r(java.util.List<com.oplus.aiunit.vision.fue> r33, java.lang.String r34, com.oplus.aiunit.vision.fue r35, java.lang.Integer r36, java.lang.String r37) {
        /*
        // Method dump skipped, instructions count: 469
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f9d.r(java.util.List, java.lang.String, com.oplus.aiunit.vision.fue, java.lang.Integer, java.lang.String):com.oplus.aiunit.vision.z3j");
    }

    public abstract void s();

    public final z3j u(Context context, z3j z3j, int i, int i2) {
        z3j z3j2;
        if (z3j.b > 0) {
            s();
            z8d.k(context);
        }
        if (this.l) {
            this.l = false;
            return new z3j(6, z3j.b, 0, 0, null, null, false, 0, 0, 0, 1020);
        }
        int i3 = z3j.b;
        if (i != i3 && z3j.f != StorageLimitHelper.State.OK) {
            return new z3j(4, 0, 0, 0, null, null, false, 0, 0, 0, AnalyticsListener.EVENT_VIDEO_INPUT_FORMAT_CHANGED);
        }
        if (i > i3) {
            z3j2 = new z3j(3, 0, 0, i - i3, null, null, false, 0, 0, 0, 1014);
        } else if (i2 != 0) {
            return new z3j(2, i2, 0, 0, null, null, false, 0, 0, 0, 1020);
        } else {
            z3j2 = new z3j(0, i3, 0, 0, null, null, false, 0, 0, 0, 1020);
        }
        return z3j2;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f9d(boolean z, Map<String, ? extends Object> map, Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        super(z, map, function2, null);
        Intrinsics.checkNotNullParameter(map, "paramMap");
        this.i = new ArrayList<>();
        this.j = new mdi();
    }

    public /* synthetic */ f9d(int i) {
        this(false, new HashMap(), null);
    }

    @Override // com.oplus.aiunit.vision.fy2
    public void cancel() {
    }

    public void t() {
    }
}
