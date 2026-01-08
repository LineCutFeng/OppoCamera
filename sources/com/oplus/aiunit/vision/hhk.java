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
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$startDownloadSharedOriginFiles$1", f = "SharedAlbumTimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSharedAlbumTimelineViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumTimelineViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumTimelineViewModel$startDownloadSharedOriginFiles$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1218:1\n1603#2,9:1219\n1855#2:1228\n1856#2:1230\n1612#2:1231\n1#3:1229\n*S KotlinDebug\n*F\n+ 1 SharedAlbumTimelineViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumTimelineViewModel$startDownloadSharedOriginFiles$1\n*L\n497#1:1219,9\n497#1:1228\n497#1:1230\n497#1:1231\n497#1:1229\n*E\n"})
/* loaded from: classes10.dex */
public final class hhk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $ignoreMobile;
    final /* synthetic */ Set<fue> $selected;
    int label;
    final /* synthetic */ SharedAlbumTimelineViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hhk(Set<fue> set, boolean z, SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel, Continuation<? super hhk> continuation) {
        super(2, continuation);
        this.$selected = set;
        this.$ignoreMobile = z;
        this.this$0 = sharedAlbumTimelineViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new hhk(this.$selected, this.$ignoreMobile, this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:69:0x0242  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x024b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
        // Method dump skipped, instructions count: 632
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hhk.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((hhk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
