package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicColor;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.Hct;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class vy5 implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11471a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vy5(Object obj, int i) {
        this.f11471a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        boolean z;
        int i = this.f11471a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return DynamicColor.lambda$fromArgb$1((Hct) obj2, (DynamicScheme) obj);
            default:
                fp7 fp7 = (fp7) obj2;
                List list = (List) obj;
                Object obj3 = fp7.u;
                fp7.getClass();
                if (list == null || list.isEmpty()) {
                    z = false;
                } else {
                    kg8.e("GalleryScan.FaceScanner", "loopScanNew", null);
                    long currentTimeMillis = System.currentTimeMillis();
                    ArrayList arrayList = new ArrayList();
                    list.forEach(new Consumer(arrayList) { // from class: com.oplus.aiunit.vision.ep7
                        public final /* synthetic */ List b;

                        {
                            this.b = r2;
                        }

                        @Override // java.util.function.Consumer
                        public final void accept(Object obj4) {
                            fp7.a(fp7.this, this.b, (qlc) obj4);
                        }
                    });
                    fp7.j(arrayList);
                    wy5.a(currentTimeMillis, new StringBuilder("loopScanNew, time: "), "ms", "GalleryScan.FaceScanner", null);
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
