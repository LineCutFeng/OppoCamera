package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenSection.kt */
/* loaded from: classes9.dex */
public final class y7f extends Lambda implements Function1<PhotoPageManagementViewModel.PageTransitionState, Unit> {
    final /* synthetic */ PhotoBrightenSection this$0;

    /* compiled from: PhotoBrightenSection.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12444a;

        static {
            int[] iArr = new int[PhotoPageManagementViewModel.PageTransitionState.values().length];
            try {
                iArr[PhotoPageManagementViewModel.PageTransitionState.PRESENTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPageManagementViewModel.PageTransitionState.EXITING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12444a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y7f(PhotoBrightenSection photoBrightenSection) {
        super(1);
        this.this$0 = photoBrightenSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoPageManagementViewModel.PageTransitionState pageTransitionState) {
        invoke(pageTransitionState);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoPageManagementViewModel.PageTransitionState pageTransitionState) {
        int i;
        kg8.b("PhotoBrightenSection", 3, "subscribeLiveData. Transition state changed. state=" + pageTransitionState);
        if (pageTransitionState == null) {
            i = -1;
        } else {
            i = a.f12444a[pageTransitionState.ordinal()];
        }
        if (i == 1) {
            PhotoBrightenSection photoBrightenSection = this.this$0;
            int i2 = PhotoBrightenSection.r;
            photoBrightenSection.j0(photoBrightenSection.f0());
        } else if (i == 2) {
            PhotoBrightenSection photoBrightenSection2 = this.this$0;
            int i3 = PhotoBrightenSection.r;
            photoBrightenSection2.j0(false);
        }
    }
}
