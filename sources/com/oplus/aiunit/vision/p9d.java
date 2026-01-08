package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.foundation.ui.R$dimen;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MoveToDrawable.kt */
@SourceDebugExtension({"SMAP\nMoveToDrawable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoveToDrawable.kt\ncom/oplus/gallery/albumsetpage/selection/albums/drawble/MoveToDrawable\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n*L\n1#1,95:1\n1603#2,9:96\n1855#2:105\n1856#2:107\n1612#2:108\n1#3:106\n28#4:109\n*S KotlinDebug\n*F\n+ 1 MoveToDrawable.kt\ncom/oplus/gallery/albumsetpage/selection/albums/drawble/MoveToDrawable\n*L\n44#1:96,9\n44#1:105\n44#1:107\n44#1:108\n44#1:106\n71#1:109\n*E\n"})
/* loaded from: classes8.dex */
public final class p9d extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8398a;
    public final Lazy b = LazyKt.lazy(new o9d(this));
    public final Lazy c = LazyKt.lazy(new n9d(this));
    public final ArrayList d;

    public p9d(Context context, ArrayList arrayList) {
        h6j h6j;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "bitmaps");
        this.f8398a = context;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Bitmap bitmap = (Bitmap) it.next();
            if (bitmap == null || bitmap.isRecycled()) {
                kg8.o("MoveToDrawable", "toRoundDrawable bitmap.isRecycled", null);
                h6j = null;
            } else {
                Context context2 = this.f8398a;
                Resources resources = context2.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                h6j = e93.e(new BitmapDrawable(resources, bitmap), null, 0.0f, ((Number) this.b.getValue()).floatValue(), context2.getResources().getDimension(R$dimen.common_round_drawable_frame_stroke_width), context2.getColor(R$color.common_round_drawable_frame_stroke_color), null, 35);
            }
            if (h6j != null) {
                arrayList2.add(h6j);
            }
        }
        this.d = arrayList2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int width = new Rect(getBounds()).width();
        ArrayList arrayList = this.d;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            float f = ((float) (width * size)) * 0.1f;
            int i = width - ((int) f);
            canvas.save();
            canvas.translate(f / ((float) 2), (((Number) this.c.getValue()).floatValue() * ((float) size)) + f);
            Drawable drawable = (Drawable) arrayList.get(size);
            drawable.setBounds(0, 0, i, i);
            drawable.setAlpha(EventType.SCENE_MODE_BT_DEVICE);
            drawable.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
