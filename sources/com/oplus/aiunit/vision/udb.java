package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.networkaccess.other.MimeType;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.RequestBody;

/* compiled from: JsonTextRequestParam.kt */
/* loaded from: classes9.dex */
public final class udb extends os1<String> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public udb(String str) {
        super(str, null);
        Intrinsics.checkNotNullParameter(str, "param");
    }

    @Override // com.oplus.aiunit.vision.os1
    public final pui a() {
        return new pui(RequestBody.create(MimeType.JSON.getMediaType(), (String) this.f10521a), this.b);
    }
}
