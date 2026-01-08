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
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.MoveFileOperation$checkQuickList$4", f = "MoveFileOperation.kt", i = {}, l = {309}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nMoveFileOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoveFileOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/MoveFileOperation$checkQuickList$4\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,440:1\n1855#2:441\n1856#2:443\n1#3:442\n*S KotlinDebug\n*F\n+ 1 MoveFileOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/MoveFileOperation$checkQuickList$4\n*L\n313#1:441\n313#1:443\n*E\n"})
/* loaded from: classes8.dex */
public final class c9d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bucketId;
    final /* synthetic */ Function1<ArrayList<zj1>, Unit> $callback;
    final /* synthetic */ ArrayList<Integer> $mediaIdList;
    final /* synthetic */ String $targetAlbumName;
    final /* synthetic */ fue $targetAlbumPath;
    int label;
    final /* synthetic */ f9d this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.ArrayList<com.oplus.aiunit.vision.zj1>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c9d(f9d f9d, ArrayList<Integer> arrayList, String str, fue fue, String str2, Function1<? super ArrayList<zj1>, Unit> function1, Continuation<? super c9d> continuation) {
        super(2, continuation);
        this.this$0 = f9d;
        this.$mediaIdList = arrayList;
        this.$targetAlbumName = str;
        this.$targetAlbumPath = fue;
        this.$bucketId = str2;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c9d(this.this$0, this.$mediaIdList, this.$targetAlbumName, this.$targetAlbumPath, this.$bucketId, this.$callback, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0020  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x008a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L_0x0017
            if (r1 != r2) goto L_0x000f
            kotlin.ResultKt.throwOnFailure(r8)
            goto L_0x002b
        L_0x000f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0017:
            kotlin.ResultKt.throwOnFailure(r8)
        L_0x001a:
            com.oplus.aiunit.vision.f9d r8 = r7.this$0
            boolean r8 = r8.l
            if (r8 != 0) goto L_0x00c8
            r7.label = r2
            r3 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r3, r7)
            if (r8 != r0) goto L_0x002b
            return r0
        L_0x002b:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.oplus.aiunit.vision.f9d r3 = r7.this$0
            com.oplus.aiunit.vision.mdi r3 = r3.j
            java.util.ArrayList<java.lang.Integer> r4 = r7.$mediaIdList
            r3.getClass()
            java.util.List r3 = com.oplus.aiunit.vision.mdi.g(r4)
            if (r3 == 0) goto L_0x0083
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L_0x004a:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0083
            java.lang.Object r4 = r3.next()
            com.oplus.aiunit.vision.qlc r4 = (com.oplus.aiunit.vision.qlc) r4
            boolean r5 = com.oplus.aiunit.vision.kr7.g(r4)
            if (r5 == 0) goto L_0x0068
            int r4 = r4.F()
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4)
            r8.add(r4)
            goto L_0x004a
        L_0x0068:
            com.oplus.aiunit.vision.fue r4 = r4.b
            if (r4 == 0) goto L_0x004a
            java.lang.String r4 = r4.b
            if (r4 == 0) goto L_0x004a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r4 = java.lang.Integer.parseInt(r4)
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4)
            boolean r4 = r1.add(r4)
            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            goto L_0x004a
        L_0x0083:
            boolean r3 = r1.isEmpty()
            r3 = r3 ^ r2
            if (r3 == 0) goto L_0x001a
            com.oplus.aiunit.vision.f9d r3 = r7.this$0
            java.lang.String r4 = r7.$targetAlbumName
            com.oplus.aiunit.vision.fue r5 = r7.$targetAlbumPath
            java.lang.String r6 = r7.$bucketId
            r3.getClass()
            r3 = 0
            java.util.ArrayList r1 = com.oplus.aiunit.vision.f9d.v(r4, r5, r6, r3, r1)
            int r3 = r8.size()
            if (r3 != 0) goto L_0x00b2
            if (r1 == 0) goto L_0x00a7
            kotlin.jvm.functions.Function1<java.util.ArrayList<com.oplus.aiunit.vision.zj1>, kotlin.Unit> r8 = r7.$callback
            r8.invoke(r1)
        L_0x00a7:
            if (r1 == 0) goto L_0x00ac
            r1.clear()
        L_0x00ac:
            java.util.ArrayList<java.lang.Integer> r7 = r7.$mediaIdList
            r7.clear()
            goto L_0x00c8
        L_0x00b2:
            if (r1 == 0) goto L_0x001a
            kotlin.jvm.functions.Function1<java.util.ArrayList<com.oplus.aiunit.vision.zj1>, kotlin.Unit> r3 = r7.$callback
            r3.invoke(r1)
            r1.clear()
            java.util.ArrayList<java.lang.Integer> r1 = r7.$mediaIdList
            r1.clear()
            java.util.ArrayList<java.lang.Integer> r1 = r7.$mediaIdList
            r1.addAll(r8)
            goto L_0x001a
        L_0x00c8:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.c9d.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((c9d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
