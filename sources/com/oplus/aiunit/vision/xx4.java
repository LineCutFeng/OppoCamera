package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.ArrayList;
import java.util.List;

/* compiled from: CreateNewAlbum.java */
/* loaded from: classes8.dex */
public final class xx4 extends shc {
    public xx4(Context context, fue fue) {
        super(context);
        this.c = context;
        this.m = context.getResources().getString(R$string.model_create_local_album);
        fue.j(this);
        this.b = fue;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "CreateNewAlbum";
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
