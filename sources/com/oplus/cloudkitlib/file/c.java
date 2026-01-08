package com.oplus.cloudkitlib.file;

import com.oplus.cloudkitlib.file.FileTransferTaskManager;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FileTransferTaskManager.kt */
/* loaded from: classes7.dex */
public final class c extends Lambda implements Function2<FileTransferTaskManager.d, FileTransferTaskManager.d, Integer> {
    public static final c INSTANCE = new c();

    public c() {
        super(2);
    }

    public final Integer invoke(FileTransferTaskManager.d dVar, FileTransferTaskManager.d dVar2) {
        Intrinsics.checkNotNullParameter(dVar, "transferTask");
        Intrinsics.checkNotNullParameter(dVar2, "other");
        return Integer.valueOf(-d.a(dVar, dVar2));
    }
}
