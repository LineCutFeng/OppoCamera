package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BaseAlbumFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment$refreshCoverIfNeed$2", f = "BaseAlbumFragment.kt", i = {0}, l = {2466}, m = "invokeSuspend", n = {"vm"}, s = {"L$0"})
/* loaded from: classes8.dex */
public final class bm1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<fue> $paths;
    Object L$0;
    int label;
    final /* synthetic */ BaseAlbumFragment this$0;

    /* compiled from: BaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[refreshCoverIfNeed] cover is delete, restore default cover";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bm1(BaseAlbumFragment baseAlbumFragment, List<fue> list, Continuation<? super bm1> continuation) {
        super(2, continuation);
        this.this$0 = baseAlbumFragment;
        this.$paths = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new bm1(this.this$0, this.$paths, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0040  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L_0x001b
            if (r1 != r2) goto L_0x0013
            java.lang.Object r0 = r4.L$0
            com.oplus.gallery.business_lib.viewmodel.AlbumViewModel r0 = (com.oplus.gallery.business_lib.viewmodel.AlbumViewModel) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L_0x003a
        L_0x0013:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x001b:
            kotlin.ResultKt.throwOnFailure(r5)
            com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment r5 = r4.this$0
            com.oplus.gallery.business_lib.viewmodel.base.ListViewModel<Data extends com.oplus.gallery.business_lib.model.data.base.MediaObject, TViewData extends com.oplus.aiunit.vision.uln> r5 = r5.k0
            boolean r1 = r5 instanceof com.oplus.gallery.business_lib.viewmodel.AlbumViewModel
            r3 = 0
            if (r1 == 0) goto L_0x002a
            com.oplus.gallery.business_lib.viewmodel.AlbumViewModel r5 = (com.oplus.gallery.business_lib.viewmodel.AlbumViewModel) r5
            goto L_0x002b
        L_0x002a:
            r5 = r3
        L_0x002b:
            if (r5 == 0) goto L_0x003e
            r4.L$0 = r5
            r4.label = r2
            com.oplus.aiunit.vision.fue r1 = r5.H()
            if (r1 != r0) goto L_0x0038
            return r0
        L_0x0038:
            r0 = r5
            r5 = r1
        L_0x003a:
            r3 = r5
            com.oplus.aiunit.vision.fue r3 = (com.oplus.aiunit.vision.fue) r3
            r5 = r0
        L_0x003e:
            if (r3 == 0) goto L_0x0059
            java.util.List<com.oplus.aiunit.vision.fue> r4 = r4.$paths
            if (r4 == 0) goto L_0x004b
            boolean r4 = r4.contains(r3)
            if (r4 != r2) goto L_0x004b
            goto L_0x004c
        L_0x004b:
            r2 = 0
        L_0x004c:
            if (r2 == 0) goto L_0x0059
            r5.T()
            com.oplus.aiunit.vision.bm1$a r4 = com.oplus.aiunit.vision.bm1.a.INSTANCE
            java.lang.String r5 = "AlbumFragment"
            r0 = 3
            com.oplus.aiunit.vision.kg8.c(r5, r0, r4)
        L_0x0059:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bm1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((bm1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
