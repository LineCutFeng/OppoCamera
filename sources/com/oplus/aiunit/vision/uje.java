package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.appcompat.app.AlertDialog;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.basebiz.R$string;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OrigDownloadTask.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.fileprocessor.origdownload.OrigDownloadTask$initProgressDialog$1$3$1", f = "OrigDownloadTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class uje extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ qje this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uje(qje qje, Continuation<? super uje> continuation) {
        super(2, continuation);
        this.this$0 = qje;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        uje uje = new uje(this.this$0, continuation);
        uje.L$0 = obj;
        return uje;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Activity activity = this.this$0.o.get();
            if (activity == null) {
                kg8.K("OrigDownloadTask", "ProgressUpdateListener, activity is null ,return", null);
                return Unit.INSTANCE;
            }
            qje qje = this.this$0;
            czk czk = qje.m;
            List<wt5> f = qje.f();
            Intrinsics.checkNotNullParameter(activity, "context");
            Intrinsics.checkNotNullParameter(f, "downloadItems");
            int i2 = 0;
            int i3 = 0;
            for (wt5 wt5 : f) {
                if (t0d.j(wt5.b)) {
                    i3++;
                } else {
                    i2++;
                }
            }
            if (i2 == 0) {
                i = R$string.base_original_photo_downloading;
            } else if (i3 == 0) {
                i = R$string.base_original_video_downloading;
            } else {
                i = R$string.base_original_photo_and_video_downloading;
            }
            String string = activity.getResources().getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            czk.getClass();
            Intrinsics.checkNotNullParameter(string, NotificationCompat.CATEGORY_MESSAGE);
            h6i h6i = czk.b;
            AlertDialog alertDialog = h6i.b;
            if (alertDialog != null) {
                alertDialog.setTitle(string);
            }
            h6i.f10411a.j(string);
            czk czk2 = this.this$0.m;
            if (!czk2.b.f()) {
                czk2.f3062a.sendEmptyMessage(3);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((uje) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
