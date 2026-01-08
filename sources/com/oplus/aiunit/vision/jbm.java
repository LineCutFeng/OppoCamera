package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.timelinepage.childview.TimelineEmptyView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TimelineEmptyView.kt */
@DebugMetadata(c = "com.oplus.gallery.timelinepage.childview.TimelineEmptyView$isShowPhoneCloneItem$2", f = "TimelineEmptyView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class jbm extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    int label;
    final /* synthetic */ TimelineEmptyView this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jbm(TimelineEmptyView timelineEmptyView, Continuation<? super jbm> continuation) {
        super(2, continuation);
        this.this$0 = timelineEmptyView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new jbm(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z2 = false;
            if (!((Boolean) ps7.X.getValue()).booleanValue() && !((Boolean) ps7.W.getValue()).booleanValue() && !((Boolean) ps7.k0.getValue()).booleanValue() && ((Boolean) ps7.j0.getValue()).booleanValue()) {
                TimelineEmptyView timelineEmptyView = this.this$0;
                Uri uri = TimelineEmptyView.t;
                if (Settings.System.getInt(timelineEmptyView.getContext().getContentResolver(), "super_powersave_mode_state", 0) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    Context context = this.this$0.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    if (voe.h(context, (String) y11.f.m.getValue()) && !this.this$0.j) {
                        z2 = true;
                    }
                }
            }
            return Boxing.boxBoolean(z2);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((jbm) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
