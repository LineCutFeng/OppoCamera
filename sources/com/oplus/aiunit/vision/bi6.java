package com.oplus.aiunit.vision;

import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes9.dex */
public final class bi6 {

    /* renamed from: a  reason: collision with root package name */
    public static final ArrayList<String> f2378a = CollectionsKt.arrayListOf("jpeg", "jpg", "JPEG");

    @JvmStatic
    public static final boolean a(String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        for (String str2 : f2378a) {
            if (StringsKt__StringsJVMKt.endsWith$default(str, str2, false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final void b(InputStream inputStream, FileOutputStream fileOutputStream) {
        Intrinsics.checkNotNullParameter(fileOutputStream, "outputStream");
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        try {
            ByteStreamsKt.copyTo$default(inputStream, fileOutputStream, 0, 2, null);
            CloseableKt.closeFinally(inputStream, null);
            CloseableKt.closeFinally(fileOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileOutputStream, th);
                throw th2;
            }
        }
    }
}
