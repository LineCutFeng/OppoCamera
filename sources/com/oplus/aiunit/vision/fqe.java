package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.sharepage.GalleryShareDialog;
import com.oplus.gallery.sharepage.sendbyapp.PagerSendByAppsFragment;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PagerSendByAppsFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.sendbyapp.PagerSendByAppsFragment$operationClickTrackSendShare$1", f = "PagerSendByAppsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class fqe extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $packageName;
    int label;
    final /* synthetic */ PagerSendByAppsFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fqe(PagerSendByAppsFragment pagerSendByAppsFragment, String str, Continuation<? super fqe> continuation) {
        super(2, continuation);
        this.this$0 = pagerSendByAppsFragment;
        this.$packageName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new fqe(this.this$0, this.$packageName, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TrackCallerEntry trackCallerEntry;
        String str;
        String str2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            PagerSendByAppsFragment pagerSendByAppsFragment = this.this$0;
            GalleryShareDialog galleryShareDialog = pagerSendByAppsFragment.E;
            String str3 = null;
            if (galleryShareDialog != null) {
                trackCallerEntry = galleryShareDialog.y;
            } else {
                trackCallerEntry = null;
            }
            q6k q6k = pagerSendByAppsFragment.H;
            if (q6k == null || q6k.f == null) {
                Intrinsics.checkNotNullParameter("0", "transcodingStatus");
                Intrinsics.checkNotNullParameter("", "durationStatus");
            }
            q6k q6k2 = this.this$0.H;
            if (q6k2 == null || q6k2.g == null) {
                Intrinsics.checkNotNullParameter("0", "transcodingStatus");
                Intrinsics.checkNotNullParameter("", "durationStatus");
            }
            lsj<fue> lsj = this.this$0.F;
            if (lsj == null) {
                return Unit.INSTANCE;
            }
            AtomicInteger atomicInteger = lsj.h;
            Set<fue> h = lsj.h(false);
            int size = h.size();
            int h2 = z1n.h(h);
            int i = size - h2;
            String str4 = this.$packageName;
            if (trackCallerEntry != null) {
                str = trackCallerEntry.getTrackAlbumPageInfo();
            } else {
                str = null;
            }
            if (trackCallerEntry != null) {
                str2 = trackCallerEntry.getCurrentAlbumName();
            } else {
                str2 = null;
            }
            if (trackCallerEntry != null) {
                str3 = trackCallerEntry.getPath();
            }
            fn0.g(null, null, "1", str2, str3, str, String.valueOf(h2), String.valueOf(i), str4, null, null, 7175);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((fqe) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
