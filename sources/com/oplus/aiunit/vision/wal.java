package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: StickerSection.kt */
/* loaded from: classes10.dex */
public final class wal extends Lambda implements Function0<String> {
    public static final wal INSTANCE = new wal();

    public wal() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onItemDeleteIconClick] stickerItem is null,delete sticker fail.";
    }
}
