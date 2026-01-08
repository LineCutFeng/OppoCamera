package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.trigger.operator.entry.CShotAlbum;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumDataOperationProcessor.kt */
/* loaded from: classes9.dex */
public final class nf0 extends Lambda implements Function0<String> {
    final /* synthetic */ CShotAlbum $album;
    final /* synthetic */ int $updateCount;
    final /* synthetic */ bf0 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nf0(int i, bf0 bf0, CShotAlbum cShotAlbum) {
        super(0);
        this.$updateCount = i;
        this.this$0 = bf0;
        this.$album = cShotAlbum;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateExistedCShot:updateCount=" + this.$updateCount + "->0 " + bf0.l(this.this$0, this.$album);
    }
}
