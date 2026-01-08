package com.oplus.aiunit.vision;

import com.heytap.addon.media.MediaFile;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaFileWrapper.kt */
/* loaded from: classes6.dex */
public final class blc {
    @JvmStatic
    public static final alc a(String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        MediaFile.MediaFileType fileType = MediaFile.getFileType(str);
        if (fileType == null) {
            return null;
        }
        return new alc(fileType);
    }
}
