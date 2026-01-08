package com.oplus.gallery.albumsetpage.allalbum.ui;

import android.view.View;
import com.oplus.aiunit.vision.gjh;
import com.oplus.gallery.albumsetpage.albumset.view.MediaAlbumItemView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: MainTabAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class d extends Lambda implements Function0<Unit> {
    final /* synthetic */ Ref.BooleanRef $isHideDivider;
    final /* synthetic */ gjh $popupMenuConfigRule;
    final /* synthetic */ View $view;
    final /* synthetic */ MainTabAlbumSetFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(Ref.BooleanRef booleanRef, View view, MainTabAlbumSetFragment mainTabAlbumSetFragment, gjh gjh) {
        super(0);
        this.$isHideDivider = booleanRef;
        this.$view = view;
        this.this$0 = mainTabAlbumSetFragment;
        this.$popupMenuConfigRule = gjh;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (this.$isHideDivider.element) {
            View view = this.$view;
            MediaAlbumItemView mediaAlbumItemView = view instanceof MediaAlbumItemView ? (MediaAlbumItemView) view : null;
            if (mediaAlbumItemView != null) {
                mediaAlbumItemView.setItemDividerVisibility(true);
            }
        }
        MainTabAlbumSetFragment.C3(this.this$0, true);
        gjh gjh = this.$popupMenuConfigRule;
        if (gjh != null) {
            gjh.setPopupMenuRuleEnabled(false);
        }
    }
}
