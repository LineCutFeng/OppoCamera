package com.oplus.aiunit.ocr.util;

import android.graphics.Bitmap;
import android.os.Environment;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FileUtil.kt */
/* loaded from: classes7.dex */
public final class FileUtil {
    public static final FileUtil INSTANCE = new FileUtil();
    private static final String TAG = "FileUtil";

    private FileUtil() {
    }

    public final String writeBitmap(String str, Bitmap bitmap) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "fileName");
        Intrinsics.checkNotNullParameter(bitmap, "data");
        try {
            Result.Companion companion = Result.Companion;
            File file = new File(Environment.getExternalStorageDirectory() + "/ocr/sdk/", str + "-sdk.jpg");
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileOutputStream, null);
            Log.d(TAG, "<writeBitmap> success: " + str + "-sdk.jpg");
            obj = Result.m99constructorimpl(file.getAbsolutePath());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj);
        if (r7 != null) {
            Log.d(TAG, "<writeBitmap> error: " + r7.getMessage());
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            obj = "";
        }
        return (String) obj;
    }
}
