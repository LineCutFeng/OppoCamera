package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.video.business.speeder.EditorSpeederUIController;
import com.oplus.gallery.videoeditorpage.widget.ruleview.RuleView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorSpeederUIController.kt */
/* loaded from: classes11.dex */
public final class xr6 extends Lambda implements Function0<RuleView> {
    final /* synthetic */ EditorSpeederUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xr6(EditorSpeederUIController editorSpeederUIController) {
        super(0);
        this.this$0 = editorSpeederUIController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final RuleView invoke() {
        return (RuleView) EditorSpeederUIController.n0(this.this$0, R$id.editor_speeder_rule_view);
    }
}
