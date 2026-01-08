package com.oplus.gallery.videoeditorpage.video.business.ringtone;

import android.app.Application;
import androidx.lifecycle.ViewModelProvider;
import com.oplus.aiunit.vision.ch6;
import com.oplus.gallery.videoeditorpage.video.business.ringtone.EditorRingtoneVM;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorRingtoneUIController.kt */
/* loaded from: classes11.dex */
public final class a extends Lambda implements Function0<EditorRingtoneVM> {
    final /* synthetic */ EditorRingtoneUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(EditorRingtoneUIController editorRingtoneUIController) {
        super(0);
        this.this$0 = editorRingtoneUIController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final EditorRingtoneVM invoke() {
        EditorRingtoneUIController editorRingtoneUIController = this.this$0;
        Application application = this.this$0.m.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        ch6 ch6 = this.this$0.t.f;
        Intrinsics.checkNotNullExpressionValue(ch6, "getEditorEngine(...)");
        return (EditorRingtoneVM) new ViewModelProvider(editorRingtoneUIController, new EditorRingtoneVM.RingtoneVMFactory(application, ch6)).get(EditorRingtoneVM.class);
    }
}
