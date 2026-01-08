package com.oplus.aiunit.vision;

import android.app.Application;
import androidx.lifecycle.ViewModelProvider;
import com.oplus.gallery.videoeditorpage.video.business.speeder.EditorSpeederUIController;
import com.oplus.gallery.videoeditorpage.video.business.speeder.EditorSpeederVM;
import com.oplus.gallery.videoeditorpage.video.business.speeder.EditorSpeederVMFactory;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorSpeederUIController.kt */
/* loaded from: classes11.dex */
public final class yr6 extends Lambda implements Function0<EditorSpeederVM> {
    final /* synthetic */ mr6 $editorSpeederState;
    final /* synthetic */ jge $operationSaveHelper;
    final /* synthetic */ EditorSpeederUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yr6(EditorSpeederUIController editorSpeederUIController, jge jge, mr6 mr6) {
        super(0);
        this.this$0 = editorSpeederUIController;
        this.$operationSaveHelper = jge;
        this.$editorSpeederState = mr6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final EditorSpeederVM invoke() {
        Application application = this.this$0.m.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        jge jge = this.$operationSaveHelper;
        ch6 ch6 = this.$editorSpeederState.f;
        Intrinsics.checkNotNullExpressionValue(ch6, "getEditorEngine(...)");
        List list = (List) this.this$0.P.getValue();
        EditorSpeederUIController editorSpeederUIController = this.this$0;
        return (EditorSpeederVM) new ViewModelProvider(this.this$0, new EditorSpeederVMFactory(application, jge, ch6, list, editorSpeederUIController.Q, editorSpeederUIController.z)).get(EditorSpeederVM.class);
    }
}
