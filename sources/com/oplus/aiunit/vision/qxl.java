package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.text.TextSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TextSection.kt */
/* loaded from: classes10.dex */
public final class qxl extends Lambda implements Function0<Unit> {
    final /* synthetic */ TextSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qxl(TextSection textSection) {
        super(0);
        this.this$0 = textSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.s.invalidate();
        han.e(this.this$0.j, "PreviewVM/ReplyRender", new Object[0]);
    }
}
