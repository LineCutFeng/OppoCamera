package com.oplus.aiunit.vision;

import android.widget.ImageView;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoThumbLineSection.kt */
/* loaded from: classes9.dex */
public final class i0h extends Lambda implements Function1<PhotoPageManagementViewModel.PageTransitionState, Unit> {
    final /* synthetic */ PhotoThumbLineSection this$0;

    /* compiled from: PhotoThumbLineSection.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5309a;

        static {
            int[] iArr = new int[PhotoPageManagementViewModel.PageTransitionState.values().length];
            try {
                iArr[PhotoPageManagementViewModel.PageTransitionState.EXITING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPageManagementViewModel.PageTransitionState.DESTROYED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f5309a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i0h(PhotoThumbLineSection photoThumbLineSection) {
        super(1);
        this.this$0 = photoThumbLineSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoPageManagementViewModel.PageTransitionState pageTransitionState) {
        invoke(pageTransitionState);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoPageManagementViewModel.PageTransitionState pageTransitionState) {
        int i = pageTransitionState == null ? -1 : a.f5309a[pageTransitionState.ordinal()];
        ImageView imageView = null;
        if (i == 1 || i == 2) {
            ImageView imageView2 = this.this$0.f;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivThumbLinePreviewMask");
            } else {
                imageView = imageView2;
            }
            imageView.setVisibility(4);
            return;
        }
        kg8.e("PhotoThumbLineSection", "[subscribeLiveDataFromViewModel] not care page transition state", null);
    }
}
