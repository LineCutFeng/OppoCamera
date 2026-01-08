package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment;
import com.oplus.gallery.albumsetpage.map.DynamicMapCover;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MainTabAlbumSetFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment$initSdkAndTriggerCoverLoadIfNeed$1$1", f = "MainTabAlbumSetFragment.kt", i = {}, l = {1332, 1333}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class g4c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DynamicMapCover $it;
    int label;
    final /* synthetic */ MainTabAlbumSetFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g4c(DynamicMapCover dynamicMapCover, MainTabAlbumSetFragment mainTabAlbumSetFragment, Continuation<? super g4c> continuation) {
        super(2, continuation);
        this.$it = dynamicMapCover;
        this.this$0 = mainTabAlbumSetFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new g4c(this.$it, this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x005c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x001e
            if (r1 == r3) goto L_0x001a
            if (r1 != r2) goto L_0x0012
            kotlin.ResultKt.throwOnFailure(r7)
            goto L_0x0072
        L_0x0012:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x001a:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L_0x0067
        L_0x001e:
            kotlin.ResultKt.throwOnFailure(r7)
            com.oplus.gallery.albumsetpage.map.DynamicMapCover r7 = r6.$it
            com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment r1 = r6.this$0
            android.content.Context r1 = r1.getContext()
            if (r1 == 0) goto L_0x0030
            android.content.Context r1 = r1.getApplicationContext()
            goto L_0x0031
        L_0x0030:
            r1 = 0
        L_0x0031:
            if (r1 == 0) goto L_0x004b
            com.oplus.aiunit.vision.z7c r7 = r7.d()
            r7.getClass()
            java.lang.String r4 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            r7.a(r1)
            com.oplus.gallery.framework.abilities.map.IMapAbility r7 = r7.f12872a
            if (r7 == 0) goto L_0x004e
            boolean r7 = r7.J5()
            goto L_0x004f
        L_0x004b:
            r7.getClass()
        L_0x004e:
            r7 = 0
        L_0x004f:
            if (r7 == 0) goto L_0x005c
            java.lang.String r6 = "initSdkAndTriggerCoverLoadIfNeed, jump initSdkAndTriggerCoverLoad"
            java.lang.String r7 = "MainTabAlbumSetFragment"
            r0 = 3
            com.oplus.aiunit.vision.kg8.b(r7, r0, r6)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x005c:
            r6.label = r3
            r4 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r6)
            if (r7 != r0) goto L_0x0067
            return r0
        L_0x0067:
            com.oplus.gallery.albumsetpage.map.DynamicMapCover r7 = r6.$it
            r6.label = r2
            java.lang.Object r6 = r7.e(r3, r6)
            if (r6 != r0) goto L_0x0072
            return r0
        L_0x0072:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.g4c.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((g4c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
