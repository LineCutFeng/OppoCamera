package com.oplus.aiunit.vision;

import com.heytap.addon.media.MediaFile;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaFileTypeWrapper.kt */
/* loaded from: classes6.dex */
public final class alc {

    /* renamed from: a  reason: collision with root package name */
    public final MediaFile.MediaFileType f1977a;
    @JvmField
    public final int b;

    public alc(MediaFile.MediaFileType mediaFileType) {
        Intrinsics.checkNotNullParameter(mediaFileType, "mediaFileType");
        this.f1977a = mediaFileType;
        this.b = mediaFileType.fileType;
        Intrinsics.checkNotNullExpressionValue(mediaFileType.mimeType, "mimeType");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof alc) && Intrinsics.areEqual(this.f1977a, ((alc) obj).f1977a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1977a.hashCode();
    }

    public final String toString() {
        return "MediaFileTypeWrapper(mediaFileType=" + this.f1977a + ')';
    }
}
