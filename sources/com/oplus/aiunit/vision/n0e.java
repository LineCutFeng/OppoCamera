package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.pictureeditorpage.frame.data.EditCacheType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OliveImageScene.kt */
/* loaded from: classes10.dex */
public final class n0e extends ys1 {

    /* renamed from: a  reason: collision with root package name */
    public final vn6 f7402a;
    public boolean b;

    public n0e(vn6 vn6) {
        Intrinsics.checkNotNullParameter(vn6, "adapter");
        this.f7402a = vn6;
    }

    @Override // com.oplus.aiunit.vision.ys1, com.oplus.aiunit.vision.fia
    public final oaj i() {
        if (!k() || isActive()) {
            return null;
        }
        return new oaj(R$string.picture3d_editor_save_olive_dialog_title_backup, R$string.picture3d_editor_save_olive_dialog_message_backup);
    }

    @Override // com.oplus.aiunit.vision.ys1, com.oplus.aiunit.vision.fia
    public final boolean isActive() {
        boolean z;
        EditCacheType editCacheType = EditCacheType.OLIVE_PHOTO;
        vn6 vn6 = this.f7402a;
        tu2 tu2 = vn6.g;
        tu2.getClass();
        Intrinsics.checkNotNullParameter(editCacheType, "key");
        if (tu2.c.get(editCacheType) != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return !vn6.b();
        }
        return vn6.i(editCacheType);
    }

    @Override // com.oplus.aiunit.vision.ys1, com.oplus.aiunit.vision.fia
    public final boolean k() {
        qlc qlc;
        MediaObject h = this.f7402a.h();
        if (h instanceof qlc) {
            qlc = (qlc) h;
        } else {
            qlc = null;
        }
        if (qlc != null) {
            return vlc.r(qlc);
        }
        return false;
    }
}
