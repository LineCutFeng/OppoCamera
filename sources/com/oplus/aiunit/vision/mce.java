package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import com.oplus.andes.photos.kit.search.data.a;
import com.oplus.andes.photos.kit.search.data.b;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import okhttp3.Request;

/* compiled from: OnlyMMResultCompositeStrategy.kt */
@SourceDebugExtension({"SMAP\nOnlyMMResultCompositeStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnlyMMResultCompositeStrategy.kt\ncom/oplus/andes/photos/kit/search/strategy/OnlyMMResultCompositeStrategy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,33:1\n766#2:34\n857#2,2:35\n1855#2,2:37\n*S KotlinDebug\n*F\n+ 1 OnlyMMResultCompositeStrategy.kt\ncom/oplus/andes/photos/kit/search/strategy/OnlyMMResultCompositeStrategy\n*L\n24#1:34\n24#1:35,2\n25#1:37,2\n*E\n"})
/* loaded from: classes7.dex */
public final class mce implements lo4 {
    public static final void b(Matrix matrix, int i, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        float f;
        Intrinsics.checkNotNullParameter(matrix, "<this>");
        if (i5 % 180 != 0) {
            i6 = i;
            i7 = i2;
        } else {
            i7 = i;
            i6 = i2;
        }
        if (i7 * i4 > i3 * i6) {
            f = ((float) i4) / RangesKt.coerceAtLeast((float) i6, 1.0f);
        } else {
            f = ((float) i3) / RangesKt.coerceAtLeast((float) i7, 1.0f);
        }
        matrix.setTranslate(((float) (i3 - i)) / 2.0f, ((float) (i4 - i2)) / 2.0f);
        float f2 = ((float) i) / 2.0f;
        float f3 = ((float) i2) / 2.0f;
        matrix.preScale(f, f, f2, f3);
        matrix.preRotate((float) i5, f2, f3);
    }

    public static Annotation c(Request request, Class cls) {
        Method method;
        if (request == null || (method = ((g9b) request.tag(g9b.class)).f4478a) == null) {
            return null;
        }
        Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
        for (Annotation annotation : declaredAnnotations) {
            if (annotation.annotationType().equals(cls)) {
                return annotation;
            }
        }
        return null;
    }

    public static final void d(Matrix matrix, com.oplus.gallery.foundation.opengl.transform.Matrix matrix2) {
        Intrinsics.checkNotNullParameter(matrix, "<this>");
        if (matrix2 == null) {
            kg8.K("MultiFunctionSpan", "transformMatrix, null matrix error! srcMatrix null", null);
            return;
        }
        Pose pose = new Pose();
        pose.apply(matrix2);
        matrix.setScale(pose.getScale(), pose.getScale(), 0.0f, 0.0f);
        matrix.postRotate(pose.getRotate());
        matrix.postTranslate(pose.getX(), pose.getY());
    }

    @Override // com.oplus.aiunit.vision.lo4
    public a a(String str, gbi gbi) {
        Intrinsics.checkNotNullParameter(gbi, "response");
        a aVar = new a();
        b bVar = new b(str);
        Iterator it = gbi.f4511a.iterator();
        while (it.hasNext()) {
            ArrayList arrayList = ((add) it.next()).f1877a;
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (!((ev1) next).d.isEmpty()) {
                    arrayList2.add(next);
                }
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                bVar.f((ev1) it3.next());
            }
        }
        bVar.l.clear();
        aVar.b(bVar);
        yzb.a("AllResultSearchCompositeStrategy", "[composite] andesSingleQueryResult: " + bVar);
        return aVar;
    }
}
