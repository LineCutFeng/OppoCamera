package com.oplus.aiunit.vision;

import com.oplus.support.dmp.aiask.AIAskContainer;
import com.oplus.support.dmp.aiask.widget.COUIAnimateTextView;

/* compiled from: AIAskContainer.kt */
/* loaded from: classes8.dex */
public final class x implements COUIAnimateTextView.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AIAskContainer f11917a;

    public x(AIAskContainer aIAskContainer) {
        this.f11917a = aIAskContainer;
    }

    @Override // com.oplus.support.dmp.aiask.widget.COUIAnimateTextView.c
    public final void onAnimationEnd() {
        boolean z;
        AIAskContainer aIAskContainer = this.f11917a;
        COUIAnimateTextView cOUIAnimateTextView = aIAskContainer.getMViewControl().f9531a.g;
        if (!cOUIAnimateTextView.w || cOUIAnimateTextView.getAnimatorStatus().booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            aIAskContainer.w();
        } else {
            aIAskContainer.z();
        }
        aIAskContainer.getMViewControl().f9531a.g.setText(wr4.k(aIAskContainer.getMViewModel().c.j));
    }

    @Override // com.oplus.support.dmp.aiask.widget.COUIAnimateTextView.c
    public final void onAnimationStart() {
        int i = AIAskContainer.B;
        this.f11917a.z();
    }
}
