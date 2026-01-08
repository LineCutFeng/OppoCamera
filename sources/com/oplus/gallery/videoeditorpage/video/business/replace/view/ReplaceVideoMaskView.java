package com.oplus.gallery.videoeditorpage.video.business.replace.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ReplaceVideoMaskView.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/replace/view/ReplaceVideoMaskView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nReplaceVideoMaskView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReplaceVideoMaskView.kt\ncom/oplus/gallery/videoeditorpage/video/business/replace/view/ReplaceVideoMaskView\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,79:1\n470#2:80\n*S KotlinDebug\n*F\n+ 1 ReplaceVideoMaskView.kt\ncom/oplus/gallery/videoeditorpage/video/business/replace/view/ReplaceVideoMaskView\n*L\n77#1:80\n*E\n"})
/* loaded from: classes11.dex */
public final class ReplaceVideoMaskView extends View {
    public static final int d = Color.parseColor("#66000000");

    /* renamed from: a  reason: collision with root package name */
    public final Paint f15785a;
    public float b;
    public float c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ReplaceVideoMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setColor(d);
        this.f15785a = paint;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = this.b;
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        Paint paint = this.f15785a;
        if (i > 0) {
            canvas.drawRect(0.0f, 0.0f, f, (float) getHeight(), paint);
        }
        if (this.c > 0.0f) {
            canvas.drawRect(((float) getWidth()) - this.c, 0.0f, (float) getWidth(), (float) getHeight(), paint);
        }
    }
}
