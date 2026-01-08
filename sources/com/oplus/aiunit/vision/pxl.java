package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.networkaccess.other.MimeType;
import okhttp3.RequestBody;

/* compiled from: TextRequestParam.java */
/* loaded from: classes9.dex */
public final class pxl extends os1<String> {
    public pxl() {
        super("", null);
    }

    @Override // com.oplus.aiunit.vision.os1
    public final pui a() {
        return new pui(RequestBody.create(MimeType.TEXT.getMediaType(), (String) this.f10521a), this.b);
    }
}
