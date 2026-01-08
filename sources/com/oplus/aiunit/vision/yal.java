package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.sticker.StickerSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: StickerSection.kt */
/* loaded from: classes10.dex */
public final class yal extends Lambda implements Function0<Unit> {
    final /* synthetic */ StickerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yal(StickerSection stickerSection) {
        super(0);
        this.this$0 = stickerSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        StickerSection stickerSection = this.this$0;
        doj doj = StickerSection.T;
        han.e(stickerSection.j, "PreviewVM/ReplyRender", new Object[0]);
    }
}
