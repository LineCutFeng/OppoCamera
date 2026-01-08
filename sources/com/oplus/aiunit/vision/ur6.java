package com.oplus.aiunit.vision;

import android.widget.TextView;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.video.business.speeder.EditorSpeederUIController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorSpeederUIController.kt */
/* loaded from: classes11.dex */
public final class ur6 extends Lambda implements Function0<TextView> {
    final /* synthetic */ EditorSpeederUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ur6(EditorSpeederUIController editorSpeederUIController) {
        super(0);
        this.this$0 = editorSpeederUIController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final TextView invoke() {
        return (TextView) EditorSpeederUIController.n0(this.this$0, R$id.speeder_linear_tab_tv);
    }
}
