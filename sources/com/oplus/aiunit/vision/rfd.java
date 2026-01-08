package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.allalbum.ui.MyAlbumSetTabFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MyAlbumSetTabFragment.kt */
/* loaded from: classes8.dex */
public final class rfd extends Lambda implements Function0<String> {
    final /* synthetic */ MyAlbumSetTabFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rfd(MyAlbumSetTabFragment myAlbumSetTabFragment) {
        super(0);
        this.this$0 = myAlbumSetTabFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "initChipGroup invalid index = " + this.this$0.h0;
    }
}
