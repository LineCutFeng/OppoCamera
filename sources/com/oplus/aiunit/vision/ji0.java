package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetMenuActionImpl.kt */
/* loaded from: classes8.dex */
public final class ji0 extends Lambda implements Function0<String> {
    final /* synthetic */ di0 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ji0(di0 di0) {
        super(0);
        this.this$0 = di0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("moveOutShortcutAlbumSet AlbumMovable is null ");
        uln uln = this.this$0.f().b;
        if (!(uln instanceof uln)) {
            uln = null;
        }
        sb.append(uln);
        return sb.toString();
    }
}
