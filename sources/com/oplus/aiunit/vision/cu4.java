package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.eng;
import com.oplus.aiunit.vision.hzg;
import com.oplus.aiunit.vision.lu4;
import com.oplus.aiunit.vision.lu4.b;
import com.oplus.aiunit.vision.r1m;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Contract.kt */
/* loaded from: classes8.dex */
public abstract class cu4<CS extends lu4.b> {

    /* renamed from: a  reason: collision with root package name */
    public final String f2990a;
    public lu4<CS> b;

    /* compiled from: Contract.kt */
    /* loaded from: classes8.dex */
    public static class a {
    }

    public cu4(String str) {
        Intrinsics.checkNotNullParameter(str, "id");
        this.f2990a = str;
    }

    public final <T> T a() {
        T t;
        lu4<CS> lu4 = this.b;
        if (lu4 != null) {
            t = (T) lu4.a(this.f2990a);
        } else {
            t = null;
        }
        if (t == null) {
            return null;
        }
        return t;
    }

    public abstract List<String> b();

    public r1m.d c() {
        return (r1m.d) a();
    }

    public abstract void d();

    public abstract void e(hzg.b bVar);

    public abstract void f();

    public abstract void g();

    public final void h(hzg.b bVar) {
        cu4<CS> cu4;
        Intrinsics.checkNotNullParameter(bVar, NotificationCompat.CATEGORY_EVENT);
        lu4<CS> lu4 = this.b;
        if (lu4 != null) {
            String str = this.f2990a;
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(bVar, NotificationCompat.CATEGORY_EVENT);
            Set<String> set = (Set) lu4.c.get(str);
            if (set != null) {
                for (String str2 : set) {
                    cu4<CS>[] cu4Arr = lu4.f6921a;
                    int length = cu4Arr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            cu4 = null;
                            break;
                        }
                        cu4 = cu4Arr[i];
                        if (Intrinsics.areEqual(cu4.f2990a, str2)) {
                            break;
                        }
                        i++;
                    }
                    if (cu4 != null) {
                        cu4.e(bVar);
                    }
                }
            }
        }
    }

    public final void i(a aVar, boolean z) {
        eng.a aVar2;
        r1m.d dVar;
        cu4<CS> cu4;
        hzg.a aVar3;
        Intrinsics.checkNotNullParameter(aVar, "state");
        lu4<CS> lu4 = this.b;
        if (lu4 != null) {
            String str = this.f2990a;
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(aVar, "newState");
            LinkedHashMap linkedHashMap = lu4.b;
            Object obj = linkedHashMap.get(str);
            if (obj instanceof eng.a) {
                aVar2 = (eng.a) obj;
            } else {
                aVar2 = null;
            }
            if (aVar2 != null) {
                eng.a.e.release(aVar2);
            }
            Object obj2 = linkedHashMap.get(str);
            if (obj2 instanceof r1m.d) {
                dVar = (r1m.d) obj2;
            } else {
                dVar = null;
            }
            if (dVar != null) {
                r1m.d.g.release(dVar);
                dVar.b = null;
            }
            linkedHashMap.put(str, aVar);
            hzg hzg = (hzg) lu4;
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(aVar, "newState");
            if (z && (aVar3 = (hzg.a) hzg.d) != null) {
                aVar3.f5289a = str;
            }
            Set<String> set = (Set) lu4.c.get(str);
            if (set != null) {
                for (String str2 : set) {
                    cu4<CS>[] cu4Arr = lu4.f6921a;
                    int length = cu4Arr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            cu4 = null;
                            break;
                        }
                        cu4 = cu4Arr[i];
                        if (Intrinsics.areEqual(cu4.f2990a, str2)) {
                            break;
                        }
                        i++;
                    }
                    if (cu4 != null) {
                        cu4.f();
                    }
                }
            }
        }
    }
}
