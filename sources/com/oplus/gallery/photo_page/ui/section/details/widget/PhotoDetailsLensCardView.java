package com.oplus.gallery.photo_page.ui.section.details.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.oplus.aiunit.vision.arf;
import com.oplus.aiunit.vision.h01;
import com.oplus.aiunit.vision.xmf;
import com.oplus.gallery.photo_page.R$color;
import com.oplus.gallery.photo_page.R$drawable;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$layout;
import com.oplus.gallery.photo_page.R$string;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoDetailsLensCardView.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0014¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsLensCardView;", "Lcom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsBaseCardView;", "Lcom/oplus/aiunit/vision/arf;", "viewData", "", "setCameraLens", "", "getLayoutId", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoDetailsLensCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDetailsLensCardView.kt\ncom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsLensCardView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,454:1\n387#1,3:465\n386#1,4:468\n386#1,4:472\n386#1,4:476\n304#2,2:455\n262#2,2:457\n304#2,2:459\n304#2,2:461\n304#2,2:463\n*S KotlinDebug\n*F\n+ 1 PhotoDetailsLensCardView.kt\ncom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsLensCardView\n*L\n354#1:465,3\n364#1:468,4\n374#1:472,4\n376#1:476,4\n222#1:455,2\n235#1:457,2\n302#1:459,2\n304#1:461,2\n306#1:463,2\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoDetailsLensCardView extends PhotoDetailsBaseCardView {
    public TextView j;
    public ImageView k;
    public ImageView l;
    public FrameLayout m;
    public TextView n;
    public TextView o;
    public TextView p;
    public TextView q;
    public TextView r;
    public TextView s;
    public View t;
    public View u;
    public View v;
    public final Map<Long, Pair<Integer, Integer>> w;
    public final Map<Boolean, Pair<Integer, Integer>> x;
    public final Map<Integer, Pair<Integer, Integer>> y;
    public final Map<Long, Pair<Integer, Integer>> z;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoDetailsLensCardView(Context context) {
        this(context, null, 0, 14, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    private final void setCameraLens(arf arf) {
        String str;
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        int i2;
        String str2 = arf.g;
        if (str2 != null) {
            switch (str2.hashCode()) {
                case 3015911:
                    if (str2.equals("back")) {
                        str = getContext().getResources().getString(R$string.photopage_details_back_camera);
                        Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                        break;
                    }
                    str = getContext().getResources().getString(R$string.photopage_details_no_lens_information);
                    Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                    break;
                case 3556266:
                    if (str2.equals("tele")) {
                        str = getContext().getResources().getString(R$string.photopage_details_telephoto_camera);
                        Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                        break;
                    }
                    str = getContext().getResources().getString(R$string.photopage_details_no_lens_information);
                    Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                    break;
                case 3649235:
                    if (str2.equals("wide")) {
                        str = getContext().getResources().getString(R$string.photopage_details_wide_camera);
                        Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                        break;
                    }
                    str = getContext().getResources().getString(R$string.photopage_details_no_lens_information);
                    Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                    break;
                case 97705513:
                    if (str2.equals("front")) {
                        str = getContext().getResources().getString(R$string.photopage_details_front_camera);
                        Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                        break;
                    }
                    str = getContext().getResources().getString(R$string.photopage_details_no_lens_information);
                    Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                    break;
                case 103652300:
                    if (str2.equals("macro")) {
                        str = getContext().getResources().getString(R$string.photopage_details_macro_camera);
                        Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                        break;
                    }
                    str = getContext().getResources().getString(R$string.photopage_details_no_lens_information);
                    Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                    break;
                case 103890628:
                    if (str2.equals("micro")) {
                        str = getContext().getResources().getString(R$string.photopage_details_micro_camera);
                        Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                        break;
                    }
                    str = getContext().getResources().getString(R$string.photopage_details_no_lens_information);
                    Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                    break;
                case 140516147:
                    if (str2.equals("has_info")) {
                        str = arf.h;
                        break;
                    }
                    str = getContext().getResources().getString(R$string.photopage_details_no_lens_information);
                    Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                    break;
                case 2055140039:
                    if (str2.equals("ultra wide")) {
                        str = getContext().getResources().getString(R$string.photopage_details_ultra_wide_camera);
                        Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                        break;
                    }
                    str = getContext().getResources().getString(R$string.photopage_details_no_lens_information);
                    Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                    break;
                default:
                    str = getContext().getResources().getString(R$string.photopage_details_no_lens_information);
                    Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                    break;
            }
        } else {
            str = "";
        }
        boolean z4 = true;
        boolean z5 = !Intrinsics.areEqual(g(arf), arf.f);
        boolean areEqual = Intrinsics.areEqual(arf.g, "none");
        Intrinsics.areEqual(arf.g, "has_info");
        boolean z6 = !h01.d();
        int i3 = 0;
        if (arf.t == 536870912) {
            z = true;
        } else {
            z = false;
        }
        TextView textView = this.n;
        if (textView != null) {
            textView.setText(getContext().getResources().getString(R$string.photopage_details_no_lens_information));
        }
        TextView textView2 = this.o;
        if (textView2 != null) {
            textView2.setText(str);
        }
        FrameLayout frameLayout = this.m;
        if (frameLayout != null) {
            if (z6 || z5 || (z && areEqual)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            frameLayout.setVisibility(i2);
        }
        TextView textView3 = this.n;
        if (textView3 != null) {
            if (z5 || !areEqual) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                i = 8;
            } else {
                i = 0;
            }
            textView3.setVisibility(i);
        }
        TextView textView4 = this.o;
        if (textView4 != null) {
            if (!z5 && !areEqual) {
                z4 = false;
            }
            if (z4) {
                i3 = 8;
            }
            textView4.setVisibility(i3);
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public final void b() {
        this.j = (TextView) getView().findViewById(R$id.tv_model);
        this.k = (ImageView) getView().findViewById(R$id.iv_model_left);
        this.l = (ImageView) getView().findViewById(R$id.iv_model_right);
        this.m = (FrameLayout) getView().findViewById(R$id.fl_camera_lens);
        this.n = (TextView) getView().findViewById(R$id.tv_no_camera_lens);
        this.o = (TextView) getView().findViewById(R$id.tv_camera_lens);
        this.p = (TextView) getView().findViewById(R$id.tv_resolution);
        this.q = (TextView) getView().findViewById(R$id.tv_width_height);
        this.r = (TextView) getView().findViewById(R$id.tv_size);
        this.s = (TextView) getView().findViewById(R$id.tv_mime_type);
        this.t = getView().findViewById(R$id.v_line_to_end_of_resolution);
        this.u = getView().findViewById(R$id.v_line_to_end_of_width_height);
        this.v = getView().findViewById(R$id.v_line_to_end_of_size);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public final void d(boolean z) {
        int i;
        Drawable drawable;
        super.d(z);
        if (z) {
            i = ContextCompat.getColor(getContext(), R$color.photopage_details_card_small_text_night);
        } else {
            i = ContextCompat.getColor(getContext(), R$color.photopage_details_card_small_text);
        }
        if (z) {
            drawable = ContextCompat.getDrawable(getContext(), R$drawable.photopage_bg_photo_details_lens_line_night);
        } else {
            drawable = ContextCompat.getDrawable(getContext(), R$drawable.photopage_bg_photo_details_lens_line);
        }
        TextView textView = this.j;
        if (textView != null) {
            textView.setTextColor(getNormalTextColor());
        }
        TextView textView2 = this.n;
        if (textView2 != null) {
            textView2.setTextColor(i);
        }
        TextView textView3 = this.o;
        if (textView3 != null) {
            textView3.setTextColor(getNormalTextColor());
        }
        View view = this.t;
        if (view != null) {
            view.setBackground(drawable);
        }
        View view2 = this.u;
        if (view2 != null) {
            view2.setBackground(drawable);
        }
        View view3 = this.v;
        if (view3 != null) {
            view3.setBackground(drawable);
        }
        TextView textView4 = this.p;
        if (textView4 != null) {
            textView4.setTextColor(i);
        }
        TextView textView5 = this.q;
        if (textView5 != null) {
            textView5.setTextColor(i);
        }
        TextView textView6 = this.r;
        if (textView6 != null) {
            textView6.setTextColor(i);
        }
        TextView textView7 = this.s;
        if (textView7 != null) {
            textView7.setTextColor(i);
        }
        h();
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public final void f(xmf xmf) {
        Intrinsics.checkNotNullParameter(xmf, "photoDetails");
        setPhotoDetails(xmf);
        if (c()) {
            arf arf = xmf.f;
            TextView textView = this.j;
            if (textView != null) {
                textView.setText(g(arf));
            }
            setCameraLens(arf);
            h();
            TextView textView2 = this.p;
            if (textView2 != null) {
                textView2.setText(arf.k);
            }
            TextView textView3 = this.q;
            if (textView3 != null) {
                textView3.setText(arf.l);
            }
            TextView textView4 = this.r;
            if (textView4 != null) {
                textView4.setText(arf.m);
            }
            TextView textView5 = this.s;
            if (textView5 != null) {
                textView5.setText(arf.n);
            }
        }
    }

    public final String g(arf arf) {
        xmf photoDetails = getPhotoDetails();
        boolean z = false;
        if (photoDetails != null && photoDetails.s()) {
            z = true;
        }
        if (z) {
            if (arf.z == 1002) {
                String string = getContext().getResources().getString(R$string.photopage_details_screen_recordings);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
        } else if (arf.t == 1001) {
            String string2 = getContext().getResources().getString(R$string.photopage_details_screenshots);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        String str = arf.f;
        if (str == null) {
            return "";
        }
        if (!Intrinsics.areEqual(str, "")) {
            return str;
        }
        String string3 = getContext().getResources().getString(R$string.photopage_details_no_camera_information);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public int getLayoutId() {
        return R$layout.photo_details_lens_card;
    }

    /* JADX WARNING: Removed duplicated region for block: B:46:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00df  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0115  */
    /* JADX WARNING: Removed duplicated region for block: B:83:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h() {
        /*
        // Method dump skipped, instructions count: 293
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsLensCardView.h():void");
    }

    @Override // android.view.View, java.lang.Object
    public final String toString() {
        return "PhotoDetailsLensCardView@" + hashCode();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoDetailsLensCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoDetailsLensCardView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PhotoDetailsLensCardView(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoDetailsLensCardView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Pair pair = TuplesKt.to(1002L, new Pair(Integer.valueOf(R$drawable.photopage_ic_details_record), Integer.valueOf(R$drawable.photopage_ic_details_record_night)));
        Pair pair2 = TuplesKt.to(8192L, new Pair(Integer.valueOf(R$drawable.photopage_ic_details_fast_video), Integer.valueOf(R$drawable.photopage_ic_details_fast_video_night)));
        int i3 = R$drawable.photopage_ic_details_slow_video;
        Integer valueOf = Integer.valueOf(i3);
        int i4 = R$drawable.photopage_ic_details_slow_video_night;
        this.w = MapsKt.mapOf(pair, pair2, TuplesKt.to(2048L, new Pair(valueOf, Integer.valueOf(i4))), TuplesKt.to(1024L, new Pair(Integer.valueOf(i3), Integer.valueOf(i4))));
        this.x = MapsKt.mapOf(TuplesKt.to(Boolean.TRUE, new Pair(Integer.valueOf(R$drawable.photopage_ic_details_flash), Integer.valueOf(R$drawable.photopage_ic_details_flash_night))), TuplesKt.to(Boolean.FALSE, new Pair(Integer.valueOf(R$drawable.photopage_ic_details_no_flash), Integer.valueOf(R$drawable.photopage_ic_details_no_flash_night))));
        this.y = MapsKt.mapOf(TuplesKt.to(2, new Pair(Integer.valueOf(R$drawable.photopage_ic_details_hlg), Integer.valueOf(R$drawable.photopage_ic_details_hlg_night))), TuplesKt.to(5, new Pair(Integer.valueOf(R$drawable.photopage_ic_details_dolby), Integer.valueOf(R$drawable.photopage_ic_details_dolby_night))), TuplesKt.to(3, new Pair(Integer.valueOf(R$drawable.photopage_ic_details_hdr10), Integer.valueOf(R$drawable.photopage_ic_details_hdr10_night))), TuplesKt.to(4, new Pair(Integer.valueOf(R$drawable.photopage_ic_details_hdr10plus), Integer.valueOf(R$drawable.photopage_ic_details_hdr10plus_night))));
        this.z = MapsKt.mutableMapOf(TuplesKt.to(1001L, new Pair(Integer.valueOf(R$drawable.photopage_ic_details_screenshot), Integer.valueOf(R$drawable.photopage_ic_details_screenshot_night))), TuplesKt.to(1048576L, new Pair(Integer.valueOf(R$drawable.photopage_ic_details_figure), Integer.valueOf(R$drawable.photopage_ic_details_figure_night))), TuplesKt.to(128L, new Pair(Integer.valueOf(R$drawable.photopage_ic_details_cshots), Integer.valueOf(R$drawable.photopage_ic_details_cshots_night))), TuplesKt.to(134217728L, new Pair(Integer.valueOf(R$drawable.photopage_ic_details_olive), Integer.valueOf(R$drawable.photopage_ic_details_olive_night))), TuplesKt.to(64L, new Pair(Integer.valueOf(R$drawable.photopage_ic_details_gif), Integer.valueOf(R$drawable.photopage_ic_details_gif_night))), TuplesKt.to(2L, new Pair(Integer.valueOf(R$drawable.photopage_ic_details_raw), Integer.valueOf(R$drawable.photopage_ic_details_raw_night))), TuplesKt.to(536870912L, new Pair(Integer.valueOf(R$drawable.photopage_ic_details_group_photo), Integer.valueOf(R$drawable.photopage_ic_details_group_photo_night))));
    }
}
