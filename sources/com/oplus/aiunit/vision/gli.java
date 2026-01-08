package com.oplus.aiunit.vision;

import com.oplus.gallery.recyclebinpage.fileoperation.FileOperationType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecycleOperation.kt */
/* loaded from: classes10.dex */
public final class gli extends Lambda implements Function1<FileOperationType, List<wli>> {
    public static final gli INSTANCE = new gli();

    public gli() {
        super(1);
    }

    public final List<wli> invoke(FileOperationType fileOperationType) {
        Intrinsics.checkNotNullParameter(fileOperationType, "it");
        return new ArrayList();
    }
}
