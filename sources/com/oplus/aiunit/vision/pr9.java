package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrImageRendererCompatLHDR.kt */
/* loaded from: classes8.dex */
public final class pr9 extends Lambda implements Function0<String> {
    final /* synthetic */ or9<Object, Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pr9(or9<Object, Object> or9) {
        super(0);
        this.this$0 = or9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<isContentNotifyConditionValid>Renderer index ");
        sb.append(this.this$0.j);
        sb.append(", Content notify condition not valid hdrEffectActive rendererHdrImageEffectActive=");
        sb.append(this.this$0.t);
        sb.append(", contentReady:");
        sb.append(this.this$0.Q() != null);
        sb.append(", channel state:");
        IBrightenSession iBrightenSession = this.this$0.l;
        sb.append(iBrightenSession != null ? iBrightenSession.U2() : null);
        return sb.toString();
    }
}
