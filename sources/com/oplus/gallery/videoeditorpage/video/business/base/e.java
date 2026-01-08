package com.oplus.gallery.videoeditorpage.video.business.base;

import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorEffectTrackUIController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorEffectTrackUIController.kt */
/* loaded from: classes11.dex */
public final class e extends Lambda implements Function0<Unit> {
    final /* synthetic */ EditorEffectTrackUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(EditorEffectTrackUIController editorEffectTrackUIController) {
        super(0);
        this.this$0 = editorEffectTrackUIController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        EditorEffectTrackUIController.a aVar = this.this$0.A;
        if (aVar != null) {
            aVar.G();
        }
        VideoEditorTrackerHelper.b("A02", VideoEditorTrackerHelper.MenuLevelType.SECONDARY_LEVEL);
    }
}
