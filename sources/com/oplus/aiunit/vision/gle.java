package com.oplus.aiunit.vision;

/* compiled from: OtherPersonAlbumSetModel.kt */
/* loaded from: classes9.dex */
public final class gle extends vi0 {
    public gle(boolean z) {
        super(v1l.b, "/Person/PersonOtherAlbumSet", z);
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final void prepareCoverItems(int i, int i2) {
        fle fle;
        super.prepareCoverItems(i, i2);
        wmc mediaSet = getMediaSet();
        if (mediaSet instanceof fle) {
            fle = (fle) mediaSet;
        } else {
            fle = null;
        }
        if (fle != null) {
            fle.k0(i, i2);
        }
    }
}
