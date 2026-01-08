package com.oplus.aiunit.vision;

import android.graphics.RenderNode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ItemDragHelper.kt */
/* loaded from: classes8.dex */
public final class gbb extends Lambda implements Function0<RenderNode> {
    public static final gbb INSTANCE = new gbb();

    public gbb() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final RenderNode invoke() {
        RenderNode renderNode = new RenderNode("draggingBmpRenderNode");
        renderNode.setForceDarkAllowed(false);
        return renderNode;
    }
}
