package com.oplus.gallery.photoeditor.editingvvm.aicomposition.cropselector;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.baidu.mapauto.auth.net.a;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RatioFrameLayout.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010!\u001a\u00020 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0015\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000eR\u0017\u0010\u0018\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u000eR\"\u0010\u001c\u001a\u00020\u00198\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006&"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aicomposition/cropselector/RatioFrameLayout;", "Landroid/widget/FrameLayout;", "", a.b, Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getAspectRatio", "()F", "setAspectRatio", "(F)V", "aspectRatio", "", "b", "I", "getMaxWidth", "()I", MasterWatermarkJsonReader.ElementContentChild.TEXTVIEW_MAX_WIDTH, "c", "getMinWidth", "minWidth", "d", "getMaxHeight", "maxHeight", "e", "getMinHeight", "minHeight", "", "f", "Z", "isLandScape", "()Z", "setLandScape", "(Z)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class RatioFrameLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public float f14710a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public boolean f;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RatioFrameLayout(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final float getAspectRatio() {
        return this.f14710a;
    }

    public final int getMaxHeight() {
        return this.d;
    }

    public final int getMaxWidth() {
        return this.b;
    }

    public final int getMinHeight() {
        return this.e;
    }

    public final int getMinWidth() {
        return this.c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f) {
            int size = (int) (((float) View.MeasureSpec.getSize(i)) / this.f14710a);
            int i3 = this.d;
            if (size > i3 || size < (i3 = this.e)) {
                size = i3;
            }
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
            return;
        }
        int size2 = (int) (((float) View.MeasureSpec.getSize(i2)) * this.f14710a);
        int i4 = this.b;
        if (size2 > i4 || size2 < (i4 = this.c)) {
            size2 = i4;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, 1073741824), i2);
    }

    public final void setAspectRatio(float f) {
        this.f14710a = f;
    }

    public final void setLandScape(boolean z) {
        this.f = z;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14710a = 1.0f;
        this.b = context.getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_composition_thumbnail_container_max_width);
        this.c = context.getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_composition_thumbnail_container_min_width);
        this.d = context.getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_composition_thumbnail_container_max_height);
        this.e = context.getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_composition_thumbnail_container_min_height);
    }
}
