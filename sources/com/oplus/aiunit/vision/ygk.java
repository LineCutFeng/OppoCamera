package com.oplus.aiunit.vision;

import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SharedAlbumTimelineViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$deleteSelectedFiles$1", f = "SharedAlbumTimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSharedAlbumTimelineViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumTimelineViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumTimelineViewModel$deleteSelectedFiles$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1218:1\n1603#2,9:1219\n1855#2:1228\n1856#2:1230\n1612#2:1231\n1#3:1229\n*S KotlinDebug\n*F\n+ 1 SharedAlbumTimelineViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumTimelineViewModel$deleteSelectedFiles$1\n*L\n472#1:1219,9\n472#1:1228\n472#1:1230\n472#1:1231\n472#1:1229\n*E\n"})
/* loaded from: classes10.dex */
public final class ygk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Set<fue> $selected;
    int label;
    final /* synthetic */ SharedAlbumTimelineViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ygk(SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel, Set<fue> set, Continuation<? super ygk> continuation) {
        super(2, continuation);
        this.this$0 = sharedAlbumTimelineViewModel;
        this.$selected = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ygk(this.this$0, this.$selected, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0014, code lost:
        if (r0.f8030a == true) goto L_0x0018;
     */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0069 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0034 A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            if (r0 != 0) goto L_0x0077
            kotlin.ResultKt.throwOnFailure(r6)
            com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel r6 = r5.this$0
            com.oplus.aiunit.vision.ofk r0 = r6.l
            r1 = 0
            if (r0 == 0) goto L_0x0017
            boolean r0 = r0.f8030a
            r2 = 1
            if (r0 != r2) goto L_0x0017
            goto L_0x0018
        L_0x0017:
            r2 = r1
        L_0x0018:
            if (r2 == 0) goto L_0x001d
            r6.a0()
        L_0x001d:
            com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager r6 = com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager.f14172a
            com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager$a r6 = r6.c()
            java.lang.String r6 = r6.b()
            java.util.Set<com.oplus.aiunit.vision.fue> r0 = r5.$selected
            com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel r5 = r5.this$0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x0034:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x006d
            java.lang.Object r3 = r0.next()
            com.oplus.aiunit.vision.fue r3 = (com.oplus.aiunit.vision.fue) r3
            com.oplus.gallery.business_lib.model.data.base.MediaObject r3 = com.oplus.aiunit.vision.j45.g(r3)
            boolean r4 = r3 instanceof com.oplus.aiunit.vision.nik
            if (r4 == 0) goto L_0x0066
            com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse r4 = r5.J()
            if (r4 == 0) goto L_0x0053
            boolean r4 = r4.getMaster()
            goto L_0x0054
        L_0x0053:
            r4 = r1
        L_0x0054:
            if (r4 != 0) goto L_0x0061
            r4 = r3
            com.oplus.aiunit.vision.nik r4 = (com.oplus.aiunit.vision.nik) r4
            java.lang.String r4 = r4.X
            boolean r4 = android.text.TextUtils.equals(r6, r4)
            if (r4 == 0) goto L_0x0066
        L_0x0061:
            com.oplus.aiunit.vision.nik r3 = (com.oplus.aiunit.vision.nik) r3
            java.lang.String r3 = r3.V
            goto L_0x0067
        L_0x0066:
            r3 = 0
        L_0x0067:
            if (r3 == 0) goto L_0x0034
            r2.add(r3)
            goto L_0x0034
        L_0x006d:
            com.oplus.gallery.business_lib.api.ISharedAlbumPageDM r5 = com.oplus.aiunit.vision.e01.k()
            r5.h(r2)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L_0x0077:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ygk.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ygk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
