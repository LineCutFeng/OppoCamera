package com.oplus.gallery.photo_page.ui.section.supertext;

import android.content.Intent;
import android.graphics.Matrix;
import android.os.Handler;
import android.view.View;
import android.view.ViewStub;
import androidx.lifecycle.Observer;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.aiunit.vision.ajl;
import com.oplus.aiunit.vision.aoj;
import com.oplus.aiunit.vision.b9;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mwl;
import com.oplus.aiunit.vision.qyg;
import com.oplus.aiunit.vision.rc8;
import com.oplus.aiunit.vision.rwl;
import com.oplus.aiunit.vision.ryg;
import com.oplus.aiunit.vision.swl;
import com.oplus.aiunit.vision.twl;
import com.oplus.aiunit.vision.u38;
import com.oplus.aiunit.vision.uwl;
import com.oplus.aiunit.vision.uyg;
import com.oplus.aiunit.vision.vwl;
import com.oplus.aiunit.vision.vyg;
import com.oplus.aiunit.vision.wwl;
import com.oplus.aiunit.vision.wyg;
import com.oplus.aiunit.vision.xs7;
import com.oplus.aiunit.vision.xwl;
import com.oplus.aiunit.vision.xyg;
import com.oplus.aiunit.vision.ywl;
import com.oplus.aiunit.vision.zrf;
import com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.AbstractPhotoSection;
import com.oplus.gallery.photo_page.ui.DynamicVisibility;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.ui.section.supertext.TextOcrComponent;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.Status;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoSuperTextSection.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/supertext/PhotoSuperTextSection;", "Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoSuperTextSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSuperTextSection.kt\ncom/oplus/gallery/photo_page/ui/section/supertext/PhotoSuperTextSection\n+ 2 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,329:1\n127#2:330\n1#3:331\n*S KotlinDebug\n*F\n+ 1 PhotoSuperTextSection.kt\ncom/oplus/gallery/photo_page/ui/section/supertext/PhotoSuperTextSection\n*L\n52#1:330\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoSuperTextSection extends AbstractPhotoSection {
    public SuperTextSelectionLayout d;
    public ajl e;
    public final vyg f = new vyg(this);
    public final Matrix g = new Matrix();
    public final ryg h = new ryg(this);
    public final uyg i = new uyg(this);
    public final xyg j = new xyg(this);
    public final qyg k = new qyg(this);
    public TextOcrComponent l;

    /* compiled from: PhotoSuperTextSection.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14477a;

        static {
            int[] iArr = new int[Status.values().length];
            try {
                iArr[Status.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Status.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14477a = iArr;
        }
    }

    /* compiled from: PhotoSuperTextSection.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onViewCreated] why is pagerSection null, no config? CHECK CODE!";
        }
    }

    /* compiled from: PhotoSuperTextSection.kt */
    /* loaded from: classes9.dex */
    public static final class c implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14478a;

        public c(wyg wyg) {
            Intrinsics.checkNotNullParameter(wyg, "function");
            this.f14478a = wyg;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14478a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14478a;
        }

        public final int hashCode() {
            return this.f14478a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14478a.invoke(obj);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoSuperTextSection(aoj aoj) {
        super(aoj);
        Intrinsics.checkNotNullParameter(aoj, "sectionPage");
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void E(AppUiResponder.b bVar) {
        View view;
        Intrinsics.checkNotNullParameter(bVar, "config");
        Intrinsics.checkNotNullParameter(bVar, "config");
        TextOcrComponent textOcrComponent = this.l;
        if (textOcrComponent != null) {
            Intrinsics.checkNotNullParameter(bVar, "config");
            if (bVar.f14055a.b() && (view = textOcrComponent.b) != null) {
                view.post(new b9(textOcrComponent, 4));
            }
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void O(int i, int i2, Intent intent) {
        TextOcrComponent textOcrComponent = this.l;
        if (textOcrComponent != null && i2 == -1) {
            textOcrComponent.e = null;
            textOcrComponent.f(DynamicVisibility.HIDE_IMMEDIATELY);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void S(View view) {
        Unit unit;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(view, "view");
        D().T().n.observe(this, new c(new wyg(this)));
        PhotoPagerSection b0 = b0();
        if (b0 != null) {
            b0.t0(this.k);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.u("PhotoSuperTextSection", null, b.INSTANCE, 2);
        }
        PhotoPagerSection b02 = b0();
        if (b02 != null) {
            b02.x0(this.j);
        }
        TextOcrComponent textOcrComponent = new TextOcrComponent(this.f13946a);
        Intrinsics.checkNotNullParameter(view, "view");
        View inflate = ((ViewStub) view.findViewById(R$id.vs_text_ocr)).inflate();
        if (inflate != null) {
            textOcrComponent.b = inflate;
            textOcrComponent.f(DynamicVisibility.HIDE_IMMEDIATELY);
            inflate.setOnClickListener(new mwl(textOcrComponent, 0));
            new xs7(inflate, 0);
            textOcrComponent.b();
        }
        u38.a((Flow) textOcrComponent.f.getValue(), textOcrComponent, new swl(textOcrComponent));
        cla<PhotoFragment, PhotoViewModel> cla = textOcrComponent.f14479a;
        cla.B0().S().b0.observe(textOcrComponent, new TextOcrComponent.c(new twl(textOcrComponent)));
        cla.B0().T().n.observe(textOcrComponent, new TextOcrComponent.c(new uwl(textOcrComponent)));
        rc8 value = cla.B0().T().n.getValue();
        if (value != null) {
            TextOcrComponent.e(textOcrComponent, value, false, 2);
        }
        cla.B0().T().p.observe(textOcrComponent, new TextOcrComponent.c(new vwl(textOcrComponent)));
        cla.B0().I().t.observe(textOcrComponent, new TextOcrComponent.c(new wwl(textOcrComponent)));
        u38.a(new Flow<zrf>(cla.B0().S().f.b) { // from class: com.oplus.gallery.photo_page.ui.section.supertext.TextOcrComponent$subscribeLiveDataFromViewModel$$inlined$map$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Flow f14480a;

            {
                this.f14480a = r1;
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation] */
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(final FlowCollector<? super zrf> flowCollector, Continuation continuation) {
                Object collect = this.f14480a.collect(new FlowCollector() { // from class: com.oplus.gallery.photo_page.ui.section.supertext.TextOcrComponent$subscribeLiveDataFromViewModel$$inlined$map$1.2
                    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
                    /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        /*
                            r4 = this;
                            boolean r0 = r6 instanceof com.oplus.gallery.photo_page.ui.section.supertext.TextOcrComponent$subscribeLiveDataFromViewModel$$inlined$map$1.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L_0x0013
                            r0 = r6
                            com.oplus.gallery.photo_page.ui.section.supertext.TextOcrComponent$subscribeLiveDataFromViewModel$$inlined$map$1$2$1 r0 = (com.oplus.gallery.photo_page.ui.section.supertext.TextOcrComponent$subscribeLiveDataFromViewModel$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L_0x0013
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L_0x0018
                        L_0x0013:
                            com.oplus.gallery.photo_page.ui.section.supertext.TextOcrComponent$subscribeLiveDataFromViewModel$$inlined$map$1$2$1 r0 = new com.oplus.gallery.photo_page.ui.section.supertext.TextOcrComponent$subscribeLiveDataFromViewModel$$inlined$map$1$2$1
                            r0.<init>(r4, r6)
                        L_0x0018:
                            java.lang.Object r6 = r0.result
                            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L_0x0031
                            if (r2 != r3) goto L_0x0029
                            kotlin.ResultKt.throwOnFailure(r6)
                            goto L_0x0043
                        L_0x0029:
                            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                            r4.<init>(r5)
                            throw r4
                        L_0x0031:
                            kotlin.ResultKt.throwOnFailure(r6)
                            com.oplus.aiunit.vision.klg r5 = (com.oplus.aiunit.vision.klg) r5
                            com.oplus.aiunit.vision.zrf r5 = r5.e
                            r0.label = r3
                            kotlinx.coroutines.flow.FlowCollector r4 = r2
                            java.lang.Object r4 = r4.emit(r5, r0)
                            if (r4 != r1) goto L_0x0043
                            return r1
                        L_0x0043:
                            kotlin.Unit r4 = kotlin.Unit.INSTANCE
                            return r4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.supertext.TextOcrComponent$subscribeLiveDataFromViewModel$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }, continuation);
                if (collect == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return collect;
                }
                return Unit.INSTANCE;
            }
        }, textOcrComponent, new xwl(textOcrComponent));
        u38.a(cla.B0().S().c0, textOcrComponent, new ywl(textOcrComponent));
        cla.B0().S().f0.observe(textOcrComponent, new TextOcrComponent.c(new rwl(textOcrComponent)));
        this.l = textOcrComponent;
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void T() {
        Handler handler;
        PhotoPagerSection b0 = b0();
        if (b0 != null) {
            b0.D0(this.h);
            b0.C0(this.k);
            b0.G0(this.j);
        }
        c0();
        TextOcrComponent textOcrComponent = this.l;
        if (textOcrComponent != null) {
            COUISpringAnimation cOUISpringAnimation = textOcrComponent.g;
            if (cOUISpringAnimation != null) {
                cOUISpringAnimation.cancel();
            }
            textOcrComponent.g = null;
            View view = textOcrComponent.b;
            if (!(view == null || (handler = view.getHandler()) == null)) {
                handler.removeCallbacksAndMessages(null);
            }
            textOcrComponent.b = null;
        }
    }

    public final PhotoPagerSection b0() {
        return (PhotoPagerSection) ((PhotoFragment) this.f13946a.w1()).getSections().a(PhotoPagerSection.class);
    }

    public final void c0() {
        PhotoPagerSection b0 = b0();
        if (b0 != null) {
            b0.F0(this.f);
            b0.E0(this.i);
        }
        SuperTextSelectionLayout superTextSelectionLayout = this.d;
        if (superTextSelectionLayout != null) {
            superTextSelectionLayout.a();
            superTextSelectionLayout.setStateChangedCallback(null);
            superTextSelectionLayout.setInterceptParentMotionCallback(null);
            superTextSelectionLayout.setNegateNextImmersionChangeCallback(null);
            this.d = null;
        }
    }
}
