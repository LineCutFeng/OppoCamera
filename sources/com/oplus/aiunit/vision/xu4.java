package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CopyFileOperation.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.CopyFileOperation$checkNormalQuickImage$4", f = "CopyFileOperation.kt", i = {}, l = {Downloads.Impl.STATUS_FILE_ERROR}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCopyFileOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CopyFileOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/CopyFileOperation$checkNormalQuickImage$4\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,663:1\n1855#2:664\n1856#2:666\n1#3:665\n*S KotlinDebug\n*F\n+ 1 CopyFileOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/CopyFileOperation$checkNormalQuickImage$4\n*L\n496#1:664\n496#1:666\n*E\n"})
/* loaded from: classes8.dex */
public final class xu4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bucketId;
    final /* synthetic */ Function2<Boolean, ArrayList<zj1>, Unit> $callback;
    final /* synthetic */ ArrayList<Integer> $quickMediaIdList;
    final /* synthetic */ String $targetAlbumName;
    final /* synthetic */ fue $targetAlbumPath;
    int label;
    final /* synthetic */ uu4 this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.util.ArrayList<com.oplus.aiunit.vision.zj1>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xu4(uu4 uu4, ArrayList<Integer> arrayList, String str, fue fue, String str2, Function2<? super Boolean, ? super ArrayList<zj1>, Unit> function2, Continuation<? super xu4> continuation) {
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
        return new xu4(this.this$0, this.$quickMediaIdList, this.$targetAlbumName, this.$targetAlbumPath, this.$bucketId, this.$callback, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0020  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x008a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 1
            if (r1 == 0) goto L_0x0017
            if (r1 != r2) goto L_0x000f
            kotlin.ResultKt.throwOnFailure(r9)
            goto L_0x002b
        L_0x000f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0017:
            kotlin.ResultKt.throwOnFailure(r9)
        L_0x001a:
            com.oplus.aiunit.vision.uu4 r9 = r8.this$0
            boolean r9 = r9.i
            if (r9 != 0) goto L_0x00e5
            r8.label = r2
            r3 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r3, r8)
            if (r9 != r0) goto L_0x002b
            return r0
        L_0x002b:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.oplus.aiunit.vision.uu4 r3 = r8.this$0
            com.oplus.aiunit.vision.mdi r3 = r3.q
            java.util.ArrayList<java.lang.Integer> r4 = r8.$quickMediaIdList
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
            r1.add(r4)
            goto L_0x004a
        L_0x0068:
            com.oplus.aiunit.vision.fue r4 = r4.b
            if (r4 == 0) goto L_0x004a
            java.lang.String r4 = r4.b
            if (r4 == 0) goto L_0x004a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r4 = java.lang.Integer.parseInt(r4)
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4)
            boolean r4 = r9.add(r4)
            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            goto L_0x004a
        L_0x0083:
            boolean r3 = r9.isEmpty()
            r3 = r3 ^ r2
            if (r3 == 0) goto L_0x001a
            com.oplus.aiunit.vision.uu4 r3 = r8.this$0
            java.lang.String r4 = r8.$targetAlbumName
            com.oplus.aiunit.vision.fue r5 = r8.$targetAlbumPath
            java.lang.String r6 = r8.$bucketId
            r3.getClass()
            r3 = 0
            java.util.ArrayList r9 = com.oplus.aiunit.vision.uu4.x(r4, r5, r6, r3, r9)
            int r4 = r1.size()
            if (r4 != 0) goto L_0x00bf
            kotlin.jvm.functions.Function2<java.lang.Boolean, java.util.ArrayList<com.oplus.aiunit.vision.zj1>, kotlin.Unit> r0 = r8.$callback
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            com.oplus.aiunit.vision.uu4 r4 = r8.this$0
            com.oplus.aiunit.vision.gxc$b r5 = new com.oplus.aiunit.vision.gxc$b
            r5.<init>(r9, r3)
            java.util.ArrayList r2 = r4.q(r5, r2)
            r0.invoke(r1, r2)
            if (r9 == 0) goto L_0x00b9
            r9.clear()
        L_0x00b9:
            java.util.ArrayList<java.lang.Integer> r8 = r8.$quickMediaIdList
            r8.clear()
            goto L_0x00e5
        L_0x00bf:
            if (r9 == 0) goto L_0x001a
            kotlin.jvm.functions.Function2<java.lang.Boolean, java.util.ArrayList<com.oplus.aiunit.vision.zj1>, kotlin.Unit> r4 = r8.$callback
            r5 = 0
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            com.oplus.aiunit.vision.uu4 r6 = r8.this$0
            com.oplus.aiunit.vision.gxc$b r7 = new com.oplus.aiunit.vision.gxc$b
            r7.<init>(r9, r3)
            java.util.ArrayList r3 = r6.q(r7, r2)
            r4.invoke(r5, r3)
            r9.clear()
            java.util.ArrayList<java.lang.Integer> r9 = r8.$quickMediaIdList
            r9.clear()
            java.util.ArrayList<java.lang.Integer> r9 = r8.$quickMediaIdList
            r9.addAll(r1)
            goto L_0x001a
        L_0x00e5:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xu4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xu4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
