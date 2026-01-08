package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.oplus.gallery.foundation.util.brandconfig.ProductBrand;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseWatermarkComponent.kt */
@SourceDebugExtension({"SMAP\nBaseWatermarkComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseWatermarkComponent.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/sectioncomponent/component/BaseWatermarkComponent\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n260#2:151\n262#2,2:152\n68#2,4:154\n40#2:158\n56#2:159\n75#2:160\n1#3:161\n*S KotlinDebug\n*F\n+ 1 BaseWatermarkComponent.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/sectioncomponent/component/BaseWatermarkComponent\n*L\n64#1:151\n66#1:152,2\n74#1:154,4\n74#1:158\n74#1:159\n74#1:160\n*E\n"})
/* loaded from: classes10.dex */
public abstract class ly1 implements fla {

    /* renamed from: a  reason: collision with root package name */
    public final ala<EditingFragment, EditingVM> f6960a;
    public final LayoutInflater b;
    public final Function1<View, Unit> c;
    public final Function1<View, Unit> d;
    public View e;

    /* compiled from: View.kt */
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 BaseWatermarkComponent.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/sectioncomponent/component/BaseWatermarkComponent\n*L\n1#1,432:1\n72#2:433\n73#2:439\n75#3,5:434\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a implements View.OnLayoutChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ly1 f6961a;

        public a(ly1 ly1) {
            this.f6961a = ly1;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            view.removeOnLayoutChangeListener(this);
            kg8.c("BaseWatermarkComponent", 3, b.INSTANCE);
            ly1 ly1 = this.f6961a;
            ly1.d(new c(ly1));
        }
    }

    /* compiled from: BaseWatermarkComponent.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateViewPosition: ";
        }
    }

    /* compiled from: BaseWatermarkComponent.kt */
    @SourceDebugExtension({"SMAP\nBaseWatermarkComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseWatermarkComponent.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/sectioncomponent/component/BaseWatermarkComponent$updateViewPosition$1$2\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,150:1\n262#2,2:151\n*S KotlinDebug\n*F\n+ 1 BaseWatermarkComponent.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/sectioncomponent/component/BaseWatermarkComponent$updateViewPosition$1$2\n*L\n77#1:151,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ ly1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ly1 ly1) {
            super(1);
            this.this$0 = ly1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            View view = this.this$0.e;
            if (view != null) {
                int i = 0;
                if (!(view != null && view.getVisibility() == 0)) {
                    i = 8;
                }
                view.setVisibility(i);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super android.view.View, kotlin.Unit> */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super android.view.View, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public ly1(ala<EditingFragment, EditingVM> ala, LayoutInflater layoutInflater, Function1<? super View, Unit> function1, Function1<? super View, Unit> function12) {
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(function1, "attachView");
        Intrinsics.checkNotNullParameter(function12, "detachView");
        this.f6960a = ala;
        this.b = layoutInflater;
        this.c = function1;
        this.d = function12;
    }

    @Override // com.oplus.aiunit.vision.fla
    public final void a() {
        View view = this.e;
        if (view == null) {
            return;
        }
        if (!ViewCompat.isLaidOut(view) || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new a(this));
            return;
        }
        kg8.c("BaseWatermarkComponent", 3, b.INSTANCE);
        d(new c(this));
    }

    @Override // com.oplus.aiunit.vision.fla
    public final void b() {
        SuitableSizeTextView suitableSizeTextView;
        String str;
        int i;
        if (this.e == null) {
            ala<EditingFragment, EditingVM> ala = this.f6960a;
            Context context = ala.Y().getContext();
            if (context != null) {
                View inflate = this.b.inflate(R$layout.picture3d_editor_image_quality_enhance_watermark_view, (ViewGroup) ((RelativeLayout) ala.e().findViewById(R$id.photo_editor_ui_framework)), false);
                inflate.setVisibility(4);
                Intrinsics.checkNotNull(inflate);
                this.c.invoke(inflate);
                this.e = inflate;
                ImageView imageView = (ImageView) inflate.findViewById(R$id.editor_image_quality_enhance_watermark_iv);
                if (imageView != null && bq4.e("is_region_cn", false, 6)) {
                    imageView.setVisibility(8);
                }
                String i2 = bq4.i("product_brand", null);
                View view = this.e;
                if (!(view == null || (suitableSizeTextView = (SuitableSizeTextView) view.findViewById(R$id.editor_image_quality_enhance_watermark_tv)) == null)) {
                    if (bq4.e("is_region_cn", false, 6)) {
                        str = "";
                    } else {
                        if (Intrinsics.areEqual(i2, ProductBrand.ONEPLUS_BRAND.getBrand())) {
                            i = R$string.picture3d_editor_text_generic_ai_generation_hint_oneplus_new;
                        } else if (Intrinsics.areEqual(i2, ProductBrand.REALME_BRAND.getBrand())) {
                            i = R$string.picture3d_editor_text_generic_ai_generation_hint_realme_next;
                        } else {
                            i = R$string.picture3d_editor_text_generic_ai_generation_hint_oppo;
                        }
                        str = context.getString(i);
                        Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                    }
                    suitableSizeTextView.setText(Html.fromHtml(str, 0));
                }
                a();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.fla
    public final void c() {
        View view = this.e;
        if (view != null) {
            view.setEnabled(true);
        }
    }

    public abstract void d(c cVar);

    @Override // com.oplus.aiunit.vision.fla
    public final void destroy() {
        View view = this.e;
        if (view != null) {
            this.d.invoke(view);
        }
    }

    @Override // com.oplus.aiunit.vision.fla
    public final void setVisible(boolean z) {
        int i;
        View view = this.e;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }
}
