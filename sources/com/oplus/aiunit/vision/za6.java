package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;

/* compiled from: EditorActivity.java */
/* loaded from: classes11.dex */
public final class za6 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorActivity f12905a;

    public za6(EditorActivity editorActivity) {
        this.f12905a = editorActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        EditorActivity editorActivity = this.f12905a;
        editorActivity.g();
        if (editorActivity.T.getPlayAndPauseType() == 1) {
            EditorActivity.i0(editorActivity);
            editorActivity.O = System.currentTimeMillis();
            kg8.b("EditorActivity_TAG", 3, "[click play button] start play");
            return;
        }
        ch6 ch6 = editorActivity.A;
        if (ch6 != null) {
            ch6.n0();
        }
    }
}
