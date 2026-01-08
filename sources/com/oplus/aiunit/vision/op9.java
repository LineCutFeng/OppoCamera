package com.oplus.aiunit.vision;

import android.view.AttachedSurfaceControl;
import android.view.SurfaceControl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrImageController.kt */
/* loaded from: classes10.dex */
public final class op9 extends Lambda implements Function0<String> {
    final /* synthetic */ tp9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public op9(tp9 tp9) {
        super(0);
        this.this$0 = tp9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[onAttach] with surface:");
        SurfaceControl surfaceControl = this.this$0.b;
        int i = 0;
        sb.append(surfaceControl != null ? surfaceControl.hashCode() : 0);
        sb.append(", attachedSurfaceControl:");
        AttachedSurfaceControl attachedSurfaceControl = this.this$0.c;
        if (attachedSurfaceControl != null) {
            i = attachedSurfaceControl.hashCode();
        }
        sb.append(i);
        return sb.toString();
    }
}
