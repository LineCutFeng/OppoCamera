package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class i56 extends Lambda implements Function0<String> {
    public static final i56 INSTANCE = new i56();

    public i56() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "list is not MutableList, can not drag to move. ";
    }
}
