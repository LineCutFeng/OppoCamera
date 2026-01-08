package com.oplus.gallery.videoeditorpage.video.business.adjust;

import android.app.Application;
import androidx.lifecycle.ViewModelProvider;
import com.oplus.aiunit.vision.igm;
import com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustVM;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorAdjustSubUIController.kt */
/* loaded from: classes11.dex */
public final class a extends Lambda implements Function0<AdjustVM> {
    final /* synthetic */ igm $timelineViewModel;
    final /* synthetic */ EditorAdjustSubUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(EditorAdjustSubUIController editorAdjustSubUIController, igm igm) {
        super(0);
        this.this$0 = editorAdjustSubUIController;
        this.$timelineViewModel = igm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final AdjustVM invoke() {
        EditorAdjustSubUIController editorAdjustSubUIController = this.this$0;
        Application application = this.this$0.m.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        EditorAdjustSubUIController editorAdjustSubUIController2 = this.this$0;
        return (AdjustVM) new ViewModelProvider(editorAdjustSubUIController, new AdjustVM.AdjustVMFactory(application, editorAdjustSubUIController2.z, editorAdjustSubUIController2.A, this.$timelineViewModel)).get(AdjustVM.class);
    }
}
