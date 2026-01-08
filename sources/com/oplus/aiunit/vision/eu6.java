package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.cover.c;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class eu6 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorTrackBaseUIController f3850a;
    public final /* synthetic */ c b;

    public /* synthetic */ eu6(EditorTrackBaseUIController editorTrackBaseUIController, c cVar) {
        this.f3850a = editorTrackBaseUIController;
        this.b = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        EditorTrackBaseUIController editorTrackBaseUIController = this.f3850a;
        Intrinsics.checkNotNullParameter(editorTrackBaseUIController, "this$0");
        c cVar = this.b;
        Intrinsics.checkNotNullParameter(cVar, "$state");
        editorTrackBaseUIController.e.c.getEditorStateManager().a(cVar);
    }
}
