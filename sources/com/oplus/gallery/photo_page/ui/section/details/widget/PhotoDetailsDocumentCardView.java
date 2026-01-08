package com.oplus.gallery.photo_page.ui.section.details.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.oplus.aiunit.vision.hof;
import com.oplus.aiunit.vision.xmf;
import com.oplus.gallery.photo_page.R$drawable;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$layout;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoDetailsDocumentCardView.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0014¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsDocumentCardView;", "Lcom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsBaseCardView;", "", "getLayoutId", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class PhotoDetailsDocumentCardView extends PhotoDetailsBaseCardView {
    public static final /* synthetic */ int m = 0;
    public ImageView j;
    public TextView k;
    public ImageView l;

    @JvmOverloads
    public PhotoDetailsDocumentCardView() {
        throw null;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoDetailsDocumentCardView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public final void a() {
        setOnClickListener(new hof(this, 0));
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public final void b() {
        this.j = (ImageView) getView().findViewById(R$id.iv_path);
        this.k = (TextView) getView().findViewById(R$id.tv_path);
        this.l = (ImageView) getView().findViewById(R$id.iv_go_to_path);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public final void d(boolean z) {
        super.d(z);
        TextView textView = this.k;
        if (textView != null) {
            textView.setTextColor(getNormalTextColor());
        }
        if (z) {
            ImageView imageView = this.j;
            if (imageView != null) {
                imageView.setImageDrawable(ContextCompat.getDrawable(getContext(), R$drawable.photopage_ic_details_path_night));
            }
            ImageView imageView2 = this.l;
            if (imageView2 != null) {
                imageView2.setImageDrawable(ContextCompat.getDrawable(getContext(), R$drawable.photopage_ic_details_arrow_right_night));
                return;
            }
            return;
        }
        ImageView imageView3 = this.j;
        if (imageView3 != null) {
            imageView3.setImageDrawable(ContextCompat.getDrawable(getContext(), R$drawable.photopage_ic_details_path));
        }
        ImageView imageView4 = this.l;
        if (imageView4 != null) {
            imageView4.setImageDrawable(ContextCompat.getDrawable(getContext(), R$drawable.photopage_ic_details_arrow_right));
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public final void f(xmf xmf) {
        TextView textView;
        Intrinsics.checkNotNullParameter(xmf, "photoDetails");
        setPhotoDetails(xmf);
        if (c() && (textView = this.k) != null) {
            textView.setText(xmf.f.o);
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public int getLayoutId() {
        return R$layout.photo_details_document_card;
    }

    @Override // android.view.View, java.lang.Object
    public final String toString() {
        return "PhotoDetailsDocumentCardView@" + hashCode();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoDetailsDocumentCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoDetailsDocumentCardView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public PhotoDetailsDocumentCardView(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsDocumentCardView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
