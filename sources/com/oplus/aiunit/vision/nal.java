package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerAdapter;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StickerRecentManagementDialog.kt */
/* loaded from: classes10.dex */
public final class nal implements iae {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ qal f7514a;

    public nal(qal qal) {
        this.f7514a = qal;
    }

    @Override // com.oplus.aiunit.vision.iae
    public final void M(StickerAdapter.a aVar, boolean z) {
        Intrinsics.checkNotNullParameter(aVar, "block");
    }

    @Override // com.oplus.aiunit.vision.iae
    public final void W(StickerItem stickerItem, String str, Integer num) {
        Intrinsics.checkNotNullParameter(str, "type");
        if (stickerItem != null) {
            this.f7514a.y.X(stickerItem.getId());
        }
    }
}
