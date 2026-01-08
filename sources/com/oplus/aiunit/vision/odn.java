package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.videoeditorpage.widget.adapter.VideoEditorFilterMenuAdapter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoEditorFilterMenuAdapter.kt */
/* loaded from: classes11.dex */
public final class odn extends Lambda implements Function0<Integer> {
    final /* synthetic */ VideoEditorFilterMenuAdapter this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public odn(VideoEditorFilterMenuAdapter videoEditorFilterMenuAdapter) {
        super(0);
        this.this$0 = videoEditorFilterMenuAdapter;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return Integer.valueOf(this.this$0.d.getResources().getDimensionPixelOffset(R$dimen.base_editor_menu_item_text_height));
    }
}
