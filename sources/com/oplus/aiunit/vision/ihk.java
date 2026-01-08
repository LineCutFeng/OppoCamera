package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel;
import java.util.Collection;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SharedAlbumTimelineViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$trackPageSelectModelClick$1", f = "SharedAlbumTimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSharedAlbumTimelineViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumTimelineViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumTimelineViewModel$trackPageSelectModelClick$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1218:1\n1774#2,4:1219\n*S KotlinDebug\n*F\n+ 1 SharedAlbumTimelineViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumTimelineViewModel$trackPageSelectModelClick$1\n*L\n280#1:1219,4\n*E\n"})
/* loaded from: classes10.dex */
public final class ihk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $button;
    final /* synthetic */ Set<fue> $selected;
    int label;
    final /* synthetic */ SharedAlbumTimelineViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ihk(Set<fue> set, SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel, String str, Continuation<? super ihk> continuation) {
        super(2, continuation);
        this.$selected = set;
        this.this$0 = sharedAlbumTimelineViewModel;
        this.$button = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ihk(this.$selected, this.this$0, this.$button, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Set<fue> set = this.$selected;
            int i2 = 0;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                int i3 = 0;
                for (fue fue : set) {
                    MediaObject g = j45.g(fue);
                    Intrinsics.checkNotNull(g, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.item.MediaItem");
                    if (((qlc) g).G() == 3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z && (i3 = i3 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
                i = i3;
            } else {
                i = 0;
            }
            int size = this.$selected.size() - i;
            SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel = this.this$0;
            String str = sharedAlbumTimelineViewModel.f15457a;
            SharedAlbumResponse J = sharedAlbumTimelineViewModel.J();
            if (J != null) {
                i2 = J.getType();
            }
            String str2 = this.$button;
            Intrinsics.checkNotNullParameter(str, "albumId");
            Intrinsics.checkNotNullParameter(str2, "button");
            ynm.c(kom.b, "2006021013", "2006021", null, false, new qhk(str, i2, str2, size, i), 12);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ihk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
