package com.oplus.aiunit.vision;

import android.view.Display;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SectionExt.kt */
/* loaded from: classes8.dex */
public final class jnj extends Lambda implements Function0<String> {
    final /* synthetic */ Display $display;
    final /* synthetic */ cla<PhotoFragment, PhotoViewModel> $this_switchActivityDisplayIfNeeded;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jnj(Display display, cla<PhotoFragment, PhotoViewModel> cla) {
        super(0);
        this.$display = display;
        this.$this_switchActivityDisplayIfNeeded = cla;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[switchActivityDisplayIfNeeded] switch to new display(name=" + this.$display.getName() + ", id=" + this.$display.getDisplayId() + "), args=" + this.$this_switchActivityDisplayIfNeeded.w1().getArguments();
    }
}
