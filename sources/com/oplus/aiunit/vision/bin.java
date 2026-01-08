package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import com.oplus.gallery.framework.editingability.codec.CodecType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoSoftwareDecoderImpl.kt */
/* loaded from: classes9.dex */
public final class bin implements i8a<b95, a95> {
    public bin(String str) {
        Intrinsics.checkNotNullParameter(str, Downloads.Impl.COLUMN_MIME_TYPE);
        CodecType codecType = CodecType.SOFTWARE;
    }

    @Override // com.oplus.aiunit.vision.i8a
    public final a95 b() {
        return new a95(null, 7);
    }

    @Override // com.oplus.aiunit.vision.i8a
    public final void c(r64 r64) {
        Intrinsics.checkNotNullParameter(r64, "info");
    }

    @Override // com.oplus.aiunit.vision.i8a
    public final void d(b95 b95) {
        Intrinsics.checkNotNullParameter(b95, "source");
    }

    @Override // com.oplus.aiunit.vision.i8a
    public final void release() {
    }

    @Override // com.oplus.aiunit.vision.i8a
    public final void reset() {
    }

    @Override // com.oplus.aiunit.vision.i8a
    public final void start() {
    }

    @Override // com.oplus.aiunit.vision.i8a
    public final void stop() {
    }
}
