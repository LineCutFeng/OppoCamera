package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.sharepage.ShareGalleryAdapter;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import com.oplus.gallery.sharepage.widget.CustomDefaultItemAnimator;
import com.oplus.gallery.sharepage.widget.ShareGalleryRecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ShareViewBinding.kt */
/* loaded from: classes10.dex */
public final class pak extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ ShareViewBinding this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pak(ShareViewBinding shareViewBinding) {
        super(1);
        this.this$0 = shareViewBinding;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        Drawable drawable;
        MutableLiveData<i7k> mutableLiveData;
        ShareViewBinding shareViewBinding = this.this$0;
        Intrinsics.checkNotNull(bool);
        boolean booleanValue = bool.booleanValue();
        StringBuilder sb = new StringBuilder("initGalleryView:galleryAdaptorDrawable:");
        ShareInnerViewModel shareInnerViewModel = shareViewBinding.T;
        sb.append((shareInnerViewModel == null || (mutableLiveData = shareInnerViewModel.f0) == null) ? null : mutableLiveData.getValue());
        kg8.b("ShareViewBinding", 3, sb.toString());
        ShareGalleryRecyclerView shareGalleryRecyclerView = shareViewBinding.l;
        if (shareGalleryRecyclerView != null) {
            shareGalleryRecyclerView.setVisibility(((Boolean) shareViewBinding.c0.getValue()).booleanValue() ^ true ? 4 : 0);
            ShareInnerViewModel shareInnerViewModel2 = shareViewBinding.T;
            if (shareInnerViewModel2 != null) {
                Context context = shareGalleryRecyclerView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ShareGalleryAdapter shareGalleryAdapter = new ShareGalleryAdapter(context, shareViewBinding.b, shareInnerViewModel2, new cak(shareInnerViewModel2));
                shareViewBinding.m = shareGalleryAdapter;
                shareGalleryRecyclerView.setAdapter(shareGalleryAdapter);
                shareViewBinding.n = new mj5(shareGalleryAdapter);
                Context context2 = shareGalleryRecyclerView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                Intrinsics.checkNotNullParameter(context2, "context");
                for (int i = 0; i < 4; i++) {
                    shareGalleryAdapter.n.add(shareGalleryAdapter.A(context2));
                }
                i7k value = shareInnerViewModel2.f0.getValue();
                if (!(value == null || (drawable = value.e) == null)) {
                    kg8.b("ShareGalleryAdapter", 3, "setDrawable: set placeHolderDrawable");
                    shareGalleryAdapter.h = drawable;
                }
                shareGalleryAdapter.k = value;
                shareGalleryRecyclerView.setReverseLayout(booleanValue);
                int i2 = shareInnerViewModel2.G;
                if (i2 != -1) {
                    shareInnerViewModel2.D.setValue(Integer.valueOf(i2));
                }
                Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(shareInnerViewModel2), tfj.f(Dispatchers.INSTANCE), null, new y7k(shareInnerViewModel2, null), 2, null);
            }
            shareGalleryRecyclerView.setItemAnimator(new CustomDefaultItemAnimator());
        }
    }
}
