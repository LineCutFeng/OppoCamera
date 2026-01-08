package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.xsg;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class c90 implements z2a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d90 f2685a;

    public /* synthetic */ c90(d90 d90) {
        this.f2685a = d90;
    }

    @Override // com.oplus.aiunit.vision.z2a
    public final void a(int i) {
        xsg.b bVar;
        d90 d90 = this.f2685a;
        d90.getClass();
        kg8.d("AiRepairPreCheck", "finish, alertType = " + i);
        if (i == 200 && (bVar = d90.b) != null) {
            boolean z = d90.f12252a.f11863a;
            no6 no6 = (no6) ((y3b) bVar).f12386a;
            PhotoEditorView photoEditorView = no6.c;
            photoEditorView.U(false);
            kg8.d("EditorPreviewState", "AiRepairPreState.PreCheck success and start change state");
            no6.l(new cd6(no6.d, no6.f, photoEditorView));
        }
        vn0<Bundle> vn0 = d90.e;
        y2a y2a = vn0.c;
        if (y2a != null) {
            y2a.dismiss();
        }
        vn0.c = null;
    }
}
