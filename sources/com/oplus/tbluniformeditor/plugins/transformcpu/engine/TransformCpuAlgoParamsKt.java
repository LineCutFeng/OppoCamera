package com.oplus.tbluniformeditor.plugins.transformcpu.engine;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TransformCpuAlgoParams.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"mapTransformSource", "", "Lcom/oplus/tbluniformeditor/plugins/transformcpu/engine/TransformSource;", "Lcom/oplus/tbluniformeditor/plugins/transformcpu/engine/TransformCpuAlgoParams;", "libtransformcpuplugin_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransformCpuAlgoParams.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformCpuAlgoParams.kt\ncom/oplus/tbluniformeditor/plugins/transformcpu/engine/TransformCpuAlgoParamsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Matrix.kt\nandroidx/core/graphics/MatrixKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1549#2:59\n1620#2,2:60\n1622#2:64\n32#3:62\n1#4:63\n*S KotlinDebug\n*F\n+ 1 TransformCpuAlgoParams.kt\ncom/oplus/tbluniformeditor/plugins/transformcpu/engine/TransformCpuAlgoParamsKt\n*L\n48#1:59\n48#1:60,2\n48#1:64\n54#1:62\n54#1:63\n*E\n"})
/* loaded from: classes4.dex */
public final class TransformCpuAlgoParamsKt {
    public static final List<TransformSource> mapTransformSource(TransformCpuAlgoParams transformCpuAlgoParams) {
        Intrinsics.checkNotNullParameter(transformCpuAlgoParams, "<this>");
        List<Bitmap> inputImages = transformCpuAlgoParams.getInputImages();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(inputImages, 10));
        for (Bitmap bitmap : inputImages) {
            float min = Math.min(((float) transformCpuAlgoParams.getImageRect().width()) / ((float) bitmap.getWidth()), ((float) transformCpuAlgoParams.getImageRect().height()) / ((float) bitmap.getHeight()));
            Matrix matrix = new Matrix();
            matrix.setValues(transformCpuAlgoParams.getTransform());
            matrix.preScale(min, min);
            float[] fArr = new float[9];
            matrix.getValues(fArr);
            arrayList.add(new TransformSource(bitmap, transformCpuAlgoParams.getClipRect(), fArr, transformCpuAlgoParams.getImageRect()));
        }
        return CollectionsKt.toList(arrayList);
    }
}
