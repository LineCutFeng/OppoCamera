package com.oplus.aiunit.vision;

import android.os.UserManager;
import com.oplus.andes.photos.kit.search.data.a;
import com.oplus.andes.photos.kit.search.data.b;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* compiled from: OnlyLabelCompositeStrategy.kt */
@SourceDebugExtension({"SMAP\nOnlyLabelCompositeStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnlyLabelCompositeStrategy.kt\ncom/oplus/andes/photos/kit/search/strategy/OnlyLabelCompositeStrategy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,34:1\n766#2:35\n857#2,2:36\n1855#2,2:38\n*S KotlinDebug\n*F\n+ 1 OnlyLabelCompositeStrategy.kt\ncom/oplus/andes/photos/kit/search/strategy/OnlyLabelCompositeStrategy\n*L\n25#1:35\n25#1:36,2\n26#1:38,2\n*E\n"})
/* loaded from: classes7.dex */
public final class lce implements lo4 {

    /* renamed from: a  reason: collision with root package name */
    public static volatile UserManager f6708a;

    public static ot4 b(int i, int i2, int i3, int i4, int i5, int i6) {
        boolean z;
        ot4 ot4;
        if (i <= 0 || i2 <= 0 || i3 <= 0 || i4 <= 0 || i5 <= 0 || i6 <= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return new ot4(0, 0, 0);
        }
        int min = Math.min(i3, i5);
        int min2 = Math.min(i4, i6);
        float f = ((float) i) / ((float) i2);
        ot4 c = c(f, min, min2);
        int i7 = c.f8212a;
        int i8 = c.b;
        long j = ((long) i7) * ((long) i8);
        ot4 c2 = c(((float) 1) / f, min, min2);
        int i9 = c2.f8212a;
        int i10 = c2.b;
        long j2 = ((long) i9) * ((long) i10);
        if (j > j2) {
            return new ot4(i7, i8, 0);
        }
        if (j2 > j) {
            ot4 = new ot4(i9, i10, 90);
        } else if (i7 >= i8) {
            return new ot4(i7, i8, 0);
        } else {
            ot4 = new ot4(i9, i10, 90);
        }
        return ot4;
    }

    public static ot4 c(float f, int i, int i2) {
        int roundToInt = MathKt.roundToInt(((float) i) / f);
        int min = Math.min(i, MathKt.roundToInt(((float) i2) * f));
        int min2 = Math.min(i2, roundToInt);
        if (MathKt.roundToInt(f) * min == min2) {
            return new ot4(e(min), e(min2), 0);
        }
        int roundToInt2 = MathKt.roundToInt(((float) min) / f);
        if (roundToInt2 <= i2) {
            return new ot4(e(min), e(roundToInt2), 0);
        }
        return new ot4(e(MathKt.roundToInt(((float) min2) * f)), e(min2), 0);
    }

    public static final boolean d(int i, int i2) {
        if ((i2 & i) == i) {
            return true;
        }
        return false;
    }

    public static int e(int i) {
        if (i <= 1) {
            return 2;
        }
        if (i % 2 == 0) {
            return i;
        }
        return i - 1;
    }

    public static UserManager f() {
        if (f6708a == null) {
            synchronized (UserManager.class) {
                if (f6708a == null) {
                    f6708a = (UserManager) zt4.f13129a.getSystemService(UserManager.class);
                }
            }
        }
        return f6708a;
    }

    public static boolean g() {
        try {
            UserManager f = f();
            if (f != null) {
                return f.isSystemUser();
            }
            return true;
        } catch (Exception e) {
            kg8.o("UserManagerUtils", "isPrimaryUser, can not find class UserManager!", e);
            return true;
        }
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
        bVar.k.clear();
        aVar.b(bVar);
        yzb.a("AllResultSearchCompositeStrategy", "[composite] andesSingleQueryResult: " + bVar);
        return aVar;
    }
}
