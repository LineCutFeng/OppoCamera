package com.oplus.aiunit.vision;

import android.os.Handler;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TileTaskDispatcher.kt */
/* loaded from: classes8.dex */
public final class c9m extends Lambda implements Function0<Unit> {
    final /* synthetic */ d9m this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c9m(d9m d9m) {
        super(0);
        this.this$0 = d9m;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        d9m d9m = this.this$0;
        Handler handler = d9m.e;
        b21 b21 = d9m.d;
        if (handler != null) {
            handler.removeCallbacks(b21);
        }
        Handler handler2 = d9m.e;
        if (handler2 != null) {
            handler2.post(b21);
        }
        d9m.f = null;
    }
}
