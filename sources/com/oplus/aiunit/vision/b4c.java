package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment;
import com.oplus.gallery.basebiz.widget.MultiLayerImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: MainTabAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class b4c extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ MultiLayerImageView $it;
    final /* synthetic */ MainTabAlbumSetFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b4c(MainTabAlbumSetFragment mainTabAlbumSetFragment, MultiLayerImageView multiLayerImageView) {
        super(1);
        this.this$0 = mainTabAlbumSetFragment;
        this.$it = multiLayerImageView;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        MainTabAlbumSetFragment mainTabAlbumSetFragment = this.this$0;
        MultiLayerImageView multiLayerImageView = this.$it;
        int i = MainTabAlbumSetFragment.I0;
        mainTabAlbumSetFragment.I3(multiLayerImageView, z);
    }
}
