package com.oplus.gallery.photoeditor.editingvvm.ailogo;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.d73;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.tol;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.we;
import com.oplus.aiunit.vision.xf7;
import com.oplus.aiunit.vision.y5i;
import com.oplus.aiunit.vision.ze;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.ailogo.AILogoSection;
import com.oplus.gallery.photoeditor.editingvvm.ailogo.AILogoView;
import com.oplus.gallery.photoeditor.editingvvm.preview.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AILogoSection.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/ailogo/AILogoSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAILogoSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AILogoSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/ailogo/AILogoSection\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n+ 6 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,224:1\n29#2:225\n81#3:226\n1#4:227\n262#5,2:228\n90#6,6:230\n*S KotlinDebug\n*F\n+ 1 AILogoSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/ailogo/AILogoSection\n*L\n145#1:225\n145#1:226\n185#1:228,2\n153#1:230,6\n*E\n"})
/* loaded from: classes10.dex */
public final class AILogoSection extends BaseEditingSection {
    public static final doj u = new doj(AILogoSection.class);
    public final b q = new b(this);
    public final a r = new a(this);
    public AILogoView s;
    public boolean t;

    /* compiled from: AILogoSection.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<ze, Unit> {
        final /* synthetic */ AILogoSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AILogoSection aILogoSection) {
            super(1);
            this.this$0 = aILogoSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ze zeVar) {
            invoke(zeVar);
            return Unit.INSTANCE;
        }

        public final void invoke(ze zeVar) {
            Intrinsics.checkNotNullParameter(zeVar, "it");
            AILogoSection.x0(this.this$0, zeVar);
        }
    }

    /* compiled from: AILogoSection.kt */
    /* loaded from: classes10.dex */
    public static final class b implements Function1<f, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ AILogoSection f14752a;

        public b(AILogoSection aILogoSection) {
            this.f14752a = aILogoSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "p1");
            AILogoSection aILogoSection = this.f14752a;
            AILogoView aILogoView = aILogoSection.s;
            if (aILogoView != null) {
                if (aILogoView.getWidth() <= 0 || aILogoView.getHeight() <= 0) {
                    AILogoSection.x0(aILogoSection, new ze(false, 0, false, 14));
                } else {
                    aILogoView.b(aILogoSection.i0().b.b().getScale(), aILogoSection.i0().e.b());
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AILogoSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    public static final void x0(AILogoSection aILogoSection, ze zeVar) {
        int i;
        int i2;
        AILogoView aILogoView = aILogoSection.s;
        if (aILogoView != null) {
            if (zeVar.f12961a) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            aILogoView.setVisibility(i2);
            aILogoView.setLogoGravity(zeVar.b);
            aILogoView.setLogoAlpha(zeVar.d);
        }
        if (zeVar.c && !aILogoSection.t) {
            int i3 = R$string.picture3d_editor_text_generic_ai_generation_whether_to_display_AI_logo_title;
            if (tol.b) {
                i = R$string.picture3d_editor_text_generic_ai_generation_whether_to_display_realme_AI_logo_message;
            } else {
                i = R$string.picture3d_editor_text_generic_ai_generation_whether_to_display_AI_logo_message;
            }
            int i4 = R$string.picture3d_editor_text_generic_ai_generation_whether_to_display_AI_logo_button_hide;
            int i5 = R$string.picture3d_editor_text_generic_ai_generation_whether_to_display_AI_logo_button_show;
            b bVar = new b(aILogoSection);
            han.e(aILogoSection.j, "NotificationVM/NotificationAction", new NotificationAction.c(Integer.valueOf(i3), Integer.valueOf(i), 4000L, 1000L, Integer.valueOf(i4), Integer.valueOf(i5), bVar));
            aILogoSection.t = true;
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        AILogoView aILogoView = this.s;
        if (aILogoView != null) {
            aILogoView.post(new y5i(this, 3));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        int i;
        super.onCreate();
        ala<EditingFragment, EditingVM> ala = this.c;
        Context context = ala.e().getContext();
        Intrinsics.checkNotNull(context);
        AILogoView aILogoView = new AILogoView(context, null);
        f0(aILogoView, ala.e().findViewById(R$id.compare_button));
        Resources resources = context.getResources();
        if (i0().b() > i0().a()) {
            i = R$dimen.photo_editor_logo_text_size_horizontal;
        } else {
            i = R$dimen.photo_editor_logo_text_size_vertical;
        }
        aILogoView.setLogoTextSize(resources.getDimensionPixelSize(i));
        aILogoView.setVisibility(8);
        this.s = aILogoView;
        aILogoView.setCloseButtonClickEvent(new xf7(this, 1));
        AILogoView aILogoView2 = this.s;
        if (aILogoView2 != null) {
            aILogoView2.post(new d73(this, 4));
        }
        vpa vpa = this.j;
        han.l(vpa, "PreviewVM/PreviewRenderState", this.q);
        han.l(vpa, "AILogoVM/AILogoState", this.r);
        han.e(vpa, "AILogoVM/AILogoBitmap", new we() { // from class: com.oplus.aiunit.vision.ye
            @Override // com.oplus.aiunit.vision.we
            public final Bitmap a() {
                doj doj = AILogoSection.u;
                AILogoSection aILogoSection = AILogoSection.this;
                Intrinsics.checkNotNullParameter(aILogoSection, "this$0");
                Bitmap createBitmap = Bitmap.createBitmap(aILogoSection.i0().b(), aILogoSection.i0().a(), Bitmap.Config.ARGB_8888);
                AILogoView aILogoView3 = aILogoSection.s;
                if (aILogoView3 != null) {
                    aILogoView3.a(createBitmap, ((float) 1) / aILogoSection.i0().d.getDefault().getScale());
                }
                return createBitmap;
            }
        });
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        AILogoView aILogoView = this.s;
        if (aILogoView != null) {
            u0(aILogoView);
        }
        b bVar = this.q;
        vpa vpa = this.j;
        vpa.h("PreviewVM/PreviewRenderState", bVar);
        vpa.h("AILogoVM/AILogoState", this.r);
    }

    public final void y0() {
        ViewGroup.LayoutParams layoutParams;
        AILogoView aILogoView = this.s;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (aILogoView != null) {
            layoutParams = aILogoView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        }
        if (marginLayoutParams != null) {
            int i = 0;
            if (ResourceUtils.e(this.h)) {
                int width = this.c.e().getWidth();
                AILogoView aILogoView2 = this.s;
                if (aILogoView2 != null) {
                    i = aILogoView2.getWidth();
                }
                i = width - i;
            }
            marginLayoutParams.setMarginStart(i);
            AILogoView aILogoView3 = this.s;
            if (aILogoView3 != null) {
                aILogoView3.requestLayout();
            }
        }
    }
}
