package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiFilterSheet.kt */
/* loaded from: classes10.dex */
public final class b40 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ int $id;
    final /* synthetic */ a40 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b40(a40 a40, int i, Bitmap bitmap) {
        super(0);
        this.this$0 = a40;
        this.$id = i;
        this.$bitmap = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        a40 a40 = this.this$0;
        a40.v = this.$id != 0;
        yyl yyl = new yyl(this.$bitmap);
        a40.d.d0(yyl);
        a40.c.b.f = yyl;
        a40.W();
    }
}
