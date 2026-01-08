package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.ViewGroup;
import com.oplus.aiunit.vision.hzg;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.d;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.t;
import com.oplus.gallery.photo_page.viewmodel.reactivefold.PhotoReactiveFoldViewModel;
import com.oplus.gallery.photo_page.widget.recyclerview.ThumbLineRecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoThumbLineSection.kt */
@SourceDebugExtension({"SMAP\nPhotoThumbLineSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoThumbLineSection.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/PhotoThumbLineSection$subscribeLiveDataFromViewModel$5\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1270:1\n329#2,4:1271\n*S KotlinDebug\n*F\n+ 1 PhotoThumbLineSection.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/PhotoThumbLineSection$subscribeLiveDataFromViewModel$5\n*L\n731#1:1271,4\n*E\n"})
/* loaded from: classes9.dex */
public final class j0h extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ PhotoThumbLineSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j0h(PhotoThumbLineSection photoThumbLineSection) {
        super(1);
        this.this$0 = photoThumbLineSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        PhotoReactiveFoldViewModel.FoldStatus foldStatus;
        ThumbLineRecyclerView thumbLineRecyclerView = this.this$0.g;
        if (thumbLineRecyclerView != null) {
            ViewGroup.LayoutParams layoutParams = thumbLineRecyclerView.getLayoutParams();
            if (layoutParams != null) {
                Intrinsics.checkNotNull(num);
                layoutParams.height = num.intValue();
                thumbLineRecyclerView.setLayoutParams(layoutParams);
                ThumbLineRecyclerView thumbLineRecyclerView2 = this.this$0.g;
                eng eng = null;
                if (thumbLineRecyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvThumbLine");
                    thumbLineRecyclerView2 = null;
                }
                Context context = thumbLineRecyclerView2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                boolean z = false;
                if (ogj.k(context)) {
                    PhotoReactiveFoldViewModel.b value = PhotoThumbLineSection.b0(this.this$0).W().d.getValue();
                    if (!((value == null || (foldStatus = value.b) == null || foldStatus.isOpened()) ? false : true)) {
                        z = true;
                    }
                }
                PhotoCoordinateLayoutInfoManager photoCoordinateLayoutInfoManager = this.this$0.i;
                if (photoCoordinateLayoutInfoManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutInfoManager");
                    photoCoordinateLayoutInfoManager = null;
                }
                ((d) photoCoordinateLayoutInfoManager.b.getValue()).u = z;
                ((t) photoCoordinateLayoutInfoManager.c.getValue()).r = z;
                photoCoordinateLayoutInfoManager.f14483a.b = z;
                eng eng2 = this.this$0.n;
                if (eng2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPagerContract");
                } else {
                    eng = eng2;
                }
                eng.getClass();
                eng.h(hzg.b.i.f5298a);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
    }
}
