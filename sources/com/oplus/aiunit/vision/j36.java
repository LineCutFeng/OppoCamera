package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class j36 extends Lambda implements Function0<Unit> {
    final /* synthetic */ AlbumViewData $data;
    final /* synthetic */ EditGroupType $realType;
    final /* synthetic */ EditShortcutAlbumSetViewModel $vm;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j36(EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel, EditGroupType editGroupType, AlbumViewData albumViewData) {
        super(0);
        this.$vm = editShortcutAlbumSetViewModel;
        this.$realType = editGroupType;
        this.$data = albumViewData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$vm.E(this.$realType, this.$data);
    }
}
