package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedThumbnailImage.kt */
/* loaded from: classes8.dex */
public final class djk extends qlc {
    public final String V;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public djk(fue fue) {
        super(MediaObject.k());
        Intrinsics.checkNotNullParameter(fue, "path");
        fue.j(this);
        this.b = fue;
        String str = fue.b;
        Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
        this.V = str;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final boolean S() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final boolean W() {
        if (this.V.length() > 0) {
            return true;
        }
        return false;
    }
}
