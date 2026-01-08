package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.cy8;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorOliveState.kt */
/* loaded from: classes10.dex */
public final class en6 extends zd6 implements cy8.a {
    public EditorOliveUIController p;

    public en6(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super("EditorOlive", q8h, viewGroup, photoEditorView);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean A() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.cy8.a
    public final void m(int i) {
        kg8.A("EditorOliveState", "[onAnimationStop] animation: " + i);
        EditorOliveUIController editorOliveUIController = this.p;
        if (editorOliveUIController != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(editorOliveUIController), tfj.i(Dispatchers.INSTANCE), null, new jn6(editorOliveUIController, null), 2, null);
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void p() {
        super.p();
        this.b.O.d(this);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new z2e();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        EditorOliveUIController editorOliveUIController = new EditorOliveUIController(this.d, this.f, this);
        this.p = editorOliveUIController;
        return editorOliveUIController;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void t() {
        super.t();
        this.b.O.D(this);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.cy8.a
    public final void c(int i) {
    }

    @Override // com.oplus.aiunit.vision.cy8.a
    public final void onAnimationStart(int i) {
    }
}
