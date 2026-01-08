package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.brf;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.details.DetailsPanelTransitionStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailsModeLifecycleContract.kt */
/* loaded from: classes9.dex */
public final class uf5 extends Lambda implements Function1<DetailsPanelTransitionStatus, Unit> {
    final /* synthetic */ vf5 this$0;

    /* compiled from: DetailsModeLifecycleContract.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f10784a;

        static {
            int[] iArr = new int[DetailsPanelTransitionStatus.values().length];
            try {
                iArr[DetailsPanelTransitionStatus.EnterEnd.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DetailsPanelTransitionStatus.ExitEnd.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10784a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uf5(vf5 vf5) {
        super(1);
        this.this$0 = vf5;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(DetailsPanelTransitionStatus detailsPanelTransitionStatus) {
        invoke(detailsPanelTransitionStatus);
        return Unit.INSTANCE;
    }

    public final void invoke(DetailsPanelTransitionStatus detailsPanelTransitionStatus) {
        PhotoPagerSection photoPagerSection;
        Intrinsics.checkNotNullParameter(detailsPanelTransitionStatus, "it");
        int i = a.f10784a[detailsPanelTransitionStatus.ordinal()];
        if (i == 1) {
            PhotoPagerSection photoPagerSection2 = (PhotoPagerSection) this.this$0.c.invoke().w1().getSections().a(PhotoPagerSection.class);
            if (photoPagerSection2 != null) {
                photoPagerSection2.f0(Boolean.TRUE, "Transition.EnterEnd");
            }
        } else if (i == 2 && (photoPagerSection = (PhotoPagerSection) this.this$0.c.invoke().w1().getSections().a(PhotoPagerSection.class)) != null) {
            photoPagerSection.f0(null, "Transition.ExitEnd");
        }
        brf I = this.this$0.o().I();
        I.getClass();
        Intrinsics.checkNotNullParameter(detailsPanelTransitionStatus, "status");
        kg8.c("PhotoDetailsViewModel", 3, new krf(detailsPanelTransitionStatus));
        bd2.g(I.n, detailsPanelTransitionStatus);
        int i2 = brf.a.f2481a[detailsPanelTransitionStatus.ordinal()];
        MutableLiveData<Boolean> mutableLiveData = I.m;
        if (i2 == 1) {
            bd2.f(mutableLiveData, Boolean.TRUE);
        } else if (i2 == 2) {
            bd2.f(mutableLiveData, Boolean.FALSE);
        }
    }
}
