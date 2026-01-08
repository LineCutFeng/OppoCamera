package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExplorerViewModel.kt */
/* loaded from: classes8.dex */
public final class tg7 extends Lambda implements Function0<String> {
    final /* synthetic */ int $index;
    final /* synthetic */ wmc $mediaSet;
    final /* synthetic */ AlbumViewData $this_apply;
    final /* synthetic */ String $type;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tg7(String str, int i, AlbumViewData albumViewData, wmc wmc) {
        super(0);
        this.$type = str;
        this.$index = i;
        this.$this_apply = albumViewData;
        this.$mediaSet = wmc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "prepareContents, type=" + this.$type + ", prepareThumbnail, index: " + this.$index + ", viewData=" + this.$this_apply + ", mediaSet=" + this.$mediaSet;
    }
}
