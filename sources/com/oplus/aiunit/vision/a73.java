package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.card.CardInstructionSelectorAdapter;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class a73 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CardInstructionSelectorAdapter.SelectorHolder f1811a;
    public final /* synthetic */ CardInstructionSelectorAdapter.Selector b;
    public final /* synthetic */ CardInstructionSelectorAdapter c;

    public /* synthetic */ a73(CardInstructionSelectorAdapter.SelectorHolder selectorHolder, CardInstructionSelectorAdapter.Selector selector, CardInstructionSelectorAdapter cardInstructionSelectorAdapter) {
        this.f1811a = selectorHolder;
        this.b = selector;
        this.c = cardInstructionSelectorAdapter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CardInstructionSelectorAdapter.SelectorHolder.dealRadioGroupClickEvents$lambda$1$lambda$0(this.f1811a, this.b, this.c, view);
    }
}
