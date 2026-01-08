package com.oplus.gallery.foundation.ui.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.gallery.foundation.ui.R$color;
import com.oplus.tbluniformeditor.plugins.pool.meta.profile.PluginConfig;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: GallerySeekbar.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b \u0010!J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006J\u0010\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rR\"\u0010\u0016\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001a\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015¨\u0006\""}, d2 = {"Lcom/oplus/gallery/foundation/ui/widget/GallerySeekbar;", "Lcom/coui/appcompat/seekbar/COUISeekBar;", "", "selected", "", "setSelected", "", PluginConfig.XML_ATTR_MIN, "setMinData", PluginConfig.XML_ATTR_MAX, "setMaxData", "value", "setCurrentValue", "Lcom/coui/appcompat/seekbar/COUISeekBar$OnSeekBarChangeListener;", "listener", "setOnExtendSeekBarChangeListener", "c", "I", "getMinValue", "()I", "setMinValue", "(I)V", "minValue", "d", "getMaxValue", "setMaxValue", "maxValue", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class GallerySeekbar extends COUISeekBar {

    /* renamed from: a  reason: collision with root package name */
    public final ColorStateList f14036a;
    public final ColorStateList b;
    public int c;
    public int d;

    /* compiled from: GallerySeekbar.kt */
    /* loaded from: classes9.dex */
    public static final class a implements COUISeekBar.OnSeekBarChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Ref.IntRef f14037a;
        public final /* synthetic */ GallerySeekbar b;
        public final /* synthetic */ COUISeekBar.OnSeekBarChangeListener c;

        public a(Ref.IntRef intRef, GallerySeekbar gallerySeekbar, COUISeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
            this.f14037a = intRef;
            this.b = gallerySeekbar;
            this.c = onSeekBarChangeListener;
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
            Intrinsics.checkNotNullParameter(cOUISeekBar, "seekbar");
            Ref.IntRef intRef = this.f14037a;
            intRef.element = i;
            GallerySeekbar gallerySeekbar = this.b;
            if (gallerySeekbar.getMinValue() == (-gallerySeekbar.getMaxValue())) {
                intRef.element -= cOUISeekBar.getMax() / 2;
            }
            this.c.onProgressChanged(cOUISeekBar, intRef.element, z);
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
            Intrinsics.checkNotNullParameter(cOUISeekBar, "p0");
            this.c.onStartTrackingTouch(cOUISeekBar);
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
            Intrinsics.checkNotNullParameter(cOUISeekBar, "p0");
            this.c.onStopTrackingTouch(cOUISeekBar);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GallerySeekbar(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void c() {
        int i = this.c;
        if (i == (-this.d)) {
            setMin(0);
            setMax(this.d * 2);
            setStartFromMiddle(true);
            return;
        }
        setMin(i);
        setMax(this.d);
        setStartFromMiddle(false);
    }

    public final int getMaxValue() {
        return this.d;
    }

    public final int getMinValue() {
        return this.c;
    }

    public final void setCurrentValue(int i) {
        int i2 = this.c;
        int i3 = this.d;
        if (i2 == (-i3)) {
            i += i3;
        }
        setProgress(i);
    }

    public final void setMaxData(int i) {
        this.d = i;
        c();
    }

    public final void setMaxValue(int i) {
        this.d = i;
    }

    public final void setMinData(int i) {
        this.c = i;
        c();
    }

    public final void setMinValue(int i) {
        this.c = i;
    }

    public final void setOnExtendSeekBarChangeListener(COUISeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        if (onSeekBarChangeListener != null) {
            setOnSeekBarChangeListener(new a(new Ref.IntRef(), this, onSeekBarChangeListener));
        }
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        super.setSelected(z);
        ColorStateList colorStateList = this.f14036a;
        if (colorStateList != null) {
            setThumbColor(colorStateList);
        }
        ColorStateList colorStateList2 = this.b;
        if (colorStateList2 != null) {
            setProgressColor(colorStateList2);
        }
        invalidate();
        requestLayout();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GallerySeekbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ GallerySeekbar(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GallerySeekbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14036a = ContextCompat.getColorStateList(context, R$color.seekbar_thumb_color);
        this.b = ContextCompat.getColorStateList(context, R$color.seekbar_progress_color);
    }
}
