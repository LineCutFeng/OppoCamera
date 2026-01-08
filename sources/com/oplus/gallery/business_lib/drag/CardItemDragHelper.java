package com.oplus.gallery.business_lib.drag;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import com.coui.appcompat.roundRect.COUIRoundRectUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CardItemDragHelper.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/business_lib/drag/CardItemDragHelper;", "Lcom/oplus/gallery/business_lib/drag/ItemDragHelper;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class CardItemDragHelper extends ItemDragHelper {
    public final int D;
    public final Paint E = new Paint(1);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CardItemDragHelper(int i, DraggableListAdapter draggableListAdapter) {
        super(draggableListAdapter);
        Intrinsics.checkNotNullParameter(draggableListAdapter, "draggable");
        this.D = i;
    }

    @Override // com.oplus.gallery.business_lib.drag.ItemDragHelper
    public final Bitmap b(int i, int i2, View view) {
        Intrinsics.checkNotNullParameter(view, "draggingView");
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        view.draw(new Canvas(createBitmap));
        Bitmap createBitmap2 = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap2, "createBitmap(...)");
        Canvas canvas = new Canvas(createBitmap2);
        Path path = COUIRoundRectUtil.getInstance().getPath(new RectF(0.0f, 0.0f, (float) i, (float) i2), (float) this.D);
        Paint paint = this.E;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        canvas.drawPath(path, paint);
        createBitmap.recycle();
        return createBitmap2;
    }
}
