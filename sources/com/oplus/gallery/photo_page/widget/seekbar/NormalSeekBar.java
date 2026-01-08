package com.oplus.gallery.photo_page.widget.seekbar;

import android.content.Context;
import android.util.AttributeSet;
import com.coui.appcompat.seekbar.COUIIntentSeekBar;
import com.coui.appcompat.seekbar.COUISeekBarDeprecate;
import com.oplus.gallery.photo_page.widget.seekbar.a;
import com.support.seekbar.R$attr;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NormalSeekBar.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\tB'\b\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H\u0016R$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/oplus/gallery/photo_page/widget/seekbar/NormalSeekBar;", "Lcom/coui/appcompat/seekbar/COUIIntentSeekBar;", "Lcom/oplus/gallery/photo_page/widget/seekbar/a;", "", "getMin", "value", "", "setMin", "Lcom/oplus/gallery/photo_page/widget/seekbar/a$a;", com.baidu.mapauto.auth.net.a.b, "Lcom/oplus/gallery/photo_page/widget/seekbar/a$a;", "getOnSeekBarChangeListener", "()Lcom/oplus/gallery/photo_page/widget/seekbar/a$a;", "setOnSeekBarChangeListener", "(Lcom/oplus/gallery/photo_page/widget/seekbar/a$a;)V", "onSeekBarChangeListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class NormalSeekBar extends COUIIntentSeekBar implements a {

    /* renamed from: a  reason: collision with root package name */
    public a.AbstractC0903a f14665a;

    /* compiled from: NormalSeekBar.kt */
    /* loaded from: classes8.dex */
    public final class a implements COUISeekBarDeprecate.OnSeekBarChangeListener {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBarDeprecate.OnSeekBarChangeListener
        public final void onProgressChanged(COUISeekBarDeprecate cOUISeekBarDeprecate, int i, boolean z) {
            NormalSeekBar normalSeekBar = NormalSeekBar.this;
            a.AbstractC0903a onSeekBarChangeListener = normalSeekBar.getOnSeekBarChangeListener();
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.a(normalSeekBar, i, z);
            }
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBarDeprecate.OnSeekBarChangeListener
        public final void onStartTrackingTouch(COUISeekBarDeprecate cOUISeekBarDeprecate) {
            NormalSeekBar normalSeekBar = NormalSeekBar.this;
            a.AbstractC0903a onSeekBarChangeListener = normalSeekBar.getOnSeekBarChangeListener();
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.b(normalSeekBar);
            }
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBarDeprecate.OnSeekBarChangeListener
        public final void onStopTrackingTouch(COUISeekBarDeprecate cOUISeekBarDeprecate) {
            NormalSeekBar normalSeekBar = NormalSeekBar.this;
            a.AbstractC0903a onSeekBarChangeListener = normalSeekBar.getOnSeekBarChangeListener();
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.c(normalSeekBar);
            }
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NormalSeekBar(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBarDeprecate, android.widget.ProgressBar
    public int getMin() {
        return 0;
    }

    public a.AbstractC0903a getOnSeekBarChangeListener() {
        return this.f14665a;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBarDeprecate, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (Math.abs(i3 - i) >= 10) {
            super.onSizeChanged(i, i2, i3, i4);
        }
    }

    @Override // com.oplus.gallery.photo_page.widget.seekbar.a
    public void setOnSeekBarChangeListener(a.AbstractC0903a aVar) {
        this.f14665a = aVar;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBarDeprecate, android.widget.ProgressBar
    public final void setProgress(int i, boolean z) {
        super.setProgress(i, false, z);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NormalSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ NormalSeekBar(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, (i & 4) != 0 ? R$attr.couiSeekBarStyle : 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NormalSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        super.setOnSeekBarChangeListener(new a());
        setImportantForAccessibility(2);
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBarDeprecate, android.widget.AbsSeekBar, android.widget.ProgressBar
    public void setMin(int i) {
    }
}
