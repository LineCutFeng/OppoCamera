package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.y6n;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UriAlbumModel.kt */
/* loaded from: classes9.dex */
public final class z6n extends yv8<y6n> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z6n(fue fue, List<? extends Uri> list, List<String> list2) {
        super(fue, "/Uri/UriAlbum", true);
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(list, "uris");
        Intrinsics.checkNotNullParameter(list2, "mimeTypes");
        y6n mediaSet = getMediaSet();
        if (mediaSet != null) {
            mediaSet.d0(new y6n.a(list, list2));
        }
    }

    @Override // com.oplus.aiunit.vision.yv8, com.oplus.gallery.framework.abilities.data.model.a
    public final List<qlc> getItems(int i, int i2) {
        Uri[] F;
        y6n mediaSet = getMediaSet();
        if (!(mediaSet == null || (F = mediaSet.F(i, i2)) == null)) {
            e01.f().c(F);
        }
        return super.getItems(i, i2);
    }
}
