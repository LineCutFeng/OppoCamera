package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.PhotoEditorActivity;
import com.oplus.gallery.pictureeditorpage.app.sticker.EditorStickerUIController;
import com.oplus.gallery.pictureeditorpage.app.sticker.ui.StickerView;
import com.oplus.gallery.pictureeditorpage.common.EnterEditType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: EditorStickerState.java */
/* loaded from: classes10.dex */
public final class ks6 extends zd6 {
    public EditorStickerUIController p;
    public abl q;

    public ks6(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super("Sticker", q8h, viewGroup, photoEditorView);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean B() {
        EditorStickerUIController editorStickerUIController = this.p;
        if (editorStickerUIController.V) {
            editorStickerUIController.C0();
            return true;
        }
        super.B();
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final RectF D(RectF rectF) {
        Context context = this.e;
        if (vrf.a(context)) {
            rectF.bottom -= (float) context.getResources().getDimensionPixelOffset(R$dimen.picture3d_sticker_bottom_container_bar_height_landscape);
        }
        return rectF;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void n(View view) {
        EditorStickerUIController editorStickerUIController = this.p;
        if (editorStickerUIController.V) {
            editorStickerUIController.C0();
        } else {
            super.n(view);
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void o() {
        boolean z;
        EditorStickerUIController editorStickerUIController = this.p;
        if (editorStickerUIController.V) {
            editorStickerUIController.C0();
            return;
        }
        StickerView stickerView = editorStickerUIController.H;
        if (stickerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerView");
            stickerView = null;
        }
        List<String> allTags = stickerView.getAllTags();
        List<String> list = allTags;
        boolean z2 = false;
        if (list == null || list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            Context context = editorStickerUIController.c;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.PhotoEditorActivity");
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((PhotoEditorActivity) context), null, null, new rs6(editorStickerUIController, allTags, null), 3, null);
        }
        if (this.p.q()) {
            if (this.p.q()) {
                c9h.e(Integer.parseInt("4"));
            }
            if (this.b.m0 == EnterEditType.EXTERNAL_DROP_PICTURE) {
                z2 = true;
            }
            if (z2) {
                this.o = new eok(this, 4);
                this.h.s0(null, new zd6.d());
                return;
            }
            super.o();
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void p() {
        super.p();
        this.b.E.p = true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        abl abl = new abl();
        this.q = abl;
        abl.r = this.p;
        return abl;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        EditorStickerUIController editorStickerUIController = new EditorStickerUIController(this.d, this.f, this);
        this.p = editorStickerUIController;
        return editorStickerUIController;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void J(boolean z) {
    }
}
