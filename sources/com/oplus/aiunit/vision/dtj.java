package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.oplus.gallery.albumsetpage.R$dimen;
import com.oplus.gallery.albumsetpage.selection.pictures.viewmodel.SelectionMediaTypeAlbumSetVM;
import com.oplus.gallery.basebiz.R$string;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectionMediaGroupViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class dtj extends fm1<SelectionMediaTypeAlbumSetVM> {
    public final Function0<ViewModelStoreOwner> x;
    public final String y;
    public final int z = R$dimen.media_group_title_padding_horizontal;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dtj(Context context, Bundle bundle, ssj ssj, tsj tsj, c9e c9e, usj usj) {
        super(context, 4, bundle, tsj, c9e, usj);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ssj, "viewModelStoreOwner");
        Intrinsics.checkNotNullParameter(tsj, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(usj, "onParentWidthGet");
        this.x = ssj;
        String string = context.getString(R$string.common_title_mediatype);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.y = string;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final String d() {
        return "SelectionMediaGroupViewDataBinding";
    }

    @Override // com.oplus.aiunit.vision.fm1
    public final String s() {
        return this.y;
    }

    @Override // com.oplus.aiunit.vision.fm1
    public final int u() {
        return this.z;
    }

    /* Return type fixed from 'com.oplus.gallery.albumsetpage.allalbum.viewmodel.BaseFooterAlbumSetViewModel' to match base method */
    @Override // com.oplus.aiunit.vision.fm1
    public final SelectionMediaTypeAlbumSetVM x() {
        return (SelectionMediaTypeAlbumSetVM) new ViewModelProvider(this.x.invoke()).get(SelectionMediaTypeAlbumSetVM.class);
    }
}
