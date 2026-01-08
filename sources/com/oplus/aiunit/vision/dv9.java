package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.ui.toolbar.behavior.HeaderTipScrollBehavior;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HeaderTipScrollBehavior.kt */
/* loaded from: classes10.dex */
public final class dv9 extends Lambda implements Function0<String> {
    final /* synthetic */ int $firstChildLocationY;
    final /* synthetic */ HeaderTipScrollBehavior this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dv9(int i, HeaderTipScrollBehavior headerTipScrollBehavior) {
        super(0);
        this.$firstChildLocationY = i;
        this.this$0 = headerTipScrollBehavior;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[startScrollAnima] firstChildLocationY=");
        sb.append(this.$firstChildLocationY);
        sb.append(" firstChildLocationInitY=");
        sb.append(this.this$0.g);
        sb.append(" toolBarY=");
        sb.append(this.this$0.h);
        sb.append(" headerTipHeight=");
        return kj1.a(sb, this.this$0.e, ' ');
    }
}
