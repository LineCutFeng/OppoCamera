package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumShortcutTable.kt */
/* loaded from: classes9.dex */
public final class mm0 extends Lambda implements Function0<String> {
    final /* synthetic */ String $shortcutAlbumDeleteTriggerSql;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mm0(String str) {
        super(0);
        this.$shortcutAlbumDeleteTriggerSql = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "createTrigger shortcutAlbumDeleteTriggerSql: " + this.$shortcutAlbumDeleteTriggerSql;
    }
}
