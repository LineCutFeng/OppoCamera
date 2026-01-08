package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MainAlbumTabAlbumSet.kt */
/* loaded from: classes8.dex */
public final class l3c extends uhc {
    public static final Uri[] r = {Uri.parse("content://com.oplus.gallery.database.provider.cache/albumGroup")};

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l3c(fue fue) {
        super(MediaObject.k());
        Intrinsics.checkNotNullParameter(fue, "path");
        fue.j(this);
        this.b = fue;
        Z(r);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "MainAlbumTabAlbumSet";
    }
}
