package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.animation.LinearInterpolator;
import com.oplus.cutoutEffect.Sprite;
import com.oplus.gallery.business.renderer.olive.OLiveState;
import com.oplus.gallery.photo_page.ui.section.liftandshift.EffectState;
import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class mzf extends Lambda implements Function1<PointF, Unit> {
    final /* synthetic */ tkb $launchParams;
    final /* synthetic */ PhotoLnSSection this$0;

    /* compiled from: PhotoLnSSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ PhotoLnSSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoLnSSection photoLnSSection) {
            super(0);
            this.this$0 = photoLnSSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            if (this.this$0.D().M().h.getValue() == OLiveState.VIDEO) {
                this.this$0.D().M().x();
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mzf(PhotoLnSSection photoLnSSection, tkb tkb) {
        super(1);
        this.this$0 = photoLnSSection;
        this.$launchParams = tkb;
    }

    public final void invoke(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "touchPoint");
        PhotoLnSSection photoLnSSection = this.this$0;
        a aVar = new a(photoLnSSection);
        int i = PhotoLnSSection.F;
        photoLnSSection.k0("showLnSResultView.onDragStartCallback", aVar);
        PhotoLnSSection photoLnSSection2 = this.this$0;
        tkb tkb = this.$launchParams;
        vmb d0 = photoLnSSection2.d0();
        pxf pxf = new pxf(photoLnSSection2, tkb, pointF);
        d0.getClass();
        Intrinsics.checkNotNullParameter(pxf, "endListener");
        rqb rqb = d0.f11328a;
        rqb.getClass();
        Intrinsics.checkNotNullParameter(pxf, "endListener");
        kg8.i("LnSEffectImpl_Domestic", yqb.INSTANCE, 2);
        rqb.q = fqb.PRE_DRAG;
        if (rqb.p == EffectState.SHOW) {
            arb arb = new arb(pxf, rqb);
            ValueAnimator valueAnimator = rqb.j;
            if (!(valueAnimator != null && valueAnimator.isRunning())) {
                ValueAnimator valueAnimator2 = rqb.m;
                if (!(valueAnimator2 != null && valueAnimator2.isRunning())) {
                    arb.invoke();
                }
            }
            rqb.g(rqb.j, 10);
            rqb.g(rqb.g, 10);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            ArrayList<Sprite> arrayList = rqb.b;
            LinkedHashSet linkedHashSet2 = rqb.f;
            if (arrayList != null) {
                int i2 = 0;
                for (Object obj : arrayList) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Sprite sprite = (Sprite) obj;
                    if (!linkedHashSet2.contains(Integer.valueOf(i2))) {
                        linkedHashSet.add(sprite);
                    }
                    i2 = i3;
                }
            }
            if (!linkedHashSet2.isEmpty()) {
                ValueAnimator valueAnimator3 = rqb.g;
                if (valueAnimator3 != null && valueAnimator3.isRunning()) {
                    ValueAnimator valueAnimator4 = rqb.h;
                    if (!(valueAnimator4 != null && valueAnimator4.isRunning())) {
                        ValueAnimator valueAnimator5 = rqb.h;
                        if (valueAnimator5 != null) {
                            valueAnimator5.cancel();
                        }
                        rqb.h = rqb.d(false, linkedHashSet, null);
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    ofFloat.setDuration(350L);
                    ofFloat.setInterpolator(new LinearInterpolator());
                    Intrinsics.checkNotNull(ofFloat);
                    ofFloat.addListener(new lrb());
                    ofFloat.addUpdateListener(new eqb(linkedHashSet, 0));
                    ofFloat.addListener(new krb(rqb));
                    ofFloat.start();
                    rqb.i = ofFloat;
                }
            }
            rqb.r = new dqb(rqb, arb);
        }
        PhotoPageManagementViewModel.n(this.this$0.D().S(), true, null, 6);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PointF pointF) {
        invoke(pointF);
        return Unit.INSTANCE;
    }
}
