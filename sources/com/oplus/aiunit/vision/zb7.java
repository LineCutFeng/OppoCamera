package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainerExt;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EraseExtensionTask.kt */
/* loaded from: classes10.dex */
public final class zb7 extends jv1 {
    public final String b;
    public final boolean c;
    public final String d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zb7(laj laj, boolean z, int i) {
        super(laj);
        String str;
        if ((i & 2) != 0) {
            str = "KEY_FILE_PATH";
        } else {
            str = null;
        }
        z = (i & 4) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(laj, "saveData");
        Intrinsics.checkNotNullParameter(str, "eraseFilePathKey");
        this.b = str;
        this.c = z;
        this.d = "EraseExtensionTask";
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Throwable, java.util.List, java.lang.Object] */
    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        String str;
        laj laj = this.f6060a;
        Context context = (Context) laj.a("KEY_CONTEXT", "EraseExtensionTask");
        if (context != null && (str = (String) laj.a(this.b, "EraseExtensionTask")) != null) {
            th = 0;
            if (this.c) {
                File externalCacheDir = context.getExternalCacheDir();
                if (externalCacheDir == null) {
                    externalCacheDir = context.getCacheDir();
                }
                tt7 tt7 = new tt7(externalCacheDir, "olive_photo_save_tmp");
                if (!tt7.e()) {
                    tt7.x();
                }
                tt7 tt72 = new tt7(tt7.b, new tt7(str).j());
                if (!tt72.e()) {
                    tt72.b();
                }
                FileOutputStream fileInputStream = new FileInputStream(str);
                try {
                    fileInputStream = new FileOutputStream(tt72.f());
                    if (ByteStreamsKt.copyTo$default(fileInputStream, fileInputStream, 0, 2, th) != 0) {
                        laj.f6685a.put("key_olive_tmp_file_path", tt72.f());
                    }
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            FileExtendedContainerExt.eraseExtensionData$default(context, str, th, 4, th);
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.d;
    }
}
