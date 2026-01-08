package com.oplus.aiunit.vision;

import android.content.pm.ResolveInfo;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.sharepage.GalleryShareDialog;
import com.oplus.gallery.sharepage.sendbynearby.SendByNearbyShare;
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

/* compiled from: SendByNearbyShare.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.sendbynearby.SendByNearbyShare$handleShareAction$2", f = "SendByNearbyShare.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ovj extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SendByNearbyShare this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ovj(SendByNearbyShare sendByNearbyShare, Continuation<? super ovj> continuation) {
        super(2, continuation);
        this.this$0 = sendByNearbyShare;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ovj(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        String str3;
        TrackCallerEntry trackCallerEntry;
        TrackCallerEntry trackCallerEntry2;
        TrackCallerEntry trackCallerEntry3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            lsj<fue> lsj = this.this$0.d;
            if (lsj == null) {
                return Unit.INSTANCE;
            }
            AtomicInteger atomicInteger = lsj.h;
            Set<fue> h = lsj.h(false);
            int size = h.size();
            int h2 = z1n.h(h);
            int i = size - h2;
            ResolveInfo resolveInfo = this.this$0.k;
            Intrinsics.checkNotNull(resolveInfo);
            String str4 = resolveInfo.activityInfo.packageName;
            GalleryShareDialog galleryShareDialog = this.this$0.c;
            if (galleryShareDialog == null || (trackCallerEntry3 = galleryShareDialog.y) == null) {
                str = null;
            } else {
                str = trackCallerEntry3.getTrackAlbumPageInfo();
            }
            GalleryShareDialog galleryShareDialog2 = this.this$0.c;
            if (galleryShareDialog2 == null || (trackCallerEntry2 = galleryShareDialog2.y) == null) {
                str2 = null;
            } else {
                str2 = trackCallerEntry2.getCurrentAlbumName();
            }
            GalleryShareDialog galleryShareDialog3 = this.this$0.c;
            if (galleryShareDialog3 == null || (trackCallerEntry = galleryShareDialog3.y) == null) {
                str3 = null;
            } else {
                str3 = trackCallerEntry.getPath();
            }
            fn0.g(null, null, "1", str2, str3, str, String.valueOf(h2), String.valueOf(i), str4, null, null, 7175);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ovj) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
