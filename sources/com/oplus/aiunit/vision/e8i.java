package com.oplus.aiunit.vision;

import android.net.Uri;
import android.provider.MediaStore;
import androidx.annotation.Nullable;
import com.oplus.gallery.standard_lib.file.utils.a;

/* compiled from: IFileCopyProcessor.java */
/* loaded from: classes9.dex */
public enum e8i {
    DOWNLOAD,
    DOCUMENTS,
    OTHERS;

    @Nullable
    public Uri getFileUri(String str) {
        if (this == DOWNLOAD) {
            if (str == null) {
                return null;
            }
            return MediaStore.Downloads.getContentUri(a.w(str));
        } else if (this == DOCUMENTS) {
            return wnc.a(str);
        } else {
            return null;
        }
    }
}
