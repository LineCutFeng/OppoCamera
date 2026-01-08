package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PetAlbumModel.kt */
/* loaded from: classes9.dex */
public final class p3f extends dh0 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p3f(fue fue, boolean z) {
        super(fue, "/PersonPet/PetAlbum", z);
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
