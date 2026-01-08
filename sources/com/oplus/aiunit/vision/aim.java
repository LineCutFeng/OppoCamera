package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.framework.datatmp.R$string;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TitleAlbum.kt */
/* loaded from: classes8.dex */
public final class aim extends shc {
    public final String y;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aim(fue fue, Context context, String str) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.y = str;
        fue.j(this);
        this.b = fue;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        String str = this.y;
        if (str == null) {
            str = this.c.getString(R$string.model_title_more_album);
        }
        this.m = str;
        return str;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final int J() {
        return a.e(this.b.toString());
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "TitleAlbum";
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final String R() {
        fue fue = this.b;
        Intrinsics.checkNotNullExpressionValue(fue, "getPath(...)");
        return MediaSetUtils.a(z1n.d(0, fue), super.R());
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final long a0() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<qlc> s() {
        return new ArrayList();
    }
}
