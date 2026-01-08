package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.qll;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SyncAlbumDirDataCorrector.kt */
/* loaded from: classes9.dex */
public final class tll extends Lambda implements Function1<qll.b, Boolean> {
    public static final tll INSTANCE = new tll();

    public tll() {
        super(1);
    }

    public final Boolean invoke(qll.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "it");
        int size = bVar.b.size();
        boolean z = true;
        if (size > 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
