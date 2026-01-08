package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.photoeditor.editingvvm.component.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ModelInterceptors.kt */
/* loaded from: classes10.dex */
public final class e2d extends Lambda implements Function0<Unit> {
    final /* synthetic */ hca.a<Bundle, Unit> $chain;
    final /* synthetic */ f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e2d(f fVar, hca.a<Bundle, Unit> aVar) {
        super(0);
        this.this$0 = fVar;
        this.$chain = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        f.b(this.this$0, this.$chain);
    }
}
