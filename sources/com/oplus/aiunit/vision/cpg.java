package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class cpg extends Lambda implements Function1<PhotoPageManagementViewModel.FirstFrameRenderingStatus, Unit> {
    final /* synthetic */ PhotoPagerSection this$0;

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoPagerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoPagerSection photoPagerSection) {
            super(0);
            this.this$0 = photoPagerSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[firstFrameRenderingStatus] isRequestingSwipeableFromRenderingStatus=" + this.this$0.E;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cpg(PhotoPagerSection photoPagerSection) {
        super(1);
        this.this$0 = photoPagerSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoPageManagementViewModel.FirstFrameRenderingStatus firstFrameRenderingStatus) {
        invoke(firstFrameRenderingStatus);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoPageManagementViewModel.FirstFrameRenderingStatus firstFrameRenderingStatus) {
        PhotoPagerSection photoPagerSection = this.this$0;
        PathInterpolator pathInterpolator = PhotoPagerSection.X;
        PhotoInputArgumentsViewModel.c value = photoPagerSection.D().J().n.getValue();
        boolean z = false;
        boolean z2 = true;
        if (value != null ? value.y : false) {
            PhotoPageManagementViewModel.FirstFrameRenderingStatus value2 = this.this$0.D().S().O.getValue();
            if (!(value2 == null || value2 == PhotoPageManagementViewModel.FirstFrameRenderingStatus.NONE_READY)) {
                z = true;
            }
            z2 = z;
        }
        photoPagerSection.E = z2;
        kg8.z("PhotoPagerSection", null, new a(this.this$0));
        this.this$0.K0();
    }
}
