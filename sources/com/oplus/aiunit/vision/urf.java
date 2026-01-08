package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.PhotoEditorActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoEditorActivity.kt */
/* loaded from: classes10.dex */
public final class urf extends Lambda implements Function0<String> {
    final /* synthetic */ int $expectedScreenOrientation;
    final /* synthetic */ PhotoEditorActivity this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public urf(PhotoEditorActivity photoEditorActivity, int i) {
        super(0);
        this.this$0 = photoEditorActivity;
        this.$expectedScreenOrientation = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setupScreenOrientationIfNeeded] requestedOrientation = " + this.this$0.getRequestedOrientation() + " , expectedScreenOrientation = " + this.$expectedScreenOrientation;
    }
}
