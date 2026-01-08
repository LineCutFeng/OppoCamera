package com.oplus.aiunit.vision;

import android.content.pm.ResolveInfo;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.sharepage.sendbyapp.ResolverRecyclerAdapter;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ResolverRecyclerAdapter.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.sendbyapp.ResolverRecyclerAdapter$handleShareAction$2", f = "ResolverRecyclerAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class xwi extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ResolveInfo $resolveInfo;
    int label;
    final /* synthetic */ ResolverRecyclerAdapter this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xwi(ResolverRecyclerAdapter resolverRecyclerAdapter, ResolveInfo resolveInfo, Continuation<? super xwi> continuation) {
        super(2, continuation);
        this.this$0 = resolverRecyclerAdapter;
        this.$resolveInfo = resolveInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new xwi(this.this$0, this.$resolveInfo, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        String str3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            lsj<fue> lsj = this.this$0.j;
            if (lsj == null) {
                return Unit.INSTANCE;
            }
            AtomicInteger atomicInteger = lsj.h;
            Set<fue> h = lsj.h(false);
            int size = h.size();
            int h2 = z1n.h(h);
            int i = size - h2;
            String str4 = this.$resolveInfo.activityInfo.packageName;
            TrackCallerEntry trackCallerEntry = this.this$0.k;
            if (trackCallerEntry != null) {
                str = trackCallerEntry.getTrackAlbumPageInfo();
            } else {
                str = null;
            }
            TrackCallerEntry trackCallerEntry2 = this.this$0.k;
            if (trackCallerEntry2 != null) {
                str2 = trackCallerEntry2.getCurrentAlbumName();
            } else {
                str2 = null;
            }
            TrackCallerEntry trackCallerEntry3 = this.this$0.k;
            if (trackCallerEntry3 != null) {
                str3 = trackCallerEntry3.getPath();
            } else {
                str3 = null;
            }
            fn0.g(null, null, "1", str2, str3, str, String.valueOf(h2), String.valueOf(i), str4, null, null, 7175);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xwi) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
