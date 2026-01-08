package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.border.BorderSection;
import com.oplus.gallery.photoeditor.editingvvm.border.caption.CaptionTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BorderSection.kt */
/* loaded from: classes10.dex */
public final class l92 extends Lambda implements Function0<Unit> {
    final /* synthetic */ BorderSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l92(BorderSection borderSection) {
        super(0);
        this.this$0 = borderSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        BorderSection borderSection = this.this$0;
        doj doj = BorderSection.z;
        han.e(borderSection.j, "PreviewVM/ReplyRender", new Object[0]);
        CaptionTextView captionTextView = this.this$0.v;
        if (captionTextView != null) {
            captionTextView.invalidate();
        }
    }
}
