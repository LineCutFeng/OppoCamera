package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.codec.CodecType;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoHardwareEncoderImpl.kt */
/* loaded from: classes9.dex */
public final class agn implements q9a<InputStream, Object> {
    public agn(String str) {
        Intrinsics.checkNotNullParameter(str, "mimeType");
        CodecType codecType = CodecType.SOFTWARE;
    }

    @Override // com.oplus.aiunit.vision.q9a
    public final void release() {
    }

    @Override // com.oplus.aiunit.vision.q9a
    public final void reset() {
    }
}
