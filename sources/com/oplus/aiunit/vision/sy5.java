package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DumpUtil.kt */
/* loaded from: classes9.dex */
public final class sy5 {

    /* renamed from: a  reason: collision with root package name */
    public static final String f10132a = OplusEnvironment.g() + "/.GalleryIssue/";

    @JvmStatic
    @JvmOverloads
    public static final void a(Bitmap bitmap, String str) {
        Intrinsics.checkNotNullParameter(str, "fileName");
        File file = new File(f10132a);
        th = null;
        if (!file.exists()) {
            kg8.e("DumpUtil", "dumpBitmap: create galleryIssueFilePath", th);
            if (!file.mkdir()) {
                kg8.o("DumpUtil", "dumpBitmap: failed to mkdir!", th);
            }
        }
        FileOutputStream fileOutputStream = new FileOutputStream(new File(file, eq.a(str, ".jpg")));
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }
}
