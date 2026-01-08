package com.oplus.gallery.photo_page.ui.section.intelliRecommend;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.oplus.aiunit.vision.bf8;
import com.oplus.aiunit.vision.t9c;
import com.oplus.aiunit.vision.vl3;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AutoEndMarqueeTextView.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/intelliRecommend/AutoEndMarqueeTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class AutoEndMarqueeTextView extends AppCompatTextView {
    public static final /* synthetic */ int f = 0;

    /* renamed from: a  reason: collision with root package name */
    public t9c f14382a;
    public int b;
    public int c;
    public final bf8 d;
    public final vl3 e;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AutoEndMarqueeTextView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final float a() {
        float f2;
        float f3 = (((float) 30) * getContext().getResources().getDisplayMetrics().density) / 1000.0f;
        int width = (getWidth() - getCompoundPaddingLeft()) - getCompoundPaddingRight();
        Layout layout = getLayout();
        if (layout != null) {
            f2 = layout.getLineWidth(0);
        } else {
            f2 = 0.0f;
        }
        float f4 = (float) width;
        return (((f2 - f4) + (f4 / 3.0f)) + f4) / f3;
    }

    @SuppressLint({"ImplicitSamInstance"})
    public final void b(int i, t9c t9c) {
        this.c = i;
        this.f14382a = t9c;
        this.b = 0;
        setEllipsize(TextUtils.TruncateAt.MARQUEE);
        setMarqueeRepeatLimit(i);
        setSingleLine(true);
        setSelected(true);
        bf8 bf8 = this.d;
        removeCallbacks(bf8);
        post(bf8);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.d);
        removeCallbacks(this.e);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AutoEndMarqueeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ AutoEndMarqueeTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AutoEndMarqueeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new bf8(this, 5);
        this.e = new vl3(this, 4);
    }
}
