package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pri;
import com.oplus.gallery.cobox.technologies.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageContentPass.kt */
/* loaded from: classes8.dex */
public final class xra extends Lambda implements Function0<String> {
    final /* synthetic */ pri.f $drawContext;
    final /* synthetic */ boolean $enableStencilTest;
    final /* synthetic */ c this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xra(pri.f fVar, c cVar, boolean z) {
        super(0);
        this.$drawContext = fVar;
        this.this$0 = cVar;
        this.$enableStencilTest = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        vyl h = this.$drawContext.a1().h();
        c cVar = this.this$0;
        c.a aVar = c.V;
        pri.l lVar = cVar.b;
        pri.c cVar2 = cVar.c;
        boolean z = this.$enableStencilTest;
        boolean booleanValue = ((Boolean) cVar.J.getValue(cVar, c.W[7])).booleanValue();
        int x = this.this$0.x();
        vyl y = this.this$0.y();
        Integer num = null;
        Integer valueOf = h != null ? Integer.valueOf(h.getWidth()) : null;
        if (h != null) {
            num = Integer.valueOf(h.getHeight());
        }
        StringBuilder sb = new StringBuilder("[onBeginRendering] viewport=");
        sb.append(lVar);
        sb.append(", clipBound=");
        sb.append(cVar2);
        sb.append(", enableStencilTest=");
        cm0.b(sb, z, "(disableMask=", booleanValue, ",maskId=");
        sb.append(x);
        sb.append(",overlayMask=");
        sb.append(y);
        sb.append(")target=");
        sb.append(valueOf);
        sb.append("x");
        sb.append(num);
        return sb.toString();
    }
}
