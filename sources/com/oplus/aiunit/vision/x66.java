package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutOpHelper.kt */
/* loaded from: classes8.dex */
public final class x66 extends Lambda implements Function0<String> {
    final /* synthetic */ EditGroupType $clickType;
    final /* synthetic */ int $index;
    final /* synthetic */ boolean $isAdd;
    final /* synthetic */ AlbumViewData $viewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x66(EditGroupType editGroupType, int i, boolean z, AlbumViewData albumViewData) {
        super(0);
        this.$clickType = editGroupType;
        this.$index = i;
        this.$isAdd = z;
        this.$viewData = albumViewData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "change shortcut state, type=" + this.$clickType + ", index=" + this.$index + ", isAdd=" + this.$isAdd + ", viewData=" + this.$viewData;
    }
}
