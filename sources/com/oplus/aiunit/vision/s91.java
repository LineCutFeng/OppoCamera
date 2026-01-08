package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.q91;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ContentFactory.kt */
/* loaded from: classes8.dex */
public final class s91 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Drawable $drawable;
    final /* synthetic */ q91 this$0;
    final /* synthetic */ q91.d this$1;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s91(q91 q91, q91.d dVar, Drawable drawable) {
        super(0);
        this.this$0 = q91;
        this.this$1 = dVar;
        this.$drawable = drawable;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        q91.d(this.this$0, this.this$1.b, this.$drawable);
    }
}
