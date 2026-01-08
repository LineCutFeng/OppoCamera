package com.oplus.gallery.videoeditorpage.video.business.replace;

import android.view.View;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.video.business.replace.view.ReplaceVideoClipView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorReplaceUIController.kt */
/* loaded from: classes11.dex */
public final class d extends Lambda implements Function0<ReplaceVideoClipView> {
    final /* synthetic */ EditorReplaceUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(EditorReplaceUIController editorReplaceUIController) {
        super(0);
        this.this$0 = editorReplaceUIController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ReplaceVideoClipView invoke() {
        EditorReplaceUIController editorReplaceUIController = this.this$0;
        View findViewById = editorReplaceUIController.j.findViewById(R$id.replace_video_clip_view);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        return (ReplaceVideoClipView) findViewById;
    }
}
