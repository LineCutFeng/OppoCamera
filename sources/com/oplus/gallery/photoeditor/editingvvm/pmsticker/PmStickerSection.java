package com.oplus.gallery.photoeditor.editingvvm.pmsticker;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.c7a;
import com.oplus.aiunit.vision.ddj;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.geh;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.heh;
import com.oplus.aiunit.vision.hm5;
import com.oplus.aiunit.vision.j42;
import com.oplus.aiunit.vision.kdj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.mbe;
import com.oplus.aiunit.vision.meh;
import com.oplus.aiunit.vision.mth;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.peh;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.w52;
import com.oplus.aiunit.vision.xgj;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.preview.f;
import com.oplus.gallery.photoeditor.editingvvm.sticker.ui.StickerView;
import com.oplus.gallery.photoeditor.editingvvm.transform.TouchType;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PmStickerSection.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/pmsticker/PmStickerSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/geh;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class PmStickerSection extends BaseEditingSection implements geh {
    public static final doj x = new doj(PmStickerSection.class);
    public StickerView q;
    public PmStickerLinearListView r;
    public gmd<Unit> t;
    public final d s = new d(this);
    public final c u = new c(this);
    public final b v = new b(this);
    public final a w = new a(this);

    /* compiled from: PmStickerSection.kt */
    @SourceDebugExtension({"SMAP\nPmStickerSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PmStickerSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/pmsticker/PmStickerSection$onStickerSaveListener$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,270:1\n29#2:271\n81#3:272\n*S KotlinDebug\n*F\n+ 1 PmStickerSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/pmsticker/PmStickerSection$onStickerSaveListener$1\n*L\n144#1:271\n144#1:272\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a implements mbe {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PmStickerSection f14970a;

        public a(PmStickerSection pmStickerSection) {
            this.f14970a = pmStickerSection;
        }

        @Override // com.oplus.aiunit.vision.mbe
        public final List<String> a() {
            StickerView stickerView = this.f14970a.q;
            if (stickerView != null) {
                return stickerView.getAllTags();
            }
            return null;
        }

        @Override // com.oplus.aiunit.vision.mbe
        public final Boolean b() {
            StickerView stickerView = this.f14970a.q;
            if (stickerView != null) {
                return Boolean.valueOf(stickerView.isDirty());
            }
            return null;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable, android.graphics.Bitmap] */
        @Override // com.oplus.aiunit.vision.mbe
        public final Bitmap c() {
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            doj doj = PmStickerSection.x;
            PmStickerSection pmStickerSection = this.f14970a;
            mth mth = (mth) han.b(pmStickerSection.j, "PreviewVM/PreviewAnimationProperties");
            th = 0;
            if (mth == null) {
                return th;
            }
            RectF rectF = mth.h;
            Bitmap createBitmap = Bitmap.createBitmap((int) rectF.width(), (int) rectF.height(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
            Context context = pmStickerSection.h;
            if (context != null) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(c7a.class);
                } else {
                    autoCloseable = th;
                }
                c7a c7a = (c7a) autoCloseable;
                if (c7a != null) {
                    try {
                        w52.I(createBitmap, c7a.j(), "onSaveOverlayBitmap ini colorSpace");
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } finally {
                            AutoCloseableKt.closeFinally(c7a, th);
                        }
                    }
                }
            }
            StickerView stickerView = pmStickerSection.q;
            if (stickerView != null) {
                return stickerView.y(createBitmap);
            }
            return th;
        }
    }

    /* compiled from: PmStickerSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<f, Unit> {
        final /* synthetic */ PmStickerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PmStickerSection pmStickerSection) {
            super(1);
            this.this$0 = pmStickerSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(f fVar) {
            invoke(fVar);
            return Unit.INSTANCE;
        }

        public final void invoke(f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "it");
            if (fVar instanceof f.a) {
                StickerView stickerView = this.this$0.q;
                if (stickerView != null) {
                    stickerView.invalidate();
                    return;
                }
                return;
            }
            kg8.e("StickerSection", "[previewRenderObserver] " + fVar, null);
        }
    }

    /* compiled from: PmStickerSection.kt */
    /* loaded from: classes10.dex */
    public static final class d implements GestureRecognizerView2.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PmStickerSection f14972a;

        public d(PmStickerSection pmStickerSection) {
            this.f14972a = pmStickerSection;
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean a(float f, float f2) {
            return false;
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean b(float f, float f2, float f3, float f4) {
            doj doj = PmStickerSection.x;
            Boolean bool = (Boolean) han.d(this.f14972a.j, "PreviewVM/ReplyScaleRotate", new ddj(TouchType.END, f, f2, f3, f4, null));
            if (bool != null) {
                return bool.booleanValue();
            }
            return true;
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean c(float f, float f2) {
            doj doj = PmStickerSection.x;
            Boolean bool = (Boolean) han.d(this.f14972a.j, "PreviewVM/ReplyScrollDistance", new xgj(f, f2));
            if (bool != null) {
                return bool.booleanValue();
            }
            return true;
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean d(float f, float f2, float f3, float f4, kdj kdj) {
            Intrinsics.checkNotNullParameter(kdj, "detector");
            doj doj = PmStickerSection.x;
            Boolean bool = (Boolean) han.d(this.f14972a.j, "PreviewVM/ReplyScaleRotate", new ddj(TouchType.DOING, f, f2, f3, f4, kdj));
            if (bool != null) {
                return bool.booleanValue();
            }
            return true;
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean e(float f, float f2) {
            return false;
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean f(float f, float f2, float f3, float f4) {
            doj doj = PmStickerSection.x;
            Boolean bool = (Boolean) han.d(this.f14972a.j, "PreviewVM/ReplyScaleRotate", new ddj(TouchType.BEGIN, f, f2, f3, f4, null));
            if (bool != null) {
                return bool.booleanValue();
            }
            return true;
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean onDoubleTap() {
            return false;
        }

        @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2.a
        public final boolean onLongPress(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            return false;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PmStickerSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_pm_sticker_menu_layout_landscape;
        }
        return R$layout.picture3d_editor_pm_sticker_menu_layout;
    }

    @Override // com.oplus.aiunit.vision.geh
    public final void Q(int i, heh heh) {
        StickerView stickerView;
        RectF rectF;
        vpa vpa = this.j;
        han.e(vpa, "StickerVM/UpdateCurrentPos", Integer.valueOf(i));
        if (heh != null) {
            StickerView stickerView2 = this.q;
            if (stickerView2 != null) {
                stickerView2.t();
            }
            Drawable drawable = heh.f5036a;
            if (drawable != null && (stickerView = this.q) != null) {
                hm5 hm5 = (hm5) han.b(vpa, "PreviewVM/DisplayRectWrapper");
                if (hm5 != null) {
                    rectF = hm5.f5135a;
                } else {
                    rectF = null;
                }
                stickerView.E(drawable, null, rectF);
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i, pd6);
        PmStickerLinearListView pmStickerLinearListView = this.r;
        if (pmStickerLinearListView != null) {
            Integer num = (Integer) han.d(this.j, "StickerVM/UpdateCurrentPos", -1);
            if (num != null) {
                pmStickerLinearListView.F.L(num.intValue());
            }
            pmStickerLinearListView.setOrientation(kw6.i(pd6.f8441a));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return R$id.toolbar_container;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        PmStickerLinearListView pmStickerLinearListView;
        super.onCreate();
        View view = this.d;
        if (view != null) {
            pmStickerLinearListView = (PmStickerLinearListView) view.findViewById(R$id.pm_sticker_horizontal_list);
        } else {
            pmStickerLinearListView = null;
        }
        Intrinsics.checkNotNull(pmStickerLinearListView, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.pmsticker.PmStickerLinearListView");
        this.r = pmStickerLinearListView;
        if (pmStickerLinearListView != null) {
            pmStickerLinearListView.setUiController((geh) this);
        }
        ala<EditingFragment, EditingVM> ala = this.c;
        Context context = ala.Y().getContext();
        vpa vpa = this.j;
        if (context != null) {
            float dimensionPixelSize = (float) context.getResources().getDimensionPixelSize(R$dimen.pciture3d_editor_default_pm_sticker_size);
            StickerView stickerView = new StickerView(context, dimensionPixelSize);
            this.q = stickerView;
            stickerView.setForceDarkAllowed(false);
            j42 j42 = (j42) han.d(vpa, "PmStickerVM/CreateBitmapIconPack", Float.valueOf(dimensionPixelSize));
            if (j42 != null) {
                stickerView.setDelIcon(j42.a());
                stickerView.setRotateIcon(j42.b());
                stickerView.setStretchIcon(j42.c());
                stickerView.setOpIconWidth((float) j42.a().getIntrinsicWidth());
                stickerView.setAnimationProperties(i0());
                stickerView.setOnInvalid(new meh(this));
                stickerView.D();
                stickerView.setSimpleGestureListener(this.s);
                stickerView.setDrawableTypeIndex(EditableDrawable.DrawableType.RECTANGLE.ordinal());
            }
            f0(stickerView, ala.e().findViewById(R$id.compare_button));
        }
        this.t = han.h(vpa, "PmStickerVM/PmStickerUiState", this.u);
        han.l(vpa, "PreviewVM/PreviewRenderState", this.v);
        gmd<Unit> gmd = this.t;
        if (gmd != null) {
            gmd.a(new peh(PmStickerBeanUiId.INIT, 2));
        }
        han.e(vpa, "StickerVM/SetPmStickerSaveListener", this.w);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        StickerView stickerView = this.q;
        if (stickerView != null) {
            stickerView.setSimpleGestureListener(null);
            u0(stickerView);
        }
        gmd<Unit> gmd = this.t;
        vpa vpa = this.j;
        han.q(vpa, "PmStickerVM/PmStickerUiState", gmd, this.u);
        vpa.h("PreviewVM/PreviewRenderState", this.v);
    }

    /* compiled from: PmStickerSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<peh, Unit> {
        final /* synthetic */ PmStickerSection this$0;

        /* compiled from: PmStickerSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14971a;

            static {
                int[] iArr = new int[PmStickerBeanUiId.values().length];
                try {
                    iArr[PmStickerBeanUiId.INIT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f14971a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PmStickerSection pmStickerSection) {
            super(1);
            this.this$0 = pmStickerSection;
        }

        public final void invoke(peh peh) {
            Drawable drawable;
            StickerView stickerView;
            Intrinsics.checkNotNullParameter(peh, "it");
            if (a.f14971a[peh.f8472a.ordinal()] == 1) {
                PmStickerSection pmStickerSection = this.this$0;
                List<heh> list = peh.b;
                if (list != null) {
                    PmStickerLinearListView pmStickerLinearListView = pmStickerSection.r;
                    if (pmStickerLinearListView != null) {
                        Intrinsics.checkNotNullParameter(list, "stickers");
                        pmStickerLinearListView.F.O(list);
                    }
                    vpa vpa = pmStickerSection.j;
                    heh heh = (heh) han.d(vpa, "StickerVM/FirstAddSticker", list);
                    if (!(heh == null || (drawable = heh.f5036a) == null || (stickerView = pmStickerSection.q) == null)) {
                        hm5 hm5 = (hm5) han.b(vpa, "PreviewVM/DisplayRectWrapper");
                        stickerView.E(drawable, null, hm5 != null ? hm5.f5135a : null);
                    }
                    Integer num = (Integer) han.d(vpa, "StickerVM/UpdateCurrentPos", -1);
                    if (num != null) {
                        int intValue = num.intValue();
                        PmStickerLinearListView pmStickerLinearListView2 = pmStickerSection.r;
                        if (pmStickerLinearListView2 != null) {
                            pmStickerLinearListView2.F.L(intValue);
                            return;
                        }
                        return;
                    }
                    return;
                }
                doj doj = PmStickerSection.x;
                pmStickerSection.getClass();
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(peh peh) {
            invoke(peh);
            return Unit.INSTANCE;
        }
    }
}
