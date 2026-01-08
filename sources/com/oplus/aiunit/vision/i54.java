package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EntityConfigScope.kt */
/* loaded from: classes8.dex */
public final class i54 implements va7 {

    /* renamed from: a  reason: collision with root package name */
    public final vy9 f5353a;
    public final x44 b;
    public final y44 c;
    public final String d;

    public i54(vy9 vy9, x44 x44, y44 y44) {
        Intrinsics.checkNotNullParameter(vy9, "hierarchy");
        Intrinsics.checkNotNullParameter(x44, Downloads.Impl.COLUMN_APP_DATA);
        Intrinsics.checkNotNullParameter(y44, "config");
        this.f5353a = vy9;
        this.b = x44;
        this.c = y44;
        this.d = y44.f12396a;
    }

    @Override // com.oplus.aiunit.vision.va7
    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        if (!Intrinsics.areEqual(this.c.b, str)) {
            vy9 vy9 = this.f5353a;
            x44 x44 = this.b;
            vy9.getClass();
            Intrinsics.checkNotNullParameter(x44, Downloads.Impl.COLUMN_APP_DATA);
            Intrinsics.checkNotNullParameter(str, "newParent");
            synchronized (vy9.c) {
                x44 x442 = (x44) vy9.c.get(x44.b.b);
                if (x442 != null) {
                    x442.b.c.remove(x44.b.f12396a);
                }
                x44 x443 = (x44) vy9.c.get(str);
                if (x443 != null) {
                    x443.b.c.add(x44.b.f12396a);
                }
                y44 y44 = x44.b;
                y44.getClass();
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                y44.b = str;
                Unit unit = Unit.INSTANCE;
            }
            vy9.f11474a.b.c.a(new cz9(x44));
        }
    }

    @Override // com.oplus.aiunit.vision.va7
    public final <T> void b(nn4<T> nn4) {
        Intrinsics.checkNotNullParameter(nn4, "component");
        vy9 vy9 = this.f5353a;
        x44 x44 = this.b;
        vy9.getClass();
        Intrinsics.checkNotNullParameter(x44, Downloads.Impl.COLUMN_APP_DATA);
        Intrinsics.checkNotNullParameter(nn4, "component");
        synchronized (vy9.d) {
            wy9 wy9 = new wy9(vy9, x44);
            nn4.getClass();
            Intrinsics.checkNotNullParameter(wy9, "<set-?>");
            nn4.f7662a = wy9;
            x44.b.d.put(nn4.a(), nn4);
            LinkedHashMap linkedHashMap = vy9.d;
            co4<T> a2 = nn4.a();
            Object obj = linkedHashMap.get(a2);
            if (obj == null) {
                obj = new LinkedHashSet();
                linkedHashMap.put(a2, obj);
            }
            ((Set) obj).add(nn4);
        }
        vy9.b.b.f11551a.a(new yy9(x44, nn4.a()));
    }

    @Override // com.oplus.aiunit.vision.va7
    public final <T> void c(nn4<T> nn4) {
        Intrinsics.checkNotNullParameter(nn4, "component");
        this.f5353a.d(this.b, nn4);
    }

    @Override // com.oplus.aiunit.vision.qb7
    public final ra7 d(y06 y06, String str, Function2<? super va7, ? super ra7, Unit> function2) {
        Intrinsics.checkNotNullParameter(y06, "<this>");
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(function2, "configScope");
        return y06.a().d(str, this.d, function2);
    }
}
