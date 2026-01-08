package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TileTask.kt */
/* loaded from: classes8.dex */
public final class z8m extends Lambda implements Function0<Bitmap> {
    final /* synthetic */ qja $it;
    final /* synthetic */ a9m this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z8m(a9m a9m, qja qja) {
        super(0);
        this.this$0 = a9m;
        this.$it = qja;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Bitmap invoke() {
        a9m a9m = this.this$0;
        dsa a2 = a9m.e.a(this.$it, a9m.g);
        if (a2 != null) {
            return a2.f;
        }
        return null;
    }
}
