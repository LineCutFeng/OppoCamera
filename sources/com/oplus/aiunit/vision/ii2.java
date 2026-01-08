package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.networkaccess.other.MimeType;
import okhttp3.RequestBody;

/* compiled from: BytesRequestParam.java */
/* loaded from: classes10.dex */
public final class ii2 extends os1<byte[]> {
    public ii2(byte[] bArr, z80 z80) {
        super(bArr, z80);
    }

    @Override // com.oplus.aiunit.vision.os1
    public final pui a() {
        return new pui(RequestBody.create(MimeType.FILE.getMediaType(), (byte[]) this.f10521a), this.b);
    }
}
