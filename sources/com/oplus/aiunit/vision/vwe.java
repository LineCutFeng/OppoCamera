package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonAlbumModel.kt */
/* loaded from: classes9.dex */
public final class vwe extends ux1 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vwe(fue fue, boolean z) {
        super(fue, "/PersonPet/PersonAlbum", z);
        Intrinsics.checkNotNullParameter(fue, "path");
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final String getDescription() {
        String str;
        shc mediaSet = getMediaSet();
        if (mediaSet != null) {
            str = mediaSet.G();
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }
}
