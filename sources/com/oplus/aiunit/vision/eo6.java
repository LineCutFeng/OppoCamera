package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import com.oplus.aiunit.vision.qr5;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorPmStickerState.kt */
@SourceDebugExtension({"SMAP\nEditorPmStickerState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorPmStickerState.kt\ncom/oplus/gallery/pictureeditorpage/app/pmsticker/EditorPmStickerState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1#2:59\n*E\n"})
/* loaded from: classes10.dex */
public final class eo6 extends zd6 {
    public eo6(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super("PmSticker", q8h, viewGroup, photoEditorView);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        neh neh = new neh();
        pe6 pe6 = this.h;
        if (!(pe6 instanceof qr5.b)) {
            pe6 = null;
        }
        if (pe6 != null) {
            Intrinsics.checkNotNull(pe6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.doodle.DoodleSheet.DoodleSaveCallback");
            neh.r = (qr5.b) pe6;
        }
        return neh;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        return new fo6(this.d, this.f, this);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return false;
    }
}
