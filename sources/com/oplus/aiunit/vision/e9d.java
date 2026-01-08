package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MoveFileOperation.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.MoveFileOperation$checkQuickList$7", f = "MoveFileOperation.kt", i = {0}, l = {351}, m = "invokeSuspend", n = {"newCShotMediaIdList"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nMoveFileOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoveFileOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/MoveFileOperation$checkQuickList$7\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,440:1\n1855#2,2:441\n1#3:443\n*S KotlinDebug\n*F\n+ 1 MoveFileOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/MoveFileOperation$checkQuickList$7\n*L\n353#1:441,2\n*E\n"})
/* loaded from: classes8.dex */
public final class e9d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bucketId;
    final /* synthetic */ ArrayList<Integer> $cShotMediaIdList;
    final /* synthetic */ Function1<ArrayList<zj1>, Unit> $callback;
    final /* synthetic */ String $targetAlbumName;
    final /* synthetic */ fue $targetAlbumPath;
    Object L$0;
    int label;
    final /* synthetic */ f9d this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.ArrayList<com.oplus.aiunit.vision.zj1>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e9d(f9d f9d, ArrayList<Integer> arrayList, String str, fue fue, String str2, Function1<? super ArrayList<zj1>, Unit> function1, Continuation<? super e9d> continuation) {
        super(2, continuation);
        this.this$0 = f9d;
        this.$cShotMediaIdList = arrayList;
        this.$targetAlbumName = str;
        this.$targetAlbumPath = fue;
        this.$bucketId = str2;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new e9d(this.this$0, this.$cShotMediaIdList, this.$targetAlbumName, this.$targetAlbumPath, this.$bucketId, this.$callback, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x006f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L_0x001b
            if (r1 != r2) goto L_0x0013
            java.lang.Object r1 = r5.L$0
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            kotlin.ResultKt.throwOnFailure(r6)
            goto L_0x0036
        L_0x0013:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x001b:
            kotlin.ResultKt.throwOnFailure(r6)
        L_0x001e:
            com.oplus.aiunit.vision.f9d r6 = r5.this$0
            boolean r6 = r6.l
            if (r6 != 0) goto L_0x0091
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r5.L$0 = r1
            r5.label = r2
            r3 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r3, r5)
            if (r6 != r0) goto L_0x0036
            return r0
        L_0x0036:
            com.oplus.aiunit.vision.f9d r6 = r5.this$0
            com.oplus.aiunit.vision.mdi r6 = r6.j
            java.util.ArrayList<java.lang.Integer> r3 = r5.$cShotMediaIdList
            r6.getClass()
            java.util.List r6 = com.oplus.aiunit.vision.mdi.g(r3)
            if (r6 == 0) goto L_0x0069
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L_0x004b:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L_0x0069
            java.lang.Object r3 = r6.next()
            com.oplus.aiunit.vision.qlc r3 = (com.oplus.aiunit.vision.qlc) r3
            boolean r4 = com.oplus.aiunit.vision.kr7.g(r3)
            if (r4 == 0) goto L_0x004b
            int r3 = r3.F()
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
            r1.add(r3)
            goto L_0x004b
        L_0x0069:
            int r6 = r1.size()
            if (r6 != 0) goto L_0x001e
            com.oplus.aiunit.vision.f9d r6 = r5.this$0
            java.lang.String r0 = r5.$targetAlbumName
            com.oplus.aiunit.vision.fue r1 = r5.$targetAlbumPath
            java.lang.String r2 = r5.$bucketId
            java.util.ArrayList r6 = r6.k
            r3 = 0
            java.util.ArrayList r6 = com.oplus.aiunit.vision.f9d.v(r0, r1, r2, r6, r3)
            if (r6 == 0) goto L_0x0085
            kotlin.jvm.functions.Function1<java.util.ArrayList<com.oplus.aiunit.vision.zj1>, kotlin.Unit> r0 = r5.$callback
            r0.invoke(r6)
        L_0x0085:
            com.oplus.aiunit.vision.f9d r6 = r5.this$0
            java.util.ArrayList<java.lang.Integer> r6 = r6.i
            r6.clear()
            java.util.ArrayList<java.lang.Integer> r5 = r5.$cShotMediaIdList
            r5.clear()
        L_0x0091:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.e9d.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((e9d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
