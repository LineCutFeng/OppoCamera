package com.oplus.aiunit.vision;

import com.coui.appcompat.chip.COUIChipGroup;
import com.oplus.gallery.albumsetpage.allalbum.ui.MyAlbumSetTabFragment;
import java.util.List;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class qfd implements COUIChipGroup.OnCheckedStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MyAlbumSetTabFragment f8972a;

    public /* synthetic */ qfd(MyAlbumSetTabFragment myAlbumSetTabFragment) {
        this.f8972a = myAlbumSetTabFragment;
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.OnCheckedStateChangeListener
    public final void onCheckedChanged(COUIChipGroup cOUIChipGroup, List list) {
        MyAlbumSetTabFragment.a.invoke$lambda$2(this.f8972a, cOUIChipGroup, list);
    }
}
