package com.oplus.gallery.photo_page.ui.section.photopagersection;

import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.h2h;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nkg;
import com.oplus.aiunit.vision.qi8;
import com.oplus.gallery.addon.app.OplusJankWrapper;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class x extends ViewPager.g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoPagerSection f14449a;

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $state;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$state = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onPageScrollStateChanged-state:" + this.$state;
        }
    }

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ int $state;
        final /* synthetic */ PhotoPagerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PhotoPagerSection photoPagerSection, int i) {
            super(0);
            this.this$0 = photoPagerSection;
            this.$state = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            PhotoPagerSection photoPagerSection = this.this$0;
            photoPagerSection.S = this.$state;
            PhotoPageManagementViewModel S = photoPagerSection.D().S();
            int i = this.$state;
            S.getClass();
            kg8.c("PhotoPageManagementViewModel", 3, new nkg(i));
            PhotoPageManagementViewModel.I(S.v, Integer.valueOf(i));
            S.w.setValue(Integer.valueOf(i));
            boolean z = true;
            if (this.$state == 0) {
                PhotoInputArgumentsViewModel.c value = PhotoPagerSection.a0(this.this$0).J().n.getValue();
                Integer valueOf = value != null ? Integer.valueOf(value.D) : null;
                if (valueOf != null && valueOf.intValue() == 1) {
                    h2h a0 = PhotoPagerSection.a0(this.this$0).a0();
                    a0.j(a0, "photoPreviewSlide");
                }
            }
            if (this.$state != 0) {
                z = false;
            }
            PhotoPagerSection.M0(this.this$0, PhotoPagerSection.TriggerSceneType.SCROLL_STATE_CHANGE, false, z, 30);
        }
    }

    public x(PhotoPagerSection photoPagerSection) {
        this.f14449a = photoPagerSection;
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
    public final void a(int i) {
        a aVar = new a(i);
        PhotoPagerSection photoPagerSection = this.f14449a;
        qi8.c(aVar, new b(photoPagerSection, i));
        if (i == 0) {
            boolean z = OplusJankWrapper.f13292a;
            OplusJankWrapper.c(PhotoPagerSection.a0(photoPagerSection).getContext(), 14, "PHOTO_PAGER_SCROLL", OplusJankWrapper.ScrollState.Idle);
        } else if (i == 1) {
            boolean z2 = OplusJankWrapper.f13292a;
            OplusJankWrapper.c(PhotoPagerSection.a0(photoPagerSection).getContext(), 14, "PHOTO_PAGER_SCROLL", OplusJankWrapper.ScrollState.Drag);
        }
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
    public final void b(int i, float f, int i2) {
        boolean z;
        boolean z2;
        PhotoPagerSection photoPagerSection = this.f14449a;
        PhotoPagerSection.a0(photoPagerSection).S().j = i;
        PhotoPageManagementViewModel S = photoPagerSection.D().S();
        float f2 = S.k;
        S.k = f;
        boolean z3 = false;
        if (Math.abs(f2 - f) <= 0.5f) {
            if (f2 == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (f == 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    return;
                }
            }
        }
        if (S.k == 0.0f) {
            z3 = true;
        }
        MutableLiveData<Integer> mutableLiveData = S.i;
        if (z3) {
            PhotoPageManagementViewModel.I(mutableLiveData, 0);
            return;
        }
        int g = e7j.g(S.c.H());
        if (g == -1) {
            PhotoPageManagementViewModel.I(mutableLiveData, 0);
        } else if (g == S.j) {
            PhotoPageManagementViewModel.I(mutableLiveData, 1);
        } else {
            PhotoPageManagementViewModel.I(mutableLiveData, -1);
        }
    }
}
