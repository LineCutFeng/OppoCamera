package com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.d74;
import com.oplus.aiunit.vision.e74;
import com.oplus.aiunit.vision.fz;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.hm5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l5i;
import com.oplus.aiunit.vision.lz2;
import com.oplus.aiunit.vision.m5i;
import com.oplus.aiunit.vision.n5i;
import com.oplus.aiunit.vision.xzb;
import com.oplus.aiunit.vision.yk4;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionErrorType;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionRule;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.a;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.ui.AiCompositionLineView;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.ui.AiCompositionRatioView;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.ui.CommonRuleLottieView;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.vfxsdk.common.PassParams;
import com.oplus.vfxsdk.naive.parse.COERenderer;
import com.oplus.vfxsdk.naive.parse.COEView;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ProcessingUIController.kt */
@SourceDebugExtension({"SMAP\nProcessingUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProcessingUIController.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/processing/ProcessingUIController\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,413:1\n344#2,3:414\n1#3:417\n29#4:418\n81#5:419\n*S KotlinDebug\n*F\n+ 1 ProcessingUIController.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/processing/ProcessingUIController\n*L\n173#1:414,3\n399#1:418\n399#1:419\n*E\n"})
/* loaded from: classes10.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final ala<EditingFragment, EditingVM> f14723a;
    public AiCompositionMaskView b;
    public AiCompositionLineView c;
    public CommonRuleLottieView d;
    public a e;
    public boolean f;
    public AiCompositionRatioView g;
    public final lz2 i;
    public final Lazy h = LazyKt.lazy(new n5i(this));
    public final m5i j = new m5i(this);

    /* compiled from: ProcessingUIController.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14724a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[AiCompositionErrorType.values().length];
            try {
                iArr[AiCompositionErrorType.ERROR_NETWORK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AiCompositionErrorType.ERROR_COMPOSITION_FAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AiCompositionErrorType.ERROR_SERVICE_BUSY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AiCompositionErrorType.ERROR_SENSITIVE_CONTENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AiCompositionErrorType.ERROR_REACH_DAY_LIMIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f14724a = iArr;
            int[] iArr2 = new int[AiCompositionRule.values().length];
            try {
                iArr2[AiCompositionRule.CURVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[AiCompositionRule.TRIANGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[AiCompositionRule.PATTERN.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            b = iArr2;
        }
    }

    /* compiled from: ProcessingUIController.kt */
    /* renamed from: com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.b$b  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C0913b extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0913b(Bitmap bitmap) {
            super(0);
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "startComposition. bitmap=" + this.$bitmap + ", colorSpace=" + this.$bitmap.getColorSpace();
        }
    }

    /* compiled from: ProcessingUIController.kt */
    /* loaded from: classes10.dex */
    public static final class c extends a.AbstractC0912a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ b f14725a;

        public c(b bVar) {
            this.f14725a = bVar;
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.a.b
        public final void a(float f, float f2, RectF rectF) {
            Intrinsics.checkNotNullParameter(rectF, "displayRect");
            b bVar = this.f14725a;
            CommonRuleLottieView commonRuleLottieView = bVar.d;
            if (commonRuleLottieView != null) {
                if (commonRuleLottieView.isAnimating()) {
                    commonRuleLottieView.cancelAnimation();
                }
                commonRuleLottieView.setVisibility(0);
                commonRuleLottieView.playAnimation();
            }
            CommonRuleLottieView commonRuleLottieView2 = bVar.d;
            if (commonRuleLottieView2 != null) {
                commonRuleLottieView2.f(f, f2, rectF);
            }
            AiCompositionRatioView aiCompositionRatioView = bVar.g;
            if (aiCompositionRatioView != null) {
                aiCompositionRatioView.d(rectF);
            }
        }
    }

    public b(ala ala, fz fzVar) {
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        Intrinsics.checkNotNullParameter(fzVar, "addOrRemoveViewExecutor");
        this.f14723a = ala;
        this.i = new lz2(ala, fzVar, new l5i(this));
    }

    public final void a(View view, Bitmap bitmap, Function0<Unit> function0) {
        RectF rectF;
        COERenderer renderer;
        HashMap<String, PassParams[]> allTrigers;
        int i;
        RectF rectF2;
        Intrinsics.checkNotNullParameter(view, TtmlNode.RUBY_CONTAINER);
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(function0, "onAnimationStarted");
        kg8.c("ProcessingUIController", 3, new C0913b(bitmap));
        ala<EditingFragment, EditingVM> ala = this.f14723a;
        hm5 hm5 = (hm5) han.b(ala.K(), "PreviewVM/DisplayRectWrapper");
        if (hm5 == null || (rectF2 = hm5.f5135a) == null) {
            new Rect();
        } else {
            rectF2.roundOut(new Rect());
        }
        a aVar = this.e;
        if (aVar != null) {
            ColorSpace colorSpace = bitmap.getColorSpace();
            Intrinsics.checkNotNullParameter(view, TtmlNode.RUBY_CONTAINER);
            if (Intrinsics.areEqual(colorSpace, yk4.c())) {
                i = 2;
            } else {
                i = 0;
            }
            COEView cOEView = aVar.f14721a;
            if (cOEView == null) {
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                cOEView = new COEView(context, i);
                cOEView.setEngineListener(new d74());
                cOEView.setAutoGC(false);
                cOEView.load("AI-construct-2-20.coz", false);
                COERenderer renderer2 = cOEView.getRenderer(0);
                if (renderer2 != null) {
                    renderer2.setEnable(false);
                }
                COERenderer renderer3 = cOEView.getRenderer(0);
                if (renderer3 != null) {
                    renderer3.setAnimListenedList(aVar.b);
                }
                COERenderer renderer4 = cOEView.getRenderer(0);
                if (renderer4 != null) {
                    renderer4.setAnimListener(aVar.q);
                }
            }
            aVar.f14721a = cOEView;
            aVar.d(view);
        }
        a aVar2 = this.e;
        if (aVar2 != null) {
            hm5 hm52 = (hm5) han.b(ala.K(), "PreviewVM/DisplayRectWrapper");
            if (hm52 == null || (rectF = hm52.f5135a) == null) {
                rectF = new RectF();
            }
            Intrinsics.checkNotNullParameter(bitmap, "bmp");
            Intrinsics.checkNotNullParameter(rectF, "displayArea");
            Intrinsics.checkNotNullParameter(function0, "onAnimationStarted");
            aVar2.j(bitmap, "iChannel34");
            aVar2.c = bitmap.getWidth();
            int height = bitmap.getHeight();
            aVar2.d = height;
            float[] fArr = {(float) aVar2.c, (float) height};
            COEView cOEView2 = aVar2.f14721a;
            if (!(cOEView2 == null || (renderer = cOEView2.getRenderer(0)) == null || (allTrigers = renderer.getAllTrigers()) == null)) {
                for (Map.Entry<String, PassParams[]> entry : allTrigers.entrySet()) {
                    aVar2.i(entry.getKey(), "BGSize", Arrays.copyOf(fArr, 2));
                }
            }
            aVar2.h.set(xzb.b(new RectF(0.0f, 0.0f, (float) bitmap.getWidth(), (float) bitmap.getHeight()), rectF));
            COEView cOEView3 = aVar2.f14721a;
            if (cOEView3 != null) {
                cOEView3.setVisibility(0);
            }
            COEView cOEView4 = aVar2.f14721a;
            if (cOEView4 != null) {
                if (!ViewCompat.isLaidOut(cOEView4) || cOEView4.isLayoutRequested()) {
                    cOEView4.addOnLayoutChangeListener(new e74(aVar2));
                } else {
                    a.b(aVar2);
                    COEView cOEView5 = aVar2.f14721a;
                    if (cOEView5 != null) {
                        cOEView5.start();
                    }
                    a.c(aVar2);
                }
            }
            aVar2.m = function0;
        }
        a aVar3 = this.e;
        if (aVar3 != null) {
            aVar3.r = new c(this);
        }
    }

    public final void b() {
        if (!this.f) {
            han.l(this.f14723a.K(), "PreviewVM/PreviewClipRect", this.j);
            this.f = true;
        }
    }
}
