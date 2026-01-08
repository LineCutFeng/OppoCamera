package com.oplus.gallery.photo_page.ui.section.details.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewKt;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.arf;
import com.oplus.aiunit.vision.xmf;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$layout;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: PhotoDetailsImageParamCardView.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0014¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsImageParamCardView;", "Lcom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsBaseCardView;", "", "getLayoutId", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoDetailsImageParamCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDetailsImageParamCardView.kt\ncom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsImageParamCardView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,308:1\n84#2:309\n1313#3,2:310\n*S KotlinDebug\n*F\n+ 1 PhotoDetailsImageParamCardView.kt\ncom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsImageParamCardView\n*L\n135#1:309\n253#1:310,2\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoDetailsImageParamCardView extends PhotoDetailsBaseCardView {
    public static final /* synthetic */ int t = 0;
    public TextView j;
    public TextView k;
    public TextView l;
    public TextView m;
    public TextView n;
    public boolean o;
    public View p;
    public View q;
    public View r;
    public View s;

    /* compiled from: View.kt */
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnPreDraw$1\n+ 2 PhotoDetailsImageParamCardView.kt\ncom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsImageParamCardView\n*L\n1#1,432:1\n135#2:433\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ View f14370a;
        public final /* synthetic */ PhotoDetailsImageParamCardView b;

        public a(View view, PhotoDetailsImageParamCardView photoDetailsImageParamCardView) {
            this.f14370a = view;
            this.b = photoDetailsImageParamCardView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = PhotoDetailsImageParamCardView.t;
            this.b.g();
        }
    }

    @JvmOverloads
    public PhotoDetailsImageParamCardView() {
        throw null;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoDetailsImageParamCardView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public final void b() {
        this.j = (TextView) getView().findViewById(R$id.tv_iso);
        this.k = (TextView) getView().findViewById(R$id.tv_ev);
        this.l = (TextView) getView().findViewById(R$id.tv_shutter_speed);
        this.m = (TextView) getView().findViewById(R$id.tv_actual_aperture);
        this.n = (TextView) getView().findViewById(R$id.tv_actual_focal_length);
        this.p = getView().findViewById(R$id.v_line_to_end_of_iso);
        this.q = getView().findViewById(R$id.v_line_to_end_of_ev);
        this.r = getView().findViewById(R$id.v_line_to_end_of_shutter_speed);
        this.s = getView().findViewById(R$id.v_line_to_end_of_actual_aperture);
        setTextMaxLineObserver(this.j);
        setTextMaxLineObserver(this.k);
        setTextMaxLineObserver(this.l);
        setTextMaxLineObserver(this.m);
        setTextMaxLineObserver(this.n);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public final void d(boolean z) {
        super.d(z);
        View view = this.p;
        if (view != null) {
            view.setBackgroundColor(getLineColor());
        }
        View view2 = this.q;
        if (view2 != null) {
            view2.setBackgroundColor(getLineColor());
        }
        View view3 = this.r;
        if (view3 != null) {
            view3.setBackgroundColor(getLineColor());
        }
        View view4 = this.s;
        if (view4 != null) {
            view4.setBackgroundColor(getLineColor());
        }
        TextView textView = this.j;
        if (textView != null) {
            textView.setTextColor(getNormalTextColor());
        }
        TextView textView2 = this.k;
        if (textView2 != null) {
            textView2.setTextColor(getNormalTextColor());
        }
        TextView textView3 = this.l;
        if (textView3 != null) {
            textView3.setTextColor(getNormalTextColor());
        }
        TextView textView4 = this.m;
        if (textView4 != null) {
            textView4.setTextColor(getNormalTextColor());
        }
        TextView textView5 = this.n;
        if (textView5 != null) {
            textView5.setTextColor(getNormalTextColor());
        }
        g();
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public final void f(xmf xmf) {
        String str;
        ViewGroup.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        int i;
        String str2;
        ViewGroup.LayoutParams layoutParams3;
        int i2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z;
        int i3;
        arf arf;
        arf arf2;
        arf arf3;
        arf arf4;
        arf arf5;
        TextView textView;
        arf arf6;
        TextView textView2;
        arf arf7;
        Intrinsics.checkNotNullParameter(xmf, "photoDetails");
        setPhotoDetails(xmf);
        if (c()) {
            xmf photoDetails = getPhotoDetails();
            if (photoDetails == null || (arf7 = photoDetails.f) == null || (str = arf7.u) == null) {
                str = "-";
            }
            TextView textView3 = this.j;
            ConstraintLayout.LayoutParams layoutParams4 = null;
            if (textView3 != null) {
                layoutParams = textView3.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            } else {
                layoutParams2 = null;
            }
            if (layoutParams2 == null) {
                layoutParams2 = new ConstraintLayout.LayoutParams(getContext().getResources().getDimensionPixelSize(R$dimen.photopage_detail_view_dimen_0dp), -2);
            }
            int i4 = layoutParams2.endToStart;
            if (Intrinsics.areEqual(str, "-")) {
                TextView textView4 = this.j;
                if (textView4 != null) {
                    textView4.setGravity(17);
                }
                i = R$id.tv_ev;
            } else {
                TextView textView5 = this.j;
                if (textView5 != null) {
                    textView5.setGravity(8388739);
                }
                i = -1;
            }
            layoutParams2.endToStart = i;
            if (!(i4 == i || (textView2 = this.j) == null)) {
                textView2.setLayoutParams(layoutParams2);
            }
            xmf photoDetails2 = getPhotoDetails();
            if (photoDetails2 == null || (arf6 = photoDetails2.f) == null || (str2 = arf6.x) == null) {
                str2 = "-";
            }
            TextView textView6 = this.n;
            if (textView6 != null) {
                layoutParams3 = textView6.getLayoutParams();
            } else {
                layoutParams3 = null;
            }
            if (layoutParams3 instanceof ConstraintLayout.LayoutParams) {
                layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
            }
            if (layoutParams4 == null) {
                layoutParams4 = new ConstraintLayout.LayoutParams(getContext().getResources().getDimensionPixelSize(R$dimen.photopage_detail_view_dimen_0dp), -2);
            }
            int i5 = layoutParams4.startToEnd;
            if (Intrinsics.areEqual(str2, "-")) {
                TextView textView7 = this.n;
                if (textView7 != null) {
                    textView7.setGravity(17);
                }
                i2 = R$id.tv_actual_aperture;
            } else {
                TextView textView8 = this.n;
                if (textView8 != null) {
                    textView8.setGravity(8388741);
                }
                i2 = -1;
            }
            layoutParams4.startToEnd = i2;
            if (!(i5 == i2 || (textView = this.n) == null)) {
                textView.setLayoutParams(layoutParams4);
            }
            xmf photoDetails3 = getPhotoDetails();
            if (photoDetails3 == null || (arf5 = photoDetails3.f) == null || (str3 = arf5.u) == null) {
                str3 = "-";
            }
            xmf photoDetails4 = getPhotoDetails();
            if (photoDetails4 == null || (arf4 = photoDetails4.f) == null || (str4 = arf4.v) == null) {
                str4 = "-";
            }
            xmf photoDetails5 = getPhotoDetails();
            if (photoDetails5 == null || (arf3 = photoDetails5.f) == null || (str5 = arf3.w) == null) {
                str5 = "-";
            }
            xmf photoDetails6 = getPhotoDetails();
            if (photoDetails6 == null || (arf2 = photoDetails6.f) == null || (str6 = arf2.y) == null) {
                str6 = "-";
            }
            xmf photoDetails7 = getPhotoDetails();
            if (photoDetails7 == null || (arf = photoDetails7.f) == null || (str7 = arf.x) == null) {
                str7 = "-";
            }
            if (Intrinsics.areEqual(str3, "-") || Intrinsics.areEqual(str4, "-") || Intrinsics.areEqual(str5, "-") || Intrinsics.areEqual(str6, "-") || Intrinsics.areEqual(str7, "-")) {
                z = true;
            } else {
                z = false;
            }
            if (this.o != z) {
                this.o = z;
                for (View view : ViewKt.getAllViews(this)) {
                    if (view instanceof TextView) {
                        TextView textView9 = (TextView) view;
                        ViewGroup.LayoutParams layoutParams5 = textView9.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                        ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
                        if (z) {
                            i3 = -1;
                        } else {
                            i3 = -2;
                        }
                        layoutParams6.matchConstraintMaxWidth = i3;
                        textView9.setLayoutParams(layoutParams6);
                    }
                }
            }
            TextView textView10 = this.j;
            arf arf8 = xmf.f;
            if (textView10 != null) {
                textView10.setText(arf8.u);
            }
            TextView textView11 = this.k;
            if (textView11 != null) {
                textView11.setText(arf8.v);
            }
            TextView textView12 = this.l;
            if (textView12 != null) {
                textView12.setText(arf8.w);
            }
            TextView textView13 = this.m;
            if (textView13 != null) {
                textView13.setText(arf8.y);
            }
            TextView textView14 = this.n;
            if (textView14 != null) {
                textView14.setText(arf8.x);
            }
            OneShotPreDrawListener.add(this, new a(this, this));
        }
    }

    public final void g() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        CharSequence text;
        CharSequence text2;
        arf arf;
        String str;
        arf arf2;
        String str2;
        int i2;
        int i3;
        CharSequence text3;
        CharSequence text4;
        arf arf3;
        String str3;
        arf arf4;
        String str4;
        arf arf5;
        String str5;
        xmf photoDetails = getPhotoDetails();
        boolean z5 = true;
        int i4 = 0;
        if (photoDetails == null || (arf5 = photoDetails.f) == null || (str5 = arf5.u) == null || !(StringsKt__StringsKt.contains$default(str5, ExifInterface.TAG_RW2_ISO, false, 2, (Object) null))) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            e(this.j, 0, 3);
        }
        xmf photoDetails2 = getPhotoDetails();
        if (photoDetails2 == null || (arf4 = photoDetails2.f) == null || (str4 = arf4.v) == null || !(StringsKt__StringsKt.contains$default(str4, "ev", false, 2, (Object) null))) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            e(this.k, 0, 2);
        }
        xmf photoDetails3 = getPhotoDetails();
        if (photoDetails3 == null || (arf3 = photoDetails3.f) == null || (str3 = arf3.w) == null || !(StringsKt__StringsKt.contains$default(str3, "s", false, 2, (Object) null))) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            TextView textView = this.l;
            if (textView == null || (text4 = textView.getText()) == null) {
                i2 = 0;
            } else {
                i2 = text4.length() - 1;
            }
            TextView textView2 = this.l;
            if (textView2 == null || (text3 = textView2.getText()) == null) {
                i3 = 0;
            } else {
                i3 = text3.length();
            }
            e(textView, i2, i3);
        }
        xmf photoDetails4 = getPhotoDetails();
        if (photoDetails4 == null || (arf2 = photoDetails4.f) == null || (str2 = arf2.y) == null || !(StringsKt__StringsKt.contains$default(str2, "f", false, 2, (Object) null))) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (z4) {
            e(this.m, 1, 2);
        }
        xmf photoDetails5 = getPhotoDetails();
        if (photoDetails5 == null || (arf = photoDetails5.f) == null || (str = arf.x) == null || !(StringsKt__StringsKt.contains$default(str, "mm", false, 2, (Object) null))) {
            z5 = false;
        }
        if (z5) {
            TextView textView3 = this.n;
            if (textView3 == null || (text2 = textView3.getText()) == null) {
                i = 0;
            } else {
                i = text2.length() - 2;
            }
            TextView textView4 = this.n;
            if (!(textView4 == null || (text = textView4.getText()) == null)) {
                i4 = text.length();
            }
            e(textView3, i, i4);
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public int getLayoutId() {
        return R$layout.photo_details_image_param_card;
    }

    @Override // android.view.View, java.lang.Object
    public final String toString() {
        return "PhotoDetailsImageParamCardView@" + hashCode();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoDetailsImageParamCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoDetailsImageParamCardView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public PhotoDetailsImageParamCardView(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
        /*
            r1 = this;
            r0 = r5 & 2
            if (r0 == 0) goto L_0x0005
            r3 = 0
        L_0x0005:
            r5 = r5 & 4
            r0 = 0
            if (r5 == 0) goto L_0x000b
            r4 = r0
        L_0x000b:
            java.lang.String r5 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            r1.<init>(r2, r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsImageParamCardView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
