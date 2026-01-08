package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.qll;
import java.util.HashSet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SyncAlbumDirDataCorrector.kt */
/* loaded from: classes9.dex */
public final class rll extends Lambda implements Function1<String, HashSet<qll.a>> {
    public static final rll INSTANCE = new rll();

    public rll() {
        super(1);
    }

    public final HashSet<qll.a> invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return new HashSet<>();
    }
}
