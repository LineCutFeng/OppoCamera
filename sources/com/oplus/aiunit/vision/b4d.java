package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.gallery.albumsetpage.R$dimen;
import com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment;
import com.oplus.gallery.albumsetpage.allalbum.ui.f;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.MoreAlbumSetViewModel;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.R$style;
import kotlin.Function;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MoreGroupViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nMoreGroupViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoreGroupViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewdata/MoreGroupViewDataBinding\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,101:1\n147#2,8:102\n*S KotlinDebug\n*F\n+ 1 MoreGroupViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewdata/MoreGroupViewDataBinding\n*L\n91#1:102,8\n*E\n"})
/* loaded from: classes8.dex */
public final class b4d extends fm1<MoreAlbumSetViewModel> {
    public final Function0<ViewModelStoreOwner> x;
    public final String y;
    public LiveData<Boolean> z;

    /* compiled from: MoreGroupViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f2217a;

        public a(a4d a4d) {
            Intrinsics.checkNotNullParameter(a4d, "function");
            this.f2217a = a4d;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f2217a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f2217a;
        }

        public final int hashCode() {
            return this.f2217a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f2217a.invoke(obj);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b4d(Context context, f.j jVar, f.j jVar2, MainTabAlbumSetFragment.b.a aVar, f.k kVar) {
        super(context, 5, null, jVar2, aVar, kVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jVar, "viewModelStoreOwner");
        Intrinsics.checkNotNullParameter(jVar2, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(kVar, "onParentWidthGet");
        this.x = jVar;
        String string = context.getString(R$string.album_group_more_project);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.y = string;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final String d() {
        return "MoreGroupViewDataBinding";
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
    public final MoreAlbumSetViewModel x() {
        MoreAlbumSetViewModel moreAlbumSetViewModel = (MoreAlbumSetViewModel) new ViewModelProvider(this.x.invoke()).get(MoreAlbumSetViewModel.class);
        LiveData<Boolean> liveData = this.z;
        if (liveData != null) {
            liveData.observe(this.h.invoke(), new a(new a4d(moreAlbumSetViewModel)));
        }
        return moreAlbumSetViewModel;
    }
}
