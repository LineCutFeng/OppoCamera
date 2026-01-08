package com.oplusos.vfxsdk.doodleengine.toolkit.penviews;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.VectorDrawable;
import android.util.AttributeSet;
import com.oplus.aiunit.vision.ijm;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import com.oplusos.vfxsdk.doodleengine.Paint;
import com.oplusos.vfxsdk.doodleengine.R$drawable;
import com.oplusos.vfxsdk.doodleengine.R$id;
import com.oplusos.vfxsdk.doodleengine.R$string;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GeometryView.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/toolkit/penviews/GeometryView;", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/penviews/AbsPenView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "paint_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class GeometryView extends AbsPenView {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GeometryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setContentDescription(context.getString(R$string.de_toolkit_geometry));
    }

    @Override // com.oplusos.vfxsdk.doodleengine.toolkit.penviews.AbsPenView
    public final boolean a() {
        return true;
    }

    @Override // com.oplusos.vfxsdk.doodleengine.toolkit.penviews.AbsPenView
    public final void b(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, MasterWatermarkJsonReader.ElementChild.PAINT);
        super.b(paint);
        if (paint.getMType() != Paint.Type.GEOMETRY) {
            throw new IllegalArgumentException("Error paint type attach to this pen view: " + paint.getMType() + ", " + paint.getClass());
        }
    }

    @Override // com.oplusos.vfxsdk.doodleengine.toolkit.penviews.AbsPenView
    public final void c(boolean z) {
        if (z) {
            setImageResource(R$drawable.de_toolkit_ic_geometry_pen_m_v);
        } else if (getDirection() == 1) {
            setImageResource(R$drawable.de_toolkit_ic_geometry_pen_v);
        } else {
            setImageResource(R$drawable.de_toolkit_ic_geometry_pen_h);
        }
    }

    @Override // com.oplusos.vfxsdk.doodleengine.toolkit.penviews.AbsPenView, android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Object obj;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Drawable drawable = getDrawable();
        if (drawable != null) {
            try {
                Result.Companion companion = Result.Companion;
                if (drawable instanceof LayerDrawable) {
                    Drawable findDrawableByLayerId = ((LayerDrawable) drawable).findDrawableByLayerId(R$id.pen_color);
                    Intrinsics.checkNotNull(findDrawableByLayerId, "null cannot be cast to non-null type android.graphics.drawable.VectorDrawable");
                    Paint paint$paint_release = getPaint$paint_release();
                    Intrinsics.checkNotNull(paint$paint_release);
                    ((VectorDrawable) findDrawableByLayerId).setTint(ijm.d(paint$paint_release));
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Result.m98boximpl(obj);
        }
        super.onDraw(canvas);
    }
}
