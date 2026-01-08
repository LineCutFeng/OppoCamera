package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ShareInnerViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel$operationClickTrackSendShare$1", f = "ShareInnerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class w7k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $packageName;
    int label;
    final /* synthetic */ ShareInnerViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w7k(ShareInnerViewModel shareInnerViewModel, String str, Continuation<? super w7k> continuation) {
        super(2, continuation);
        this.this$0 = shareInnerViewModel;
        this.$packageName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new w7k(this.this$0, this.$packageName, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Set<fue> selectedItems = this.this$0.getSelectedItems();
            if (selectedItems.isEmpty()) {
                return Unit.INSTANCE;
            }
            int size = selectedItems.size();
            int h = z1n.h(selectedItems);
            int i = size - h;
            TrackCallerEntry trackCallerEntry = this.this$0.P;
            String str3 = null;
            if (trackCallerEntry != null) {
                str = trackCallerEntry.getTrackAlbumPageInfo();
            } else {
                str = null;
            }
            TrackCallerEntry trackCallerEntry2 = this.this$0.P;
            if (trackCallerEntry2 != null) {
                str2 = trackCallerEntry2.getCurrentAlbumName();
            } else {
                str2 = null;
            }
            TrackCallerEntry trackCallerEntry3 = this.this$0.P;
            if (trackCallerEntry3 != null) {
                str3 = trackCallerEntry3.getPath();
            }
            fn0.g(null, null, "1", str2, str3, str, String.valueOf(h), String.valueOf(i), this.$packageName, null, null, 7175);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((w7k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
