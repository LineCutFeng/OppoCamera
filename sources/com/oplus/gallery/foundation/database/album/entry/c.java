package com.oplus.gallery.foundation.database.album.entry;

import com.oplus.aiunit.vision.vdo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoverItem.kt */
/* loaded from: classes9.dex */
public final class c extends Lambda implements Function0<String> {
    final /* synthetic */ String $columnName;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str) {
        super(0);
        this.$columnName = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return vdo.a(new StringBuilder("getCoverItem: invalid "), this.$columnName, " Index ");
    }
}
