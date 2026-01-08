package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class d46 extends Lambda implements Function0<String> {
    final /* synthetic */ x2n $data;
    final /* synthetic */ int $lastTotalCount;
    final /* synthetic */ int $totalCount;
    final /* synthetic */ EditShortcutAlbumSetFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d46(int i, int i2, EditShortcutAlbumSetFragment editShortcutAlbumSetFragment, x2n x2n) {
        super(0);
        this.$lastTotalCount = i;
        this.$totalCount = i2;
        this.this$0 = editShortcutAlbumSetFragment;
        this.$data = x2n;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "submitListToRv, count:" + this.$lastTotalCount + "->" + this.$totalCount + " first=" + this.this$0.p0 + ", " + this.$data.c + ')';
    }
}
