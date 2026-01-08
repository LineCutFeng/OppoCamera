package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumViewModel.kt */
/* loaded from: classes8.dex */
public final class zm0 extends Lambda implements Function0<String> {
    final /* synthetic */ int $index;
    final /* synthetic */ vbb $oldViewData;
    final /* synthetic */ int $viewDataIndex;
    final /* synthetic */ AlbumViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zm0(int i, vbb vbb, int i2, AlbumViewModel albumViewModel) {
        super(0);
        this.$index = i;
        this.$oldViewData = vbb;
        this.$viewDataIndex = i2;
        this.this$0 = albumViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "freeViewDataThumbnail index: " + this.$index + ", position: " + this.$oldViewData.getPosition() + ", viewDataIndex: " + this.$viewDataIndex + " thumbnailType=" + StyleData.getInt$default(this.this$0.getStyle(StyleType.TYPE_RECT_THUMB_STYLE), StyleData.KEY_THUMB_SIZE_TYPE, 0, 2, null);
    }
}
