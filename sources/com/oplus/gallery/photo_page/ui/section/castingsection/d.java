package com.oplus.gallery.photo_page.ui.section.castingsection;

import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.sig;
import com.oplus.aiunit.vision.x5a;
import com.oplus.aiunit.vision.ype;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoCastingSection.kt */
/* loaded from: classes9.dex */
public final class d extends Lambda implements Function0<a> {
    final /* synthetic */ cla<PhotoFragment, PhotoViewModel> $sectionPage;

    /* compiled from: PhotoCastingSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends ViewPager.g {

        /* renamed from: a  reason: collision with root package name */
        public int f14351a;
        public final /* synthetic */ cla<PhotoFragment, PhotoViewModel> b;

        public a(cla<PhotoFragment, PhotoViewModel> cla) {
            this.b = cla;
        }

        @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
        public final void a(int i) {
            this.f14351a = i;
        }

        @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
        public final void b(int i, float f, int i2) {
            x5a j6;
            if (this.f14351a != 0) {
                sig h = this.b.B0().P().h();
                if (Intrinsics.areEqual(h.e.getValue(), Boolean.TRUE) && h.r && (j6 = h.j6()) != null) {
                    ype.a aVar = new ype.a();
                    aVar.f12661a = i;
                    aVar.b = f;
                    if (f >= 1.0f) {
                        kg8.o("PageScrollAction", "[build] positionOffset=" + aVar.b, null);
                        aVar.b = 0.9999999f;
                    }
                    j6.C6(new ype(aVar), null);
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(cla<PhotoFragment, PhotoViewModel> cla) {
        super(0);
        this.$sectionPage = cla;
    }

    @Override // kotlin.jvm.functions.Function0
    public final a invoke() {
        return new a(this.$sectionPage);
    }
}
