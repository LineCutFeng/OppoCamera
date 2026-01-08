package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.portraitblur.PortraitBlurSection;
import com.oplus.gallery.photoeditor.widget.RuleScrollerView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class sjh implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PortraitBlurSection f9958a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;

    public /* synthetic */ sjh(float f, int i, PortraitBlurSection portraitBlurSection) {
        this.f9958a = portraitBlurSection;
        this.b = f;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        doj doj = PortraitBlurSection.C;
        PortraitBlurSection portraitBlurSection = this.f9958a;
        Intrinsics.checkNotNullParameter(portraitBlurSection, "this$0");
        RuleScrollerView ruleScrollerView = portraitBlurSection.q;
        if (ruleScrollerView != null) {
            ruleScrollerView.setEnabled(true);
            int i = this.c;
            ruleScrollerView.setDefaultIndex(i);
            ruleScrollerView.setCurrentValue(i);
        }
        portraitBlurSection.y0(this.b);
    }
}
