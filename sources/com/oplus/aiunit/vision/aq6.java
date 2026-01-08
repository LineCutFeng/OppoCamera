package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.ringtone.EditorRingtoneUIController;
import com.oplus.gallery.videoeditorpage.widget.ringtone.GalleryVideoCustomTrimTouchView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorRingtoneUIController.kt */
/* loaded from: classes11.dex */
public final class aq6 extends Lambda implements Function0<String> {
    final /* synthetic */ int $left;
    final /* synthetic */ int $right;
    final /* synthetic */ EditorRingtoneUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aq6(EditorRingtoneUIController editorRingtoneUIController, int i, int i2) {
        super(0);
        this.this$0 = editorRingtoneUIController;
        this.$right = i;
        this.$left = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("onTrimTouchViewLayoutChange, width =");
        GalleryVideoCustomTrimTouchView galleryVideoCustomTrimTouchView = this.this$0.x;
        if (galleryVideoCustomTrimTouchView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
            galleryVideoCustomTrimTouchView = null;
        }
        sb.append(galleryVideoCustomTrimTouchView.getWidth());
        sb.append(", ");
        sb.append(this.$right - this.$left);
        return sb.toString();
    }
}
