package com.oplus.gallery.videoeditorpage.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.AttrRes;
import com.baidu.mapauto.auth.net.a;
import com.oplus.gallery.videoeditorpage.common.ui.SuitableSizeG2TextView;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SquareProgressBar.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001R.\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR*\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R*\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00138\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\"\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u001b8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/widget/SquareProgressBar;", "Landroid/widget/RelativeLayout;", "Landroid/graphics/Bitmap;", "value", a.b, "Landroid/graphics/Bitmap;", "getImageBitmap", "()Landroid/graphics/Bitmap;", "setImageBitmap", "(Landroid/graphics/Bitmap;)V", "imageBitmap", "", "b", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getProgress", "()F", "setProgress", "(F)V", "progress", "", "c", "Z", "getShowProgressValueText", "()Z", "setShowProgressValueText", "(Z)V", "showProgressValueText", "", "d", "Ljava/lang/String;", "getProgressValueText", "()Ljava/lang/String;", "setProgressValueText", "(Ljava/lang/String;)V", "progressValueText", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class SquareProgressBar extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    public Bitmap f15901a;
    public float b;
    public boolean c;
    public String d;
    public final ImageView e;
    public final SquareProgressView f;
    public final SuitableSizeG2TextView g;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SquareProgressBar(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final Bitmap getImageBitmap() {
        return this.f15901a;
    }

    public final float getProgress() {
        return this.b;
    }

    public final String getProgressValueText() {
        return this.d;
    }

    public final boolean getShowProgressValueText() {
        return this.c;
    }

    public final void setImageBitmap(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            ImageView imageView = this.e;
            if (imageView != null) {
                imageView.setImageBitmap(bitmap);
            }
            this.f15901a = bitmap;
        }
    }

    public final void setProgress(float f) {
        if (f >= 0.0f) {
            SquareProgressView squareProgressView = this.f;
            if (squareProgressView != null) {
                squareProgressView.setDrawProgress(f);
            }
            this.b = f;
        }
    }

    public final void setProgressValueText(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        SuitableSizeG2TextView suitableSizeG2TextView = this.g;
        if (suitableSizeG2TextView != null) {
            suitableSizeG2TextView.setText(str);
        }
        this.d = str;
    }

    public final void setShowProgressValueText(boolean z) {
        int i;
        SuitableSizeG2TextView suitableSizeG2TextView = this.g;
        if (suitableSizeG2TextView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            suitableSizeG2TextView.setVisibility(i);
        }
        this.c = z;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SquareProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SquareProgressBar(Context context, AttributeSet attributeSet, @AttrRes int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SquareProgressBar(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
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
            java.lang.String r5 = ""
            r1.d = r5
            int[] r5 = com.oplus.gallery.videoeditorpage.R$styleable.SquareProgressBar
            android.content.res.TypedArray r3 = r2.obtainStyledAttributes(r3, r5, r4, r0)
            java.lang.String r4 = "obtainStyledAttributes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            int r4 = com.oplus.gallery.videoeditorpage.R$styleable.SquareProgressBar_bitmapMaxHeight     // Catch: all -> 0x0062
            android.content.res.Resources r5 = r1.getResources()     // Catch: all -> 0x0062
            int r0 = com.oplus.gallery.videoeditorpage.R$dimen.videoeditor_save_video_image_max_height     // Catch: all -> 0x0062
            int r5 = r5.getDimensionPixelOffset(r0)     // Catch: all -> 0x0062
            int r4 = r3.getDimensionPixelOffset(r4, r5)     // Catch: all -> 0x0062
            r3.recycle()
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r2)
            int r3 = com.oplus.gallery.videoeditorpage.R$layout.editor_save_suqare_progress_bar_layout
            r5 = 1
            android.view.View r2 = r2.inflate(r3, r1, r5)
            int r3 = com.oplus.gallery.videoeditorpage.R$id.wrap_progress_image
            android.view.View r3 = r2.findViewById(r3)
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            r1.e = r3
            r3.setMaxHeight(r4)
            int r3 = com.oplus.gallery.videoeditorpage.R$id.wrap_progress_bar
            android.view.View r3 = r2.findViewById(r3)
            com.oplus.gallery.videoeditorpage.widget.SquareProgressView r3 = (com.oplus.gallery.videoeditorpage.widget.SquareProgressView) r3
            r1.f = r3
            int r3 = com.oplus.gallery.videoeditorpage.R$id.wrap_progress_value_text
            android.view.View r2 = r2.findViewById(r3)
            com.oplus.gallery.videoeditorpage.common.ui.SuitableSizeG2TextView r2 = (com.oplus.gallery.videoeditorpage.common.ui.SuitableSizeG2TextView) r2
            r1.g = r2
            return
        L_0x0062:
            r1 = move-exception
            r3.recycle()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.widget.SquareProgressBar.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
