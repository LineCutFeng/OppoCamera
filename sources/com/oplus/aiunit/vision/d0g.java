package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import com.oplus.cutoutEffect.VFXTextureView;
import com.oplus.gallery.foundation.util.systemcore.TemperatureThreshold;
import com.oplus.gallery.photo_page.ui.section.liftandshift.EffectState;
import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.f;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.LiftShiftProductTracker;
import com.oplus.gallery.photopager.d;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class d0g extends Lambda implements Function0<h0g> {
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
            PhotoLnSSection.b0(this.this$0);
        }
    }

    /* compiled from: PhotoLnSSection.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function1<PointF, Unit> {
        final /* synthetic */ h0g $this_apply;
        final /* synthetic */ PhotoLnSSection this$0;

        /* compiled from: PhotoLnSSection.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onShortLongPressCallback], phone temperature is too high, unable to execute L&S";
            }
        }

        /* compiled from: PhotoLnSSection.kt */
        /* renamed from: com.oplus.aiunit.vision.d0g$b$b  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0144b extends Lambda implements Function0<String> {
            final /* synthetic */ long $attachLayTime;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0144b(long j) {
                super(0);
                this.$attachLayTime = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[onShortLongPressCallback] create lns overlay cost time=");
                long j = this.$attachLayTime;
                kg8 kg8 = kg8.f6299a;
                return wr3.a(j, sb);
            }
        }

        /* compiled from: PhotoLnSSection.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<Unit> {
            final /* synthetic */ h0g $this_apply;
            final /* synthetic */ PhotoLnSSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(h0g h0g, PhotoLnSSection photoLnSSection) {
                super(0);
                this.$this_apply = h0g;
                this.this$0 = photoLnSSection;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.$this_apply.b.K().m("onHandUpCallback");
                PhotoLnSSection photoLnSSection = this.this$0;
                int i = PhotoLnSSection.F;
                photoLnSSection.h0("onHandUpCallback");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PhotoLnSSection photoLnSSection, h0g h0g) {
            super(1);
            this.this$0 = photoLnSSection;
            this.$this_apply = h0g;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PointF pointF) {
            invoke(pointF);
            return Unit.INSTANCE;
        }

        public final void invoke(PointF pointF) {
            boolean z;
            View h0;
            VFXTextureView vFXTextureView;
            d e0;
            d e02;
            String str;
            d e03;
            Intrinsics.checkNotNullParameter(pointF, "touchPosition");
            PhotoLnSSection photoLnSSection = this.this$0;
            int i = PhotoLnSSection.F;
            PhotoPagerSection e04 = photoLnSSection.e0();
            if (e04 != null && e04.l0()) {
                kg8.K("PhotoLnSSection", "[onShortLongPressCallback], but photo pager is scrolling", null);
                return;
            }
            PhotoLnSSection photoLnSSection2 = this.this$0;
            PhotoPagerSection e05 = photoLnSSection2.e0();
            if (e05 == null || (e03 = e05.e0(photoLnSSection2.W())) == null) {
                kg8.K("PhotoLnSSection", "detectContentFirstFrameIsReady , photoSlot is null", null);
                z = false;
            } else {
                z = e03.l.a(d.c.b.b);
            }
            if (!z) {
                kg8.K("PhotoLnSSection", "[onShortLongPressCallback] , but content first frame is not ready", null);
            } else if (!uul.b(TemperatureThreshold.MAX_TEMPERATURE_ALLOWED_FOR_LNS_LEVEL)) {
                kg8.P("PhotoLnSSection", null, a.INSTANCE, 2);
                h2h g0 = this.this$0.g0();
                long currentTimeMillis = System.currentTimeMillis() - this.$this_apply.b.K().i;
                g0.getClass();
                Intrinsics.checkNotNullParameter("highTemperature", "lnsResult");
                w5i w5i = g0.d;
                w5i.getClass();
                Intrinsics.checkNotNullParameter("highTemperature", "lnsResult");
                LiftShiftProductTracker liftShiftProductTracker = w5i.d;
                liftShiftProductTracker.getClass();
                Intrinsics.checkNotNullParameter("highTemperature", "lnsResult");
                if (bi8.G()) {
                    kg8.i("LiftShiftProductTracker", new bnb(currentTimeMillis, "highTemperature"), 2);
                }
                PhotoItemViewData d = liftShiftProductTracker.d();
                if (d == null || (str = d.f) == null) {
                    str = "";
                }
                Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new cnb(liftShiftProductTracker, str, liftShiftProductTracker.c(), "highTemperature", currentTimeMillis, null), 3, null);
            } else {
                PhotoPagerSection e06 = this.this$0.e0();
                if (e06 != null && (h0 = e06.h0()) != null) {
                    h0g h0g = this.$this_apply;
                    PhotoLnSSection photoLnSSection3 = this.this$0;
                    if (h0g.f4880a == null) {
                        kg8.K("PhotoLnSSection", "[onShortLongPressCallback] context is null, can not notifyLnsFocusSlot!", null);
                        return;
                    }
                    kg8.e("PhotoLnSSection", "[onShortLongPressCallback] start notifyLnsFocusSlot", null);
                    PhotoViewModel photoViewModel = h0g.b;
                    com.oplus.gallery.photo_page.viewmodel.liftandshift.b K = photoViewModel.K();
                    isb isb = new isb(photoViewModel, h0);
                    nsb nsb = new nsb(photoLnSSection3.j);
                    K.getClass();
                    Intrinsics.checkNotNullParameter(isb, "viewFrameExtractor");
                    Intrinsics.checkNotNullParameter(pointF, "touchPosition");
                    Intrinsics.checkNotNullParameter(nsb, "slotPoseRetriever");
                    if (K.k != null) {
                        kg8.l("PhotoLnSViewModel", 3, "[notifyLnsFocusSlot] isOliveLongPressHandling=true, skip LNS.", null);
                    } else {
                        qlc q = K.q();
                        if (q == null) {
                            kg8.l("PhotoLnSViewModel", 3, "[notifyLnsFocusSlot] mediaItem get from mediaItemGetter is null", null);
                        } else {
                            K.m("cancel last one");
                            K.f = BuildersKt__Builders_commonKt.launch$default(K, Dispatchers.getIO().plus(tfj.f10336a), null, new f(q, K, isb, pointF, nsb, null), 2, null);
                        }
                    }
                    kxf kxf = photoLnSSection3.l;
                    if (kxf != null) {
                        PhotoPagerSection e07 = photoLnSSection3.e0();
                        if (!(e07 == null || (e02 = e07.e0(photoLnSSection3.W())) == null)) {
                            e02.d(kxf);
                        }
                        photoLnSSection3.l = null;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis();
                    vmb d0 = photoLnSSection3.d0();
                    d0.getClass();
                    Context context = h0g.f4880a;
                    Intrinsics.checkNotNullParameter(context, "context");
                    rqb rqb = d0.f11328a;
                    rqb.getClass();
                    Intrinsics.checkNotNullParameter(context, "context");
                    kg8.i("LnSEffectImpl_Domestic", new lqb(rqb), 2);
                    EffectState effectState = rqb.p;
                    if (effectState == EffectState.HIDE || effectState == EffectState.UNINIT) {
                        rqb.a();
                        rqb.q = fqb.LONG_PRESS;
                        rqb.p = EffectState.INITIALIZING;
                        ArrayList<RectF> arrayList = rqb.c;
                        if (arrayList != null) {
                            arrayList.clear();
                        }
                        vFXTextureView = new VFXTextureView(context);
                        AssetManager assets = context.getAssets();
                        nqb nqb = new nqb(rqb);
                        vFXTextureView.f13287a.c(assets);
                        vFXTextureView.d = nqb;
                        if (bq4.e("feature_is_support_lns_dot_matrix_effect", false, 6)) {
                            vFXTextureView.setEffectType(1);
                        } else {
                            vFXTextureView.setEffectType(0);
                        }
                        rqb.f9577a = vFXTextureView;
                    } else {
                        kg8.P("LnSEffectImpl_Domestic", null, mqb.INSTANCE, 2);
                        vFXTextureView = null;
                    }
                    if (vFXTextureView != null) {
                        PhotoPagerSection e08 = photoLnSSection3.e0();
                        if (e08 == null || (e0 = e08.e0(photoLnSSection3.W())) == null) {
                            kg8.K("PhotoLnSSection", "liftAndShiftEffect createView, photoSlot is null", null);
                            return;
                        }
                        kxf kxf2 = new kxf(vFXTextureView);
                        e0.c(kxf2);
                        photoLnSSection3.l = kxf2;
                    }
                    kg8.i("PhotoLnSSection", new C0144b(currentTimeMillis2), 2);
                    photoLnSSection3.f0().e = new c(h0g, photoLnSSection3);
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d0g(PhotoLnSSection photoLnSSection) {
        super(0);
        this.this$0 = photoLnSSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final h0g invoke() {
        PhotoLnSSection photoLnSSection = this.this$0;
        int i = PhotoLnSSection.F;
        h0g h0g = new h0g(photoLnSSection.B(), this.this$0.D());
        PhotoLnSSection photoLnSSection2 = this.this$0;
        h0g.f = new a(photoLnSSection2);
        h0g.d = new b(photoLnSSection2, h0g);
        return h0g;
    }
}
