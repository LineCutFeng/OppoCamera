package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.base.PhotoEditorView;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class k86 implements PhotoEditorView.f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r86 f6210a;

    public /* synthetic */ k86(r86 r86) {
        this.f6210a = r86;
    }

    @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.f
    public final void a(int i) {
        r86 r86 = this.f6210a;
        if (i != 2) {
            r86.getClass();
            return;
        }
        yyl yyl = r86.G.b.e;
        if (yyl != null) {
            kg8.A("EditablePhotoPage", "[onPhotoEditorViewStatusChanged] STATUS_EDITING now, setup PreEffectTexture to PhotoEditorView for editing");
            if (!yyl.g()) {
                r86.G.s(yyl);
                return;
            }
            r86.F.m(true);
            r86.s.d0(yyl);
            r86.s.g0(false);
        }
    }
}
