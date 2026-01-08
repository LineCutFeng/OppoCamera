package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.gallery.albumsetpage.R$dimen;
import com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment;
import com.oplus.gallery.albumsetpage.allalbum.ui.f;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.MediaTypeAlbumSetViewModel;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.R$style;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MediaGroupViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nMediaGroupViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaGroupViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewdata/MediaGroupViewDataBinding\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,76:1\n147#2,8:77\n*S KotlinDebug\n*F\n+ 1 MediaGroupViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewdata/MediaGroupViewDataBinding\n*L\n66#1:77,8\n*E\n"})
/* loaded from: classes8.dex */
public final class ilc extends fm1<MediaTypeAlbumSetViewModel> {
    public final Function0<ViewModelStoreOwner> x;
    public final String y;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ilc(Context context, f.j jVar, f.j jVar2, MainTabAlbumSetFragment.b.a aVar, f.b bVar) {
        super(context, 4, null, jVar2, aVar, bVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jVar, "viewModelStoreOwner");
        Intrinsics.checkNotNullParameter(jVar2, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(bVar, "onParentWidthGet");
        this.x = jVar;
        String string = context.getString(R$string.common_title_mediatype);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.y = string;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final String d() {
        return "MediaGroupViewDataBinding";
    }

    @Override // com.oplus.aiunit.vision.fm1, com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View j = super.j(viewGroup, i);
        COUITextView cOUITextView = this.o;
        if (cOUITextView != null) {
            cOUITextView.setTextAppearance(R$style.mainTabAlbumHeadLeftTitle);
        }
        return j;
    }

    @Override // com.oplus.aiunit.vision.fm1
    public final String s() {
        return this.y;
    }

    @Override // com.oplus.aiunit.vision.fm1
    public final void w() {
        super.w();
        int dimensionPixelOffset = this.f4837a.getResources().getDimensionPixelOffset(R$dimen.picked_album_set_horizontal_margin);
        COUITextView cOUITextView = this.o;
        if (cOUITextView != null) {
            cOUITextView.setPaddingRelative(dimensionPixelOffset, cOUITextView.getPaddingTop(), dimensionPixelOffset, cOUITextView.getPaddingBottom());
        }
    }

    /* Return type fixed from 'com.oplus.gallery.albumsetpage.allalbum.viewmodel.BaseFooterAlbumSetViewModel' to match base method */
    @Override // com.oplus.aiunit.vision.fm1
    public final MediaTypeAlbumSetViewModel x() {
        return (MediaTypeAlbumSetViewModel) new ViewModelProvider(this.x.invoke()).get(MediaTypeAlbumSetViewModel.class);
    }
}
