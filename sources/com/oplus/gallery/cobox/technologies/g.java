package com.oplus.gallery.cobox.technologies;

import com.oplus.aiunit.vision.vyl;
import com.oplus.gallery.cobox.technologies.ImageRenderingScope;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* compiled from: ImageOutlinePass.kt */
/* loaded from: classes8.dex */
public final class g extends Lambda implements Function0<String> {
    final /* synthetic */ f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g(f fVar) {
        super(0);
        this.this$0 = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        f fVar = this.this$0;
        fVar.getClass();
        KProperty<?> kProperty = f.G[5];
        float u = this.this$0.u();
        vyl t = this.this$0.t();
        return "[onCheckRenderNecessary] ignore, invalid outline config, outlineMode=" + ((ImageRenderingScope.OutlineMode) fVar.A.getValue(fVar, kProperty)) + ", outlineWidth=" + u + ", outlineMask=" + t;
    }
}
