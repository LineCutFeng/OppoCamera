package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.cover.EditorCoverHelper;
import com.oplus.gallery.videoeditorpage.video.business.cover.c;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class fu6 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorTrackBaseUIController f4285a;
    public final /* synthetic */ c b;

    public /* synthetic */ fu6(EditorTrackBaseUIController editorTrackBaseUIController, c cVar) {
        this.f4285a = editorTrackBaseUIController;
        this.b = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        EditorTrackBaseUIController editorTrackBaseUIController = this.f4285a;
        Intrinsics.checkNotNullParameter(editorTrackBaseUIController, "this$0");
        c cVar = this.b;
        Intrinsics.checkNotNullParameter(cVar, "$state");
        EditorCoverHelper editorCoverHelper = EditorCoverHelper.f15729a;
        Context context = editorTrackBaseUIController.c;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        ch6 ch6 = editorTrackBaseUIController.e.f;
        Intrinsics.checkNotNullExpressionValue(ch6, "mEditorEngine");
        EditorCoverHelper.CoverMode coverMode = EditorCoverHelper.CoverMode.GALLERY_COVER;
        EditorTrackBaseUIController.d dVar = new EditorTrackBaseUIController.d(editorTrackBaseUIController, cVar);
        editorCoverHelper.getClass();
        EditorCoverHelper.c(context, ch6, coverMode, 0, null, true, dVar);
    }
}
