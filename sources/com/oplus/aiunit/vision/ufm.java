package com.oplus.aiunit.vision;

import android.os.Handler;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineView.kt */
/* loaded from: classes8.dex */
public final class ufm extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ TimelineView this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ufm(TimelineView timelineView) {
        super(1);
        this.this$0 = timelineView;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        if (z) {
            Handler handler = this.this$0.getHandler();
            if (handler != null) {
                handler.removeCallbacks(this.this$0.T);
                return;
            }
            return;
        }
        Handler handler2 = this.this$0.getHandler();
        if (handler2 != null) {
            handler2.postDelayed(this.this$0.T, 2000);
        }
    }
}
