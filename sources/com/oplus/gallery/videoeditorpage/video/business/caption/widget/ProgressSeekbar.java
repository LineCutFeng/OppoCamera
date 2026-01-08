package com.oplus.gallery.videoeditorpage.video.business.caption.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.aiunit.vision.yfj;
import com.oplus.gallery.foundation.ui.widget.GallerySeekbar;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$styleable;
import com.oplus.gallery.videoeditorpage.common.ui.SuitableSizeG2TextView;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProgressSeekbar.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\fB'\b\u0007\u0012\u0006\u0010#\u001a\u00020\"\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$\u0012\b\b\u0002\u0010&\u001a\u00020\u0007¢\u0006\u0004\b'\u0010(J\u0010\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007RB\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\n8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R.\u0010\u001a\u001a\u0004\u0018\u00010\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\u00138\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010!\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006)"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/widget/ProgressSeekbar;", "Landroid/widget/LinearLayout;", "Lcom/coui/appcompat/seekbar/COUISeekBar$OnSeekBarChangeListener;", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/widget/ProgressSeekbar$a;", "seekbarListener", "", "setOnCaptionSeekBarChangeListener", "", "progress", "setProgress", "Lkotlin/Pair;", "value", com.baidu.mapauto.auth.net.a.b, "Lkotlin/Pair;", "getProgressValueRange", "()Lkotlin/Pair;", "setProgressValueRange", "(Lkotlin/Pair;)V", "progressValueRange", "", "g", "Ljava/lang/String;", "getProgressName", "()Ljava/lang/String;", "setProgressName", "(Ljava/lang/String;)V", "progressName", "h", "I", "getProgressId", "()I", "setProgressId", "(I)V", "progressId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class ProgressSeekbar extends LinearLayout implements COUISeekBar.OnSeekBarChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public Pair<Integer, Integer> f15728a;
    public final GallerySeekbar b;
    public final SuitableSizeG2TextView c;
    public final SuitableSizeG2TextView d;
    public int e;
    public boolean f;
    public String g;
    public int h;
    public boolean i;
    public a j;

    /* compiled from: ProgressSeekbar.kt */
    /* loaded from: classes11.dex */
    public interface a {
        void b(ProgressSeekbar progressSeekbar, float f, boolean z);

        void c(ProgressSeekbar progressSeekbar);

        void d(ProgressSeekbar progressSeekbar);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProgressSeekbar(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(int i) {
        boolean z;
        a aVar;
        if (i > this.e) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        this.e = i;
        this.d.setText(String.valueOf(i));
        if (!this.i && (aVar = this.j) != null) {
            aVar.b(this, (float) i, this.f);
        }
    }

    public final int getProgressId() {
        return this.h;
    }

    public final String getProgressName() {
        return this.g;
    }

    public final Pair<Integer, Integer> getProgressValueRange() {
        return this.f15728a;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
        Intrinsics.checkNotNullParameter(cOUISeekBar, "seekBar");
        a(i);
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
        Intrinsics.checkNotNullParameter(cOUISeekBar, "seekBar");
        this.i = false;
        a aVar = this.j;
        if (aVar != null) {
            aVar.c(this);
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
        Intrinsics.checkNotNullParameter(cOUISeekBar, "seekBar");
        a aVar = this.j;
        if (aVar != null) {
            aVar.d(this);
        }
    }

    public final void setOnCaptionSeekBarChangeListener(a aVar) {
        this.j = aVar;
    }

    public final void setProgress(int i) {
        this.i = true;
        this.b.setCurrentValue(i);
        a(i);
    }

    public final void setProgressId(int i) {
        this.h = i;
    }

    public final void setProgressName(String str) {
        if (!Intrinsics.areEqual(this.g, str)) {
            this.g = str;
            this.c.setText(str);
        }
    }

    public final void setProgressValueRange(Pair<Integer, Integer> pair) {
        Intrinsics.checkNotNullParameter(pair, "value");
        this.f15728a = pair;
        int intValue = pair.getFirst().intValue();
        GallerySeekbar gallerySeekbar = this.b;
        gallerySeekbar.setMinData(intValue);
        gallerySeekbar.setMaxData(pair.getSecond().intValue());
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProgressSeekbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ProgressSeekbar(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProgressSeekbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f15728a = new Pair<>(0, 100);
        this.g = "";
        this.i = true;
        View inflate = LayoutInflater.from(context).inflate(R$layout.videoeditor_caption_seekbar_item, (ViewGroup) this, true);
        if (!yfj.v(context)) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.videoeditor_caption_seekbar_padding_horizontal);
            inflate.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
        }
        View findViewById = findViewById(R$id.caption_seekbar_progress);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        GallerySeekbar gallerySeekbar = (GallerySeekbar) findViewById;
        this.b = gallerySeekbar;
        View findViewById2 = findViewById(R$id.caption_seekbar_name);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        SuitableSizeG2TextView suitableSizeG2TextView = (SuitableSizeG2TextView) findViewById2;
        this.c = suitableSizeG2TextView;
        View findViewById3 = findViewById(R$id.caption_seekbar_value);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        SuitableSizeG2TextView suitableSizeG2TextView2 = (SuitableSizeG2TextView) findViewById3;
        this.d = suitableSizeG2TextView2;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.VideoEditorProgressSeekBar);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        suitableSizeG2TextView.setText(obtainStyledAttributes.getString(R$styleable.VideoEditorProgressSeekBar_videoeditor_progress_seekbar_name));
        int integer = obtainStyledAttributes.getInteger(R$styleable.VideoEditorProgressSeekBar_videoeditor_progress_seekbar_progress, 0);
        gallerySeekbar.setCurrentValue(integer);
        suitableSizeG2TextView2.setText(String.valueOf(integer));
        gallerySeekbar.setMinData(this.f15728a.getFirst().intValue());
        gallerySeekbar.setMaxData(this.f15728a.getSecond().intValue());
        gallerySeekbar.setOnExtendSeekBarChangeListener(this);
        obtainStyledAttributes.recycle();
    }
}
