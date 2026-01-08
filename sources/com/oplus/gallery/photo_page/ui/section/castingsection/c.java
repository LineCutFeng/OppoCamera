package com.oplus.gallery.photo_page.ui.section.castingsection;

import android.graphics.RectF;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.epm;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.sig;
import com.oplus.aiunit.vision.x5a;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoCastingSection.kt */
/* loaded from: classes9.dex */
public final class c extends Lambda implements Function1<PhotoPagerSection.f, Unit> {
    final /* synthetic */ cla<PhotoFragment, PhotoViewModel> $sectionPage;
    final /* synthetic */ PhotoCastingSection this$0;

    /* compiled from: PhotoCastingSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $enableGestureY;
        final /* synthetic */ float $gestureDeltaY;
        final /* synthetic */ boolean $isResBottomInContainer;
        final /* synthetic */ boolean $isResTopInContainer;
        final /* synthetic */ float $translateY;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, boolean z2, boolean z3, float f, float f2) {
            super(0);
            this.$isResTopInContainer = z;
            this.$isResBottomInContainer = z2;
            this.$enableGestureY = z3;
            this.$gestureDeltaY = f;
            this.$translateY = f2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "focusSlotTransformUpdatedListener isResTopInContainer=" + this.$isResTopInContainer + " isResBottomInContainer=" + this.$isResBottomInContainer + " enableGestureY=" + this.$enableGestureY + " gestureDeltaY=" + this.$gestureDeltaY + " translateY=" + this.$translateY;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(PhotoCastingSection photoCastingSection, cla<PhotoFragment, PhotoViewModel> cla) {
        super(1);
        this.this$0 = photoCastingSection;
        this.$sectionPage = cla;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoPagerSection.f fVar) {
        invoke(fVar);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoPagerSection.f fVar) {
        PhotoCastingSection.a aVar;
        int i;
        int i2;
        float f;
        Intrinsics.checkNotNullParameter(fVar, "slotTransformPose");
        PhotoCastingSection photoCastingSection = this.this$0;
        cla<PhotoFragment, PhotoViewModel> cla = this.$sectionPage;
        Boolean value = photoCastingSection.D().P().h().e.getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool) || (aVar = photoCastingSection.g) == PhotoCastingSection.a.SLIDING_DOWN) {
            return;
        }
        if (aVar != PhotoCastingSection.a.SNAPBACK) {
            float f2 = fVar.h;
            if (f2 > 0.0f && (i = fVar.j) > 0 && (i2 = fVar.k) > 0) {
                RectF rectF = fVar.o;
                float f3 = (float) i;
                float centerX = rectF.centerX() - (f3 * 0.5f);
                float f4 = (float) i2;
                float centerY = rectF.centerY() - (f4 * 0.5f);
                float f5 = rectF.top;
                boolean z = f5 >= 0.0f && f5 <= f4;
                float f6 = rectF.bottom;
                boolean z2 = f6 >= 0.0f && f6 <= f4;
                boolean z3 = z || z2;
                float f7 = z3 ? photoCastingSection.f : 0.0f;
                if (bi8.l()) {
                    kg8.c("PhotoCastingSection", 3, new a(z, z2, z3, f7, centerY));
                }
                sig h = cla.B0().P().h();
                float f8 = fVar.c / f2;
                float f9 = centerX / f3;
                float f10 = centerY / f4;
                float f11 = 0.0f / f3;
                float f12 = f7 / f4;
                if (Intrinsics.areEqual(h.e.getValue(), bool) && Float.compare(f8, 1.0f) != 0 && h.r) {
                    boolean z4 = !z3;
                    if ((Math.abs(h.v - f8) >= 0.001f || (Math.abs(((double) f8) - 1.0d) >= 0.0010000000474974513d && (Math.abs(f9 - h.s) >= 1.0E-6f || Math.abs(f10 - h.t) >= 1.0E-6f))) || !z4) {
                        float f13 = z3 ? h.t : f10;
                        boolean z5 = Math.abs(((double) f8) - 1.0d) < 0.0010000000474974513d;
                        float f14 = fVar.g;
                        boolean z6 = Math.abs(f14 - 0.0f) < 0.5f;
                        float[] fArr = new float[9];
                        fArr[0] = (!z5 || !z6) ? f9 : 0.0f;
                        fArr[1] = (!z5 || !z6) ? f13 : 0.0f;
                        fArr[2] = z5 ? 1.0f : f8;
                        fArr[3] = fVar.f14441a;
                        fArr[4] = fVar.b;
                        if (z6) {
                            f = 0.0f;
                        } else {
                            f = h.u;
                        }
                        fArr[5] = f;
                        fArr[6] = z6 ? 0.0f : f14;
                        fArr[7] = 0.0f;
                        fArr[8] = 0.0f;
                        x5a j6 = h.j6();
                        if (j6 != null) {
                            Intrinsics.checkNotNullParameter(fArr, "transformData");
                            epm.a aVar2 = new epm.a();
                            aVar2.d = fArr[0];
                            aVar2.e = fArr[1];
                            aVar2.c = fArr[2];
                            aVar2.f3797a = fArr[3];
                            aVar2.b = fArr[4];
                            aVar2.f = fArr[5];
                            aVar2.g = fArr[6];
                            aVar2.h = false;
                            aVar2.j = f11;
                            aVar2.i = z3;
                            aVar2.k = f12;
                            j6.C6(new epm(aVar2), null);
                        }
                        h.s = f9;
                        h.t = f13;
                        h.u = f14;
                        h.v = f8;
                    }
                }
            }
        } else if (!fVar.n) {
            photoCastingSection.g = PhotoCastingSection.a.IDLE;
        }
    }
}
