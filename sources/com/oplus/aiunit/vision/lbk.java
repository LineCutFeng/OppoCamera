package com.oplus.aiunit.vision;

import android.net.Uri;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumAVPlayerRequester.kt */
/* loaded from: classes9.dex */
public final class lbk extends lxb {
    public final /* synthetic */ mbk o0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lbk(mbk mbk, fue fue) {
        super(null, fue, false);
        this.o0 = mbk;
    }

    @Override // com.oplus.aiunit.vision.qwb, com.oplus.aiunit.vision.qlc
    public final boolean W() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.lxb, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final Uri e() {
        Uri fromFile = Uri.fromFile(new File(w()));
        Intrinsics.checkNotNullExpressionValue(fromFile, "fromFile(...)");
        return fromFile;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final String w() {
        return this.o0.b.f9008a.w();
    }
}
