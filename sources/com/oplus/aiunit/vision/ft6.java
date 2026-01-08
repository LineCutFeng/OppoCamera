package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorSuperTextState.kt */
/* loaded from: classes10.dex */
public final class ft6 implements PhotoEditorView.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ jt6 f4271a;

    public ft6(jt6 jt6) {
        this.f4271a = jt6;
    }

    @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.b
    public final void onAnimationEnd(int i) {
        jt6 jt6 = this.f4271a;
        Job unused = BuildersKt__Builders_commonKt.launch$default(jt6.u, tfj.i(Dispatchers.INSTANCE), null, new mt6(jt6, null), 2, null);
    }

    @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.b
    public final void n() {
    }

    @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.b
    public final void onAnimationStart(int i) {
    }
}
