package com.oplus.gallery.photo_page.ui.section.details.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.OneShotPreDrawListener;
import com.oplus.aiunit.vision.arf;
import com.oplus.aiunit.vision.xmf;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$layout;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoDetailsVideoParamCardView.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0014¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsVideoParamCardView;", "Lcom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsBaseCardView;", "", "getLayoutId", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoDetailsVideoParamCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDetailsVideoParamCardView.kt\ncom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsVideoParamCardView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,134:1\n84#2:135\n*S KotlinDebug\n*F\n+ 1 PhotoDetailsVideoParamCardView.kt\ncom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsVideoParamCardView\n*L\n90#1:135\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoDetailsVideoParamCardView extends PhotoDetailsBaseCardView {
    public static final /* synthetic */ int m = 0;
    public TextView j;
    public TextView k;
    public View l;

    /* compiled from: View.kt */
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnPreDraw$1\n+ 2 PhotoDetailsVideoParamCardView.kt\ncom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsVideoParamCardView\n*L\n1#1,432:1\n90#2:433\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ View f14373a;
        public final /* synthetic */ PhotoDetailsVideoParamCardView b;

        public a(View view, PhotoDetailsVideoParamCardView photoDetailsVideoParamCardView) {
            this.f14373a = view;
            this.b = photoDetailsVideoParamCardView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = PhotoDetailsVideoParamCardView.m;
            this.b.g();
        }
    }

    @JvmOverloads
    public PhotoDetailsVideoParamCardView() {
        throw null;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoDetailsVideoParamCardView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public final void b() {
        if (c()) {
            this.j = (TextView) getView().findViewById(R$id.tv_fps);
            this.k = (TextView) getView().findViewById(R$id.tv_duration);
            this.l = getView().findViewById(R$id.v_line);
            setTextMaxLineObserver(this.j);
            setTextMaxLineObserver(this.k);
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public final void d(boolean z) {
        super.d(z);
        TextView textView = this.j;
        if (textView != null) {
            textView.setTextColor(getNormalTextColor());
        }
        TextView textView2 = this.k;
        if (textView2 != null) {
            textView2.setTextColor(getNormalTextColor());
        }
        View view = this.l;
        if (view != null) {
            view.setBackgroundColor(getLineColor());
        }
        g();
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public final void f(xmf xmf) {
        Intrinsics.checkNotNullParameter(xmf, "photoDetails");
        setPhotoDetails(xmf);
        if (c()) {
            TextView textView = this.j;
            arf arf = xmf.f;
            if (textView != null) {
                textView.setText(arf.B);
            }
            TextView textView2 = this.k;
            if (textView2 != null) {
                textView2.setText(arf.C);
            }
            OneShotPreDrawListener.add(this, new a(this, this));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0018, code lost:
        if (kotlin.text.StringsKt__StringsKt.contains$default(r0, "FPS", false, 2, (java.lang.Object) null) == true) goto L_0x001c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g() {
        /*
            r4 = this;
            android.widget.TextView r0 = r4.j
            r1 = 0
            if (r0 == 0) goto L_0x001b
            java.lang.CharSequence r0 = r0.getText()
            if (r0 == 0) goto L_0x001b
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto L_0x001b
            java.lang.String r2 = "FPS"
            boolean r0 = kotlin.text.StringsKt.e(r0, r2)
            r2 = 1
            if (r0 != r2) goto L_0x001b
            goto L_0x001c
        L_0x001b:
            r2 = r1
        L_0x001c:
            if (r2 == 0) goto L_0x0041
            android.widget.TextView r0 = r4.j
            if (r0 == 0) goto L_0x002f
            java.lang.CharSequence r2 = r0.getText()
            if (r2 == 0) goto L_0x002f
            int r2 = r2.length()
            int r2 = r2 + -3
            goto L_0x0030
        L_0x002f:
            r2 = r1
        L_0x0030:
            android.widget.TextView r3 = r4.j
            if (r3 == 0) goto L_0x003e
            java.lang.CharSequence r3 = r3.getText()
            if (r3 == 0) goto L_0x003e
            int r1 = r3.length()
        L_0x003e:
            r4.e(r0, r2, r1)
        L_0x0041:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsVideoParamCardView.g():void");
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public int getLayoutId() {
        return R$layout.photo_details_video_param_card;
    }

    @Override // android.view.View, java.lang.Object
    public final String toString() {
        return "PhotoDetailsVideoParamCardView@" + hashCode();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoDetailsVideoParamCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoDetailsVideoParamCardView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public PhotoDetailsVideoParamCardView(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsVideoParamCardView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
