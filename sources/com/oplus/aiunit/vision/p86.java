package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vn6;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.screennail.PreviewScreenNail;
import com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewPreCheckSection;

/* compiled from: EditablePhotoPage.java */
/* loaded from: classes10.dex */
public final class p86 implements vn6.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r86 f8378a;

    public p86(r86 r86) {
        this.f8378a = r86;
    }

    @Override // com.oplus.aiunit.vision.vn6.d
    public final void b(PreviewScreenNail previewScreenNail) {
        PhotoEditorView photoEditorView = this.f8378a.s;
        if (photoEditorView != null) {
            photoEditorView.c0(previewScreenNail);
        }
    }

    @Override // com.oplus.aiunit.vision.vn6.e
    public final void c(yyl yyl) {
        r86 r86;
        synchronized (r86.r0) {
            r86 = this.f8378a;
            r86.Y = true;
        }
        r86.F.l();
        this.f8378a.F.m(true);
        if (this.f8378a.R != null) {
            kg8.e("EditablePhotoPage", "[onTextureUploaded], hide dialog.", null);
            this.f8378a.R.a(300);
        }
        PhotoEditorView photoEditorView = this.f8378a.s;
        if (photoEditorView != null) {
            photoEditorView.d0(yyl);
            this.f8378a.s.g0(false);
        }
    }

    @Override // com.oplus.aiunit.vision.vn6.d
    public final void d(yyl yyl) {
        ljk ljk;
        r86 r86 = this.f8378a;
        PhotoEditorView photoEditorView = r86.s;
        if (photoEditorView != null) {
            if (photoEditorView.F) {
                kg8.A("EditablePhotoPage", "[onPreEffectTextureChanged] PreEffectTexture is prepared, hold on til opening animation finished");
                rtb rtb = r86.R;
                if (rtb != null) {
                    rtb.a(300);
                }
            } else if (!yyl.g()) {
                r86.G.s(yyl);
            } else {
                r86.F.m(true);
                r86.s.d0(yyl);
                r86.s.g0(false);
                if (r86.R != null) {
                    kg8.A("EditablePhotoPage", "onPreEffectTextureChanged, texture isContentValid, hide dialog.");
                    r86.R.a(300);
                }
            }
        }
        zd6 i = r86.F.i();
        if ((i instanceof no6) && (ljk = ((no6) i).g) != null && (ljk instanceof avh)) {
            PreviewPreCheckSection previewPreCheckSection = ((avh) ljk).u.c;
            if (previewPreCheckSection.f == null) {
                vn6 vn6 = previewPreCheckSection.b;
                tz1 tz1 = new tz1(vn6.h);
                previewPreCheckSection.f = tz1;
                tz1.c();
                vf9 vf9 = new vf9(previewPreCheckSection, 1);
                previewPreCheckSection.getClass();
                tz1 tz12 = previewPreCheckSection.f;
                if (tz12 != null) {
                    tz12.d = vf9;
                }
                if (tz12 != null) {
                    tz12.f(vn6);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.vn6.d
    public final void a(yyl yyl) {
    }
}
