package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SharedAlbumTimelineViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$downloadOriginIfStorageSpaceEnough$1", f = "SharedAlbumTimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSharedAlbumTimelineViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumTimelineViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumTimelineViewModel$downloadOriginIfStorageSpaceEnough$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1218:1\n1#2:1219\n*E\n"})
/* loaded from: classes10.dex */
public final class chk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Set<fue> $paths;
    int label;
    final /* synthetic */ SharedAlbumTimelineViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public chk(Set<fue> set, SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel, Continuation<? super chk> continuation) {
        super(2, continuation);
        this.$paths = set;
        this.this$0 = sharedAlbumTimelineViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new chk(this.$paths, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Iterator<T> it = this.$paths.iterator();
            long j2 = 0;
            while (true) {
                nik nik = null;
                if (!it.hasNext()) {
                    break;
                }
                MediaObject g = j45.g((fue) it.next());
                if (g instanceof nik) {
                    nik = (nik) g;
                }
                if (nik != null) {
                    j = nik.k;
                } else {
                    j = 0;
                }
                j2 += j;
            }
            boolean f = StorageLimitHelper.f(OplusEnvironment.StorageType.PHONE_STORAGE, rml.b + j2);
            kg8.e("SharedAlbumTimelineViewModel", "downloadOriginIfStorageSpaceEnough totalSize = " + j2 + " ,hasEnoughStorageSpace = " + f, null);
            if (f) {
                SharedAlbumTimelineViewModel.V(this.this$0, this.$paths);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((chk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
