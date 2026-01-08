package com.oplus.gallery.photoeditor.editingvvm.aibesttake.processing;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeMaskView.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u001b\u0010\u000e\u001a\u00020\t8BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aibesttake/processing/AIBestTakeMaskView;", "Landroid/view/View;", "Landroid/graphics/RectF;", "rect", "", "setHollowRect", "", "enable", "setHollowEnable", "", "e", "Lkotlin/Lazy;", "getBackgroundColor", "()I", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class AIBestTakeMaskView extends View {
    public static final PorterDuffXfermode f = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);

    /* renamed from: a  reason: collision with root package name */
    public final Paint f14707a;
    public final RectF b;
    public final RectF c;
    public boolean d;
    public final Lazy e;

    /* compiled from: AIBestTakeMaskView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getResources().getColor(R$color.picture3d_editor_background_editable, null));
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIBestTakeMaskView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int getBackgroundColor() {
        return ((Number) this.e.getValue()).intValue();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        RectF rectF = this.b;
        Paint paint = this.f14707a;
        int saveLayer = canvas.saveLayer(rectF, paint);
        canvas.drawColor(getBackgroundColor());
        if (this.d) {
            paint.setXfermode(f);
            canvas.drawRect(this.c, paint);
            paint.setXfermode(null);
            canvas.restoreToCount(saveLayer);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b.set(0.0f, 0.0f, (float) getMeasuredWidth(), (float) getMeasuredHeight());
        RectF rectF = this.c;
        if (rectF.isEmpty()) {
            rectF.set(0.0f, 0.0f, (float) getMeasuredWidth(), (float) getMeasuredHeight());
        }
    }

    public final void setHollowEnable(boolean z) {
        this.d = z;
        invalidate();
    }

    public final void setHollowRect(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "rect");
        this.c.set(rectF);
        invalidate();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIBestTakeMaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ AIBestTakeMaskView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIBestTakeMaskView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14707a = new Paint(5);
        this.b = new RectF();
        this.c = new RectF();
        this.d = true;
        this.e = LazyKt.lazy(new a(context));
    }
}
