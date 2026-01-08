package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import com.oplus.gallery.framework.editingability.codec.CodecType;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageSoftwareEncoderImpl.kt */
/* loaded from: classes9.dex */
public final class wxa implements q9a<InputStream, Object> {
    public wxa(String str) {
        Intrinsics.checkNotNullParameter(str, Downloads.Impl.COLUMN_MIME_TYPE);
        CodecType codecType = CodecType.SOFTWARE;
    }

    @Override // com.oplus.aiunit.vision.q9a
    public final void release() {
    }

    @Override // com.oplus.aiunit.vision.q9a
    public final void reset() {
    }
}
