package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.video.business.speeder.EditorSpeederUIController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorSpeederUIController.kt */
/* loaded from: classes11.dex */
public final class qr6 extends Lambda implements Function0<RecyclerView> {
    final /* synthetic */ EditorSpeederUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qr6(EditorSpeederUIController editorSpeederUIController) {
        super(0);
        this.this$0 = editorSpeederUIController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final RecyclerView invoke() {
        return (RecyclerView) EditorSpeederUIController.n0(this.this$0, R$id.speeder_curve_rv);
    }
}
