package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.networkaccess.other.MimeType;
import okhttp3.RequestBody;

/* compiled from: JsonRequestParam.java */
/* loaded from: classes9.dex */
public final class sdb extends os1<Object> {
    public sdb(Object obj) {
        super(obj, null);
    }

    @Override // com.oplus.aiunit.vision.os1
    public final pui a() {
        return new pui(RequestBody.create(MimeType.JSON.getMediaType(), ydb.h(this.f10521a)), this.b);
    }
}
