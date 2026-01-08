package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.PhotoEditorActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoEditorActivity.kt */
/* loaded from: classes10.dex */
public final class srf extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoEditorActivity this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public srf(PhotoEditorActivity photoEditorActivity) {
        super(0);
        this.this$0 = photoEditorActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "enableBrightenUniformity shouldEnable=chainFrom=" + this.this$0.H;
    }
}
