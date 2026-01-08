package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.Size;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.apache.commons.io.function.IOFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class v5d implements IOFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f11106a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v5d(Object obj, Object obj2) {
        this.f11106a = obj;
        this.b = obj2;
    }

    public final void a(List list, List list2) {
        Set set;
        Set set2;
        MosaicStatus.SensitiveDetection sensitiveDetection;
        Size size = (Size) this.f11106a;
        w5d w5d = (w5d) this.b;
        Intrinsics.checkNotNullParameter(size, "$previewSize");
        Intrinsics.checkNotNullParameter(w5d, "this$0");
        if (list != null) {
            w5d.getClass();
            set = w5d.b(size, list);
        } else {
            set = SetsKt.emptySet();
        }
        if (list2 != null) {
            w5d.getClass();
            set2 = w5d.b(size, list2);
        } else {
            set2 = SetsKt.emptySet();
        }
        Set plus = SetsKt.plus(set, (Iterable) set2);
        if (plus.isEmpty()) {
            sensitiveDetection = MosaicStatus.SensitiveDetection.h.f14837a;
        } else {
            float width = (float) size.getWidth();
            float height = (float) size.getHeight();
            float coerceAtMost = RangesKt.coerceAtMost(((float) VideoUtils.VIDEO_RESOLUTION_1080) / Math.max(width, height), 1.0f);
            RectF rectF = new RectF(0.0f, 0.0f, width * coerceAtMost, height * coerceAtMost);
            w5d.getClass();
            int width2 = (int) rectF.width();
            int height2 = (int) rectF.height();
            Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint(1);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(w5d.f11565a.getColor(R$color.picture3d_mosaic_auto_mosaic_highlight_color));
            Path path = new Path();
            Iterator it = plus.iterator();
            while (it.hasNext()) {
                MosaicStatus.b bVar = (MosaicStatus.b) it.next();
                float[] fArr = bVar.b;
                if (fArr.length < 8) {
                    kg8.s("MosaicSensitiveDetector", 3, null, new a6d(bVar), 4);
                } else {
                    int i = 0;
                    for (int length = fArr.length / 2; i < length; length = length) {
                        float f = rectF.left;
                        int i2 = i * 2;
                        float[] fArr2 = bVar.b;
                        float f2 = (fArr2[i2 + 0] * ((float) width2)) + f;
                        float f3 = (fArr2[i2 + 1] * ((float) height2)) + rectF.top;
                        if (i == 0) {
                            path.moveTo(f2, f3);
                        } else {
                            path.lineTo(f2, f3);
                        }
                        i++;
                        it = it;
                    }
                }
            }
            path.close();
            canvas.drawPath(path, paint);
            canvas.setBitmap(null);
            sensitiveDetection = new MosaicStatus.SensitiveDetection.i(createBitmap, set, set2);
        }
        w5d.e(sensitiveDetection);
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        return ((IOFunction) this.f11106a).lambda$compose$5((Function) this.b, obj);
    }
}
