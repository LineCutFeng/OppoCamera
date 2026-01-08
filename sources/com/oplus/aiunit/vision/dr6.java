package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorSongVM.kt */
/* loaded from: classes11.dex */
public final class dr6 extends Lambda implements Function1<String, CharSequence> {
    public static final dr6 INSTANCE = new dr6();

    public dr6() {
        super(1);
    }

    public final CharSequence invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return "'" + str + '\'';
    }
}
