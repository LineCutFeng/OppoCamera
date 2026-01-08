package com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.oplus.aiunit.vision.aa7;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.c03;
import com.oplus.aiunit.vision.ckd;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.e9a;
import com.oplus.aiunit.vision.eoj;
import com.oplus.aiunit.vision.ep1;
import com.oplus.aiunit.vision.eqm;
import com.oplus.aiunit.vision.fla;
import com.oplus.aiunit.vision.foj;
import com.oplus.aiunit.vision.gg8;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.goj;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.hm5;
import com.oplus.aiunit.vision.hoj;
import com.oplus.aiunit.vision.ih5;
import com.oplus.aiunit.vision.ioj;
import com.oplus.aiunit.vision.jva;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kva;
import com.oplus.aiunit.vision.lva;
import com.oplus.aiunit.vision.mva;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.nva;
import com.oplus.aiunit.vision.ova;
import com.oplus.aiunit.vision.pba;
import com.oplus.aiunit.vision.pva;
import com.oplus.aiunit.vision.qva;
import com.oplus.aiunit.vision.rva;
import com.oplus.aiunit.vision.sva;
import com.oplus.aiunit.vision.t97;
import com.oplus.aiunit.vision.tva;
import com.oplus.aiunit.vision.u97;
import com.oplus.aiunit.vision.uam;
import com.oplus.aiunit.vision.uva;
import com.oplus.aiunit.vision.v4j;
import com.oplus.aiunit.vision.v97;
import com.oplus.aiunit.vision.vb;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.vva;
import com.oplus.aiunit.vision.w97;
import com.oplus.aiunit.vision.wva;
import com.oplus.aiunit.vision.wx6;
import com.oplus.aiunit.vision.x97;
import com.oplus.aiunit.vision.xf6;
import com.oplus.aiunit.vision.xva;
import com.oplus.aiunit.vision.y97;
import com.oplus.aiunit.vision.z97;
import com.oplus.aiunit.vision.zmi;
import com.oplus.aiunit.vision.zva;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.ICapsuleViewController;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: ImageQualityEnhanceSection.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/ImageQualityEnhanceSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nImageQualityEnhanceSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageQualityEnhanceSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/ImageQualityEnhanceSection\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,607:1\n29#2:608\n81#3:609\n*S KotlinDebug\n*F\n+ 1 ImageQualityEnhanceSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/ImageQualityEnhanceSection\n*L\n594#1:608\n594#1:609\n*E\n"})
/* loaded from: classes10.dex */
public final class ImageQualityEnhanceSection extends BaseEditingSection {
    public static final doj C = new doj(ImageQualityEnhanceSection.class);
    public final Lazy A;
    public gmd<Unit> B;
    public final c03 s;
    public final w97 u;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;
    public final h q = new h(this);
    public final i r = new i(this);
    public final Lazy t = LazyKt.lazy(g.INSTANCE);
    public final c v = new c(this);
    public final f w = new f(this);

    /* compiled from: ImageQualityEnhanceSection.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14818a;

        static {
            int[] iArr = new int[ImageQualityEnhanceStatus.values().length];
            try {
                iArr[ImageQualityEnhanceStatus.ENHANCE_RESTORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.ENHANCE_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.ENHANCE_SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.ENHANCE_RECORD_OPT_SUCCESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.ENHANCE_CANCEL_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.TIMEOUT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.SERVER_BUSY_ERROR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.NETWORK_ERROR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.NETWORK_DISCONNECTION.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.CONTENT_DOUBTFUL.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.CONTENT_REFUSE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.CONTENT_REFUSE_PUNISH.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.ENHANCE_FAIL.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[ImageQualityEnhanceStatus.UNKNOWN_ERROR.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            f14818a = iArr;
        }
    }

    /* compiled from: ImageQualityEnhanceSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<ih5> {
        final /* synthetic */ ala<EditingFragment, EditingVM> $sectionBus;
        final /* synthetic */ ImageQualityEnhanceSection this$0;

        /* compiled from: ImageQualityEnhanceSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function1<View, Unit> {
            final /* synthetic */ ImageQualityEnhanceSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ImageQualityEnhanceSection imageQualityEnhanceSection) {
                super(1);
                this.this$0 = imageQualityEnhanceSection;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke(view);
                return Unit.INSTANCE;
            }

            public final void invoke(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                this.this$0.f0(view, null);
            }
        }

        /* compiled from: ImageQualityEnhanceSection.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceSection$b$b  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0927b extends Lambda implements Function1<View, Unit> {
            final /* synthetic */ ImageQualityEnhanceSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0927b(ImageQualityEnhanceSection imageQualityEnhanceSection) {
                super(1);
                this.this$0 = imageQualityEnhanceSection;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke(view);
                return Unit.INSTANCE;
            }

            public final void invoke(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                ImageQualityEnhanceSection imageQualityEnhanceSection = this.this$0;
                doj doj = ImageQualityEnhanceSection.C;
                imageQualityEnhanceSection.u0(view);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ala<EditingFragment, EditingVM> ala, ImageQualityEnhanceSection imageQualityEnhanceSection) {
            super(0);
            this.$sectionBus = ala;
            this.this$0 = imageQualityEnhanceSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ih5 invoke() {
            ala<EditingFragment, EditingVM> ala = this.$sectionBus;
            ImageQualityEnhanceSection imageQualityEnhanceSection = this.this$0;
            doj doj = ImageQualityEnhanceSection.C;
            return new ih5(ala, imageQualityEnhanceSection.n0(), new a(this.this$0), new C0927b(this.this$0));
        }
    }

    /* compiled from: ImageQualityEnhanceSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<hm5, Unit> {
        final /* synthetic */ ImageQualityEnhanceSection this$0;

        /* compiled from: ImageQualityEnhanceSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isEnhancing;
            final /* synthetic */ hm5 $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z, hm5 hm5) {
                super(0);
                this.$isEnhancing = z;
                this.$it = hm5;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[displayRectWrapperObserver] isEnhancing=" + this.$isEnhancing + " content=" + this.$it;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ImageQualityEnhanceSection imageQualityEnhanceSection) {
            super(1);
            this.this$0 = imageQualityEnhanceSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(hm5 hm5) {
            invoke(hm5);
            return Unit.INSTANCE;
        }

        public final void invoke(hm5 hm5) {
            Intrinsics.checkNotNullParameter(hm5, "it");
            ImageQualityEnhanceSection imageQualityEnhanceSection = this.this$0;
            doj doj = ImageQualityEnhanceSection.C;
            boolean z0 = imageQualityEnhanceSection.z0();
            kg8.i("ImageQualityEnhanceSection", new a(z0, hm5), 2);
            if (z0) {
                this.this$0.x0().a();
            }
        }
    }

    /* compiled from: ImageQualityEnhanceSection.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<ep1> {
        final /* synthetic */ ala<EditingFragment, EditingVM> $sectionBus;
        final /* synthetic */ ImageQualityEnhanceSection this$0;

        /* compiled from: ImageQualityEnhanceSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function1<View, Unit> {
            final /* synthetic */ ImageQualityEnhanceSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ImageQualityEnhanceSection imageQualityEnhanceSection) {
                super(1);
                this.this$0 = imageQualityEnhanceSection;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke(view);
                return Unit.INSTANCE;
            }

            public final void invoke(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                this.this$0.f0(view, null);
            }
        }

        /* compiled from: ImageQualityEnhanceSection.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function1<View, Unit> {
            final /* synthetic */ ImageQualityEnhanceSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(ImageQualityEnhanceSection imageQualityEnhanceSection) {
                super(1);
                this.this$0 = imageQualityEnhanceSection;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke(view);
                return Unit.INSTANCE;
            }

            public final void invoke(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                ImageQualityEnhanceSection imageQualityEnhanceSection = this.this$0;
                doj doj = ImageQualityEnhanceSection.C;
                imageQualityEnhanceSection.u0(view);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(ImageQualityEnhanceSection imageQualityEnhanceSection, ala<EditingFragment, EditingVM> ala) {
            super(0);
            this.this$0 = imageQualityEnhanceSection;
            this.$sectionBus = ala;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ep1 invoke() {
            a aVar = new a(this.this$0);
            b bVar = new b(this.this$0);
            ImageQualityEnhanceSection imageQualityEnhanceSection = this.this$0;
            doj doj = ImageQualityEnhanceSection.C;
            e9a m0 = imageQualityEnhanceSection.m0();
            Integer valueOf = m0 != null ? Integer.valueOf(m0.e()) : null;
            ala<EditingFragment, EditingVM> ala = this.$sectionBus;
            LayoutInflater n0 = this.this$0.n0();
            Intrinsics.checkNotNullParameter(ala, "sectionBus");
            Intrinsics.checkNotNullParameter(n0, "layoutInflater");
            Intrinsics.checkNotNullParameter(aVar, "attachView");
            Intrinsics.checkNotNullParameter(bVar, "detachView");
            int i = R$id.strategy_image_quality_enhance;
            if (valueOf != null && valueOf.intValue() == i) {
                return new ep1(ala, n0, aVar, bVar);
            }
            int i2 = R$id.strategy_transform;
            if (valueOf != null && valueOf.intValue() == i2) {
                return new eqm(ala, n0, aVar, bVar);
            }
            kg8.u("SectionComponentFactory", null, foj.INSTANCE, 2);
            return new ep1(ala, n0, aVar, bVar);
        }
    }

    /* compiled from: ImageQualityEnhanceSection.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<fla> {
        final /* synthetic */ ala<EditingFragment, EditingVM> $sectionBus;
        final /* synthetic */ ImageQualityEnhanceSection this$0;

        /* compiled from: ImageQualityEnhanceSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function1<View, Unit> {
            final /* synthetic */ ImageQualityEnhanceSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ImageQualityEnhanceSection imageQualityEnhanceSection) {
                super(1);
                this.this$0 = imageQualityEnhanceSection;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke(view);
                return Unit.INSTANCE;
            }

            public final void invoke(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                this.this$0.f0(view, null);
            }
        }

        /* compiled from: ImageQualityEnhanceSection.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function1<View, Unit> {
            final /* synthetic */ ImageQualityEnhanceSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(ImageQualityEnhanceSection imageQualityEnhanceSection) {
                super(1);
                this.this$0 = imageQualityEnhanceSection;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke(view);
                return Unit.INSTANCE;
            }

            public final void invoke(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                ImageQualityEnhanceSection imageQualityEnhanceSection = this.this$0;
                doj doj = ImageQualityEnhanceSection.C;
                imageQualityEnhanceSection.u0(view);
            }
        }

        /* compiled from: ImageQualityEnhanceSection.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function1<View, Unit> {
            final /* synthetic */ ImageQualityEnhanceSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(ImageQualityEnhanceSection imageQualityEnhanceSection) {
                super(1);
                this.this$0 = imageQualityEnhanceSection;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke(view);
                return Unit.INSTANCE;
            }

            public final void invoke(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                this.this$0.u.c(null);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ImageQualityEnhanceSection imageQualityEnhanceSection, ala<EditingFragment, EditingVM> ala) {
            super(0);
            this.this$0 = imageQualityEnhanceSection;
            this.$sectionBus = ala;
        }

        @Override // kotlin.jvm.functions.Function0
        public final fla invoke() {
            ImageQualityEnhanceSection imageQualityEnhanceSection = this.this$0;
            doj doj = ImageQualityEnhanceSection.C;
            e9a m0 = imageQualityEnhanceSection.m0();
            Integer valueOf = m0 != null ? Integer.valueOf(m0.e()) : null;
            ala<EditingFragment, EditingVM> ala = this.$sectionBus;
            LayoutInflater n0 = this.this$0.n0();
            a aVar = new a(this.this$0);
            b bVar = new b(this.this$0);
            c cVar = new c(this.this$0);
            Intrinsics.checkNotNullParameter(ala, "sectionBus");
            Intrinsics.checkNotNullParameter(n0, "layoutInflater");
            Intrinsics.checkNotNullParameter(aVar, "attachView");
            Intrinsics.checkNotNullParameter(bVar, "detachView");
            goj goj = new goj(ala, n0, aVar, bVar, cVar);
            hoj hoj = hoj.INSTANCE;
            int i = R$id.strategy_image_quality_enhance;
            if (valueOf != null && valueOf.intValue() == i) {
                return goj.invoke();
            }
            int i2 = R$id.strategy_transform;
            if (valueOf != null && valueOf.intValue() == i2) {
                return hoj.invoke();
            }
            kg8.u("SectionComponentFactory", null, eoj.INSTANCE, 2);
            return goj.invoke();
        }
    }

    /* compiled from: ImageQualityEnhanceSection.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<Boolean> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_region_cn", false, 6));
        }
    }

    /* compiled from: ImageQualityEnhanceSection.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function1<ImageQualityEnhanceStatus, Unit> {
        final /* synthetic */ ImageQualityEnhanceSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(ImageQualityEnhanceSection imageQualityEnhanceSection) {
            super(1);
            this.this$0 = imageQualityEnhanceSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageQualityEnhanceStatus imageQualityEnhanceStatus) {
            invoke(imageQualityEnhanceStatus);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
        public final void invoke(ImageQualityEnhanceStatus imageQualityEnhanceStatus) {
            boolean z;
            float f;
            int i;
            int i2;
            String str;
            ImageQualityEnhanceEffectView imageQualityEnhanceEffectView;
            Intrinsics.checkNotNullParameter(imageQualityEnhanceStatus, "it");
            ImageQualityEnhanceSection imageQualityEnhanceSection = this.this$0;
            doj doj = ImageQualityEnhanceSection.C;
            imageQualityEnhanceSection.getClass();
            kg8.e("ImageQualityEnhanceSection", "onStatusChange. " + imageQualityEnhanceStatus, null);
            boolean b = zva.b(imageQualityEnhanceStatus);
            w97 w97 = imageQualityEnhanceSection.u;
            if (b) {
                w97.getClass();
            }
            Intrinsics.checkNotNullParameter(imageQualityEnhanceStatus, "<this>");
            boolean z2 = false;
            switch (zva.a.f13152a[imageQualityEnhanceStatus.ordinal()]) {
                case 5:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                    z = true;
                    break;
                case 6:
                default:
                    z = false;
                    break;
            }
            if (z && (imageQualityEnhanceEffectView = imageQualityEnhanceSection.x0().d) != null) {
                imageQualityEnhanceEffectView.k();
            }
            int i3 = a.f14818a[imageQualityEnhanceStatus.ordinal()];
            Lazy lazy = imageQualityEnhanceSection.t;
            BaseActivity baseActivity = imageQualityEnhanceSection.f;
            vpa vpa = imageQualityEnhanceSection.j;
            switch (i3) {
                case 1:
                    w97.getClass();
                    imageQualityEnhanceSection.y0().destroy();
                    f = 0.0f;
                    break;
                case 2:
                    imageQualityEnhanceSection.s.a();
                    imageQualityEnhanceSection.B0();
                    w97.b.c(ICapsuleViewController.EnhanceEvent.ENHANCE_PROGRESS_ENHANCING);
                    Lazy lazy2 = imageQualityEnhanceSection.z;
                    ih5 ih5 = (ih5) lazy2.getValue();
                    Boolean bool = (Boolean) han.b(vpa, "ImageQualityEnhanceVM/IsImageDeterioration");
                    if (bool != null) {
                        z2 = bool.booleanValue();
                    }
                    ih5.e = z2;
                    ((ih5) lazy2.getValue()).b();
                    f = 120.0f;
                    break;
                case 3:
                    ImageQualityEnhanceEffectView imageQualityEnhanceEffectView2 = imageQualityEnhanceSection.x0().d;
                    if (imageQualityEnhanceEffectView2 != null) {
                        kg8.e("ImageQualityEnhanceEffectView", "[startQualityEnhanceAnimation]", null);
                        imageQualityEnhanceEffectView2.F();
                    }
                    w97.getClass();
                    f = 120.0f;
                    break;
                case 4:
                    ((fla) imageQualityEnhanceSection.A.getValue()).c();
                    w97.b.c(ICapsuleViewController.EnhanceEvent.ENHANCE_HIDE);
                    f = 0.0f;
                    break;
                case 5:
                    w97.getClass();
                    kg8.i("EnhancerEnhanceBusiness", v97.INSTANCE, 2);
                    ICapsuleViewController.EnhanceEvent enhanceEvent = ICapsuleViewController.EnhanceEvent.ENHANCE_IDLE;
                    ICapsuleViewController iCapsuleViewController = w97.b;
                    iCapsuleViewController.c(enhanceEvent);
                    iCapsuleViewController.c(enhanceEvent);
                    f = 0.0f;
                    break;
                case 6:
                case 7:
                case 8:
                    han.e(vpa, "NotificationVM/NotificationAction", vb.a(new lva(new rva(w97))));
                    w97.a(false);
                    f = 0.0f;
                    break;
                case 9:
                    han.e(vpa, "NotificationVM/NotificationAction", new ckd(new mva(new sva(w97))));
                    w97.a(false);
                    f = 0.0f;
                    break;
                case 10:
                    tva tva = new tva(w97);
                    if (((Boolean) lazy.getValue()).booleanValue()) {
                        i = R$string.image_quality_enhance_man_banned_toast_txt;
                    } else {
                        i = R$string.picture3d_editor_text_unified_show_refuse_copywriting_oversea;
                    }
                    han.e(vpa, "NotificationVM/NotificationAction", new xf6(null, baseActivity.getString(i), null, null, null, false, Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_ok), null, null, null, new nva(tva), 8059));
                    w97.a(false);
                    f = 0.0f;
                    break;
                case 11:
                    uva uva = new uva(w97);
                    if (((Boolean) lazy.getValue()).booleanValue()) {
                        i2 = R$string.picture3d_editor_text_image_quality_enhance_refuse_error;
                    } else {
                        i2 = R$string.picture3d_editor_text_unified_show_refuse_copywriting_oversea;
                    }
                    han.e(vpa, "NotificationVM/NotificationAction", new xf6(null, baseActivity.getString(i2), null, null, null, false, Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_ok), null, null, null, new ova(uva), 8059));
                    w97.a(false);
                    f = 0.0f;
                    break;
                case 12:
                    vva vva = new vva(w97);
                    String a2 = uam.a(bq4.g("image_quality_enhance_banned_time", 0));
                    Intrinsics.checkNotNullExpressionValue(a2, "getAccurateTime(...)");
                    if (((Boolean) lazy.getValue()).booleanValue()) {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        String string = baseActivity.getString(R$string.picture3d_editor_text_banned_use_dialog_content);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        str = gg8.b(new Object[]{a2}, 1, string, "format(...)");
                    } else {
                        str = baseActivity.getString(R$string.picture3d_editor_text_unified_show_refuse_copywriting_oversea);
                        Intrinsics.checkNotNull(str);
                    }
                    han.e(vpa, "NotificationVM/NotificationAction", new xf6(null, baseActivity.getString(R$string.picture3d_editor_text_banned_use_dialog_title), str, null, null, false, Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_ok), null, null, null, new xva(vva), 8051));
                    w97.a(false);
                    f = 0.0f;
                    break;
                case 13:
                case 14:
                    w97.getClass();
                    kg8.i("EnhancerEnhanceBusiness", x97.INSTANCE, 2);
                    w97.b.c(ICapsuleViewController.EnhanceEvent.ENHANCE_IDLE);
                    y97 y97 = new y97(w97);
                    z97 z97 = new z97(w97);
                    if (!w97.f.getAndSet(true)) {
                        han.e(w97.d, "NotificationVM/NotificationAction", new v4j(R$string.picture3d_editor_text_image_quality_enhance_fail, com.oplus.gallery.basebiz.R$string.common_quit, new u97(w97, y97, z97)));
                    }
                    f = 0.0f;
                    break;
                default:
                    f = 0.0f;
                    break;
            }
            imageQualityEnhanceSection.C0(f);
        }
    }

    /* compiled from: ImageQualityEnhanceSection.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function1<Bitmap, Unit> {
        final /* synthetic */ ImageQualityEnhanceSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(ImageQualityEnhanceSection imageQualityEnhanceSection) {
            super(1);
            this.this$0 = imageQualityEnhanceSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
            invoke(bitmap);
            return Unit.INSTANCE;
        }

        public final void invoke(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "it");
            ImageQualityEnhanceSection imageQualityEnhanceSection = this.this$0;
            doj doj = ImageQualityEnhanceSection.C;
            if (bitmap == null) {
                imageQualityEnhanceSection.getClass();
                return;
            }
            kg8.i("ImageQualityEnhanceSection", new wva(imageQualityEnhanceSection.z0(), imageQualityEnhanceSection), 2);
            if (imageQualityEnhanceSection.z0()) {
                if (!(imageQualityEnhanceSection.x0().d != null)) {
                    imageQualityEnhanceSection.B0();
                }
            }
        }
    }

    /* compiled from: ImageQualityEnhanceSection.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<fla> {
        final /* synthetic */ ala<EditingFragment, EditingVM> $sectionBus;
        final /* synthetic */ ImageQualityEnhanceSection this$0;

        /* compiled from: ImageQualityEnhanceSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function1<View, Unit> {
            final /* synthetic */ ImageQualityEnhanceSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ImageQualityEnhanceSection imageQualityEnhanceSection) {
                super(1);
                this.this$0 = imageQualityEnhanceSection;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke(view);
                return Unit.INSTANCE;
            }

            public final void invoke(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                this.this$0.f0(view, null);
            }
        }

        /* compiled from: ImageQualityEnhanceSection.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function1<View, Unit> {
            final /* synthetic */ ImageQualityEnhanceSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(ImageQualityEnhanceSection imageQualityEnhanceSection) {
                super(1);
                this.this$0 = imageQualityEnhanceSection;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke(view);
                return Unit.INSTANCE;
            }

            public final void invoke(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                ImageQualityEnhanceSection imageQualityEnhanceSection = this.this$0;
                doj doj = ImageQualityEnhanceSection.C;
                imageQualityEnhanceSection.u0(view);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(ImageQualityEnhanceSection imageQualityEnhanceSection, ala<EditingFragment, EditingVM> ala) {
            super(0);
            this.this$0 = imageQualityEnhanceSection;
            this.$sectionBus = ala;
        }

        @Override // kotlin.jvm.functions.Function0
        public final fla invoke() {
            ImageQualityEnhanceSection imageQualityEnhanceSection = this.this$0;
            doj doj = ImageQualityEnhanceSection.C;
            e9a m0 = imageQualityEnhanceSection.m0();
            return ioj.a(m0 != null ? Integer.valueOf(m0.e()) : null, this.$sectionBus, this.this$0.n0(), new a(this.this$0), new b(this.this$0));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ImageQualityEnhanceSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        c03 c03 = new c03(ala, A0(), new jva(this), new kva(this));
        this.s = c03;
        this.u = new w97(ala, c03);
        this.x = LazyKt.lazy(new d(this, ala));
        this.y = LazyKt.lazy(new j(this, ala));
        this.z = LazyKt.lazy(new b(ala, this));
        this.A = LazyKt.lazy(new e(this, ala));
    }

    public final boolean A0() {
        e9a m0 = m0();
        if (m0 == null || R$id.strategy_transform != m0.e()) {
            return false;
        }
        return true;
    }

    public final void B0() {
        Unit unit;
        Bitmap bitmap = (Bitmap) han.b(this.j, "ImageQualityEnhanceVM/EnhanceEffectBitmap");
        if (bitmap != null) {
            x0().b();
            ViewGroup viewGroup = this.e;
            if (viewGroup != null) {
                viewGroup.bringToFront();
            }
            x0().d(bitmap, new pva(this));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.P("ImageQualityEnhanceSection", null, qva.INSTANCE, 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.aiunit.vision.pba, java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.oplus.gallery.framework.abilities.hardware.f] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r1v9 */
    public final void C0(float f2) {
        pba pba;
        com.oplus.gallery.framework.abilities.hardware.f fVar;
        GalleryApplication galleryApplication;
        Object obj;
        Throwable th = null;
        Context context = this.h;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj = galleryApplication.a(pba.class);
            } else {
                obj = th;
            }
            pba = (pba) obj;
        } else {
            pba = th;
        }
        if (pba != 0) {
            try {
                fVar = pba.v5();
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } else {
            fVar = th;
        }
        SurfaceControl c2 = wx6.c(this.c.e());
        if (c2 != null) {
            if (fVar != 0) {
                fVar.l(c2, f2);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.wna
    public final void a(AppUiResponder.b bVar) {
        RelativeLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        this.s.a();
        ((fla) this.A.getValue()).a();
        ((ih5) this.z.getValue()).a();
        y0().a();
        ala<EditingFragment, EditingVM> ala = this.c;
        View findViewById = ala.e().findViewById(R$id.compare_button);
        ViewGroup.LayoutParams layoutParams2 = findViewById.getLayoutParams();
        if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
            layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.removeRule(8);
            layoutParams.removeRule(3);
            layoutParams.addRule(2, R$id.editor_image_quality_enhance_watermark_root_view);
            layoutParams.topMargin = 0;
            layoutParams.setMarginEnd(ala.e().getResources().getDimensionPixelSize(R$dimen.picture3d_editor_compare_button_enhance_margin_end_portrait));
            layoutParams.bottomMargin = ala.e().getResources().getDimensionPixelSize(R$dimen.picture3d_editor_toolbar_container_margin_end);
            findViewById.setLayoutParams(layoutParams);
        }
        if (z0()) {
            x0().destroy();
            B0();
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int j0() {
        if (A0()) {
            return 0;
        }
        return R$dimen.picture3d_editor_image_quality_enhance_toolbar_width;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        if (A0()) {
            return 0;
        }
        return R$id.toolbar_container;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int l0() {
        if (A0()) {
            return 0;
        }
        return R$dimen.picture3d_editor_image_quality_enhance_toolbar_width_landscape;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        kg8.e("ImageQualityEnhanceSection", "onCreate.", null);
        zmi.a(this.c.Y().getActivity(), 60.0f);
        ((fla) this.A.getValue()).b();
        vpa vpa = this.j;
        han.l(vpa, "InputArgumentsVM/Thumbnail", this.r);
        han.l(vpa, "ImageQualityEnhanceVM/EnhanceStatus", this.q);
        han.l(vpa, "OperatingVM/ModifyState", this.w);
        han.l(vpa, "PreviewVM/DisplayRectWrapper", this.v);
        this.B = han.k(vpa, "ImageQualityEnhanceVM/ActionTopics");
        this.s.e();
        Boolean bool = Boolean.FALSE;
        vpa vpa2 = this.u.d;
        han.e(vpa2, "PreviewVM/IsTouchable", bool);
        han.e(vpa2, "PreviewVM/IsScrollable", bool);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        kg8.e("ImageQualityEnhanceSection", "onDestroy.", null);
        vpa vpa = this.j;
        vpa.h("InputArgumentsVM/Thumbnail", this.r);
        vpa.h("ImageQualityEnhanceVM/EnhanceStatus", this.q);
        vpa.h("OperatingVM/ModifyState", this.w);
        vpa.h("PreviewVM/DisplayRectWrapper", this.v);
        han.s(vpa, "ImageQualityEnhanceVM/ActionTopics", this.B);
        x0().destroy();
        ((ih5) this.z.getValue()).destroy();
        y0().destroy();
        ((fla) this.A.getValue()).destroy();
        this.s.f();
        bwa bwa = this.u.e;
        if (bwa != null) {
            bwa.destroy();
        }
        C0(0.0f);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        kg8.e("ImageQualityEnhanceSection", "onPause.", null);
        gmd<Unit> gmd = this.B;
        if (gmd != null) {
            gmd.a(Boolean.FALSE);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        kg8.e("ImageQualityEnhanceSection", "onResume.", null);
        gmd<Unit> gmd = this.B;
        if (gmd != null) {
            gmd.a(Boolean.TRUE);
        }
        this.s.j();
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onStart() {
        boolean z;
        super.onStart();
        w97 w97 = this.u;
        w97.getClass();
        kg8.i("EnhancerEnhanceBusiness", aa7.INSTANCE, 2);
        ImageQualityEnhanceStatus imageQualityEnhanceStatus = (ImageQualityEnhanceStatus) han.b(w97.d, "ImageQualityEnhanceVM/EnhanceStatus");
        kg8.i("EnhancerEnhanceBusiness", new t97(imageQualityEnhanceStatus), 2);
        if (imageQualityEnhanceStatus == ImageQualityEnhanceStatus.IDLE) {
            z = true;
        } else {
            z = false;
        }
        if (z && !w97.c) {
            w97.b();
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onStop() {
        super.onStop();
        kg8.e("ImageQualityEnhanceSection", "onStop.", null);
        zmi.a(this.c.Y().getActivity(), 0.0f);
    }

    public final ep1 x0() {
        return (ep1) this.x.getValue();
    }

    public final fla y0() {
        return (fla) this.y.getValue();
    }

    public final boolean z0() {
        boolean z;
        ImageQualityEnhanceStatus imageQualityEnhanceStatus = (ImageQualityEnhanceStatus) han.b(this.j, "ImageQualityEnhanceVM/EnhanceStatus");
        if (imageQualityEnhanceStatus == null) {
            return false;
        }
        Intrinsics.checkNotNullParameter(imageQualityEnhanceStatus, "<this>");
        if (zva.a.f13152a[imageQualityEnhanceStatus.ordinal()] == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        return false;
    }

    /* compiled from: ImageQualityEnhanceSection.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ ImageQualityEnhanceSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(ImageQualityEnhanceSection imageQualityEnhanceSection) {
            super(1);
            this.this$0 = imageQualityEnhanceSection;
        }

        public final void invoke(boolean z) {
            nl.f("[hasModifyObserver] is change :", z, "ImageQualityEnhanceSection", null);
            if (z) {
                ImageQualityEnhanceSection imageQualityEnhanceSection = this.this$0;
                doj doj = ImageQualityEnhanceSection.C;
                ((ih5) imageQualityEnhanceSection.z.getValue()).destroy();
            }
            ImageQualityEnhanceSection imageQualityEnhanceSection2 = this.this$0;
            doj doj2 = ImageQualityEnhanceSection.C;
            imageQualityEnhanceSection2.y0().setVisible(z);
            this.this$0.y0().b();
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }
}
