package com.oplus.gallery.photo_page.ui.section.details.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.oplus.aiunit.vision.bmk;
import com.oplus.aiunit.vision.xmf;
import com.oplus.gallery.photo_page.R$drawable;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$layout;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoDetailsAlbumSetCardView.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0014¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsAlbumSetCardView;", "Lcom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsBaseCardView;", "", "getLayoutId", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class PhotoDetailsAlbumSetCardView extends PhotoDetailsBaseCardView {
    public static final /* synthetic */ int m = 0;
    public ImageView j;
    public TextView k;
    public ImageView l;

    @JvmOverloads
    public PhotoDetailsAlbumSetCardView() {
        throw null;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoDetailsAlbumSetCardView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public final void a() {
        setOnClickListener(new bmk(this, 2));
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public final void b() {
        this.j = (ImageView) getView().findViewById(R$id.iv_from);
        this.k = (TextView) getView().findViewById(R$id.tv_from);
        this.l = (ImageView) getView().findViewById(R$id.iv_go_to_from);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public final void d(boolean z) {
        super.d(z);
        TextView textView = this.k;
        if (textView != null) {
            textView.setTextColor(getNormalTextColor());
        }
        g();
        if (z) {
            ImageView imageView = this.j;
            if (imageView != null) {
                imageView.setImageDrawable(ContextCompat.getDrawable(getContext(), R$drawable.photopage_ic_details_come_from_night));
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
            imageView3.setImageDrawable(ContextCompat.getDrawable(getContext(), R$drawable.photopage_ic_details_come_from));
        }
        ImageView imageView4 = this.l;
        if (imageView4 != null) {
            imageView4.setImageDrawable(ContextCompat.getDrawable(getContext(), R$drawable.photopage_ic_details_arrow_right));
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public final void f(xmf xmf) {
        Intrinsics.checkNotNullParameter(xmf, "photoDetails");
        setPhotoDetails(xmf);
        if (c()) {
            g();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:63:0x00f6  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0104  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g() {
        /*
        // Method dump skipped, instructions count: 271
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsAlbumSetCardView.g():void");
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public int getLayoutId() {
        return R$layout.photo_details_album_set_card;
    }

    @Override // android.view.View, java.lang.Object
    public final String toString() {
        return "PhotoDetailsAlbumSetCardView@" + hashCode();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoDetailsAlbumSetCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoDetailsAlbumSetCardView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public PhotoDetailsAlbumSetCardView(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsAlbumSetCardView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
