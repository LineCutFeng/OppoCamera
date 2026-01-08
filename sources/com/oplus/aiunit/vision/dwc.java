package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.iq4;
import com.oplus.backup.sdk.common.utils.Constants;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MemoryCacheInterceptor.kt */
/* loaded from: classes9.dex */
public final class dwc extends hl {
    @Override // com.oplus.aiunit.vision.dna
    public final void a(rq4 rq4, l7a l7a) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Intrinsics.checkNotNullParameter(l7a, "listener");
        hl hlVar = this.f5125a;
        if (hlVar != null) {
            hlVar.a(rq4, l7a);
        }
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Object b(Object obj, rq4 rq4) {
        Object obj2;
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        owc owc = owc.f8256a;
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Object m = owc.m(rq4);
        if (m != null) {
            return m;
        }
        hl hlVar = this.f5125a;
        if (hlVar != null) {
            obj2 = hlVar.b(obj, rq4);
        } else {
            obj2 = null;
        }
        if (obj2 == null) {
            return null;
        }
        owc.k(obj2, rq4);
        return obj2;
    }

    @Override // com.oplus.aiunit.vision.dna
    public final String c(rq4 rq4, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        owc owc = owc.f8256a;
        String c = owc.c(rq4, str);
        if (c != null) {
            return c;
        }
        hl hlVar = this.f5125a;
        if (hlVar != null) {
            str2 = hlVar.c(rq4, str);
        } else {
            str2 = null;
        }
        if (str2 == null) {
            return null;
        }
        owc.k(str2, rq4);
        return str2;
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Object d(rq4 rq4, iq4.a aVar, Object obj) {
        Object obj2;
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Intrinsics.checkNotNullParameter(aVar, Constants.MessagerConstants.ARGS_KEY);
        owc owc = owc.f8256a;
        Object d = owc.d(rq4, aVar, obj);
        if (d != null) {
            return d;
        }
        hl hlVar = this.f5125a;
        if (hlVar != null) {
            obj2 = hlVar.d(rq4, aVar, obj);
        } else {
            obj2 = null;
        }
        if (obj2 == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Intrinsics.checkNotNullParameter(aVar, Constants.MessagerConstants.ARGS_KEY);
        String l = owc.l(rq4, aVar);
        synchronized (owc) {
            owc.c.put(l, obj2);
            Unit unit = Unit.INSTANCE;
        }
        return obj2;
    }

    @Override // com.oplus.aiunit.vision.dna
    public final void e(Set<rq4> set) {
        Intrinsics.checkNotNullParameter(set, "configNodeSet");
        owc.f8256a.e(set);
        hl hlVar = this.f5125a;
        if (hlVar != null) {
            hlVar.e(set);
        }
    }

    @Override // com.oplus.aiunit.vision.dna
    public final boolean f(rq4 rq4) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        hl hlVar = this.f5125a;
        if (hlVar != null) {
            return hlVar.f(rq4);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Boolean g(rq4 rq4, boolean z) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        owc owc = owc.f8256a;
        Boolean g = owc.g(rq4, z);
        if (g != null) {
            g.booleanValue();
            return g;
        }
        hl hlVar = this.f5125a;
        if (hlVar != null) {
            bool = hlVar.g(rq4, z);
        } else {
            bool = null;
        }
        if (bool == null) {
            return null;
        }
        bool.booleanValue();
        owc.k(bool, rq4);
        return bool;
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Long h(rq4 rq4, long j) {
        Long l;
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        owc owc = owc.f8256a;
        Long h = owc.h(rq4, j);
        if (h != null) {
            h.longValue();
            return h;
        }
        hl hlVar = this.f5125a;
        if (hlVar != null) {
            l = hlVar.h(rq4, j);
        } else {
            l = null;
        }
        if (l == null) {
            return null;
        }
        l.longValue();
        owc.k(l, rq4);
        return l;
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Integer i(rq4 rq4, int i) {
        Integer num;
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        owc owc = owc.f8256a;
        Integer i2 = owc.i(rq4, i);
        if (i2 != null) {
            i2.intValue();
            return i2;
        }
        hl hlVar = this.f5125a;
        if (hlVar != null) {
            num = hlVar.i(rq4, i);
        } else {
            num = null;
        }
        if (num == null) {
            return null;
        }
        num.intValue();
        owc.k(num, rq4);
        return num;
    }

    @Override // com.oplus.aiunit.vision.dna
    public final void j(rq4 rq4, l7a l7a) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Intrinsics.checkNotNullParameter(l7a, "listener");
        hl hlVar = this.f5125a;
        if (hlVar != null) {
            hlVar.j(rq4, l7a);
        }
    }

    @Override // com.oplus.aiunit.vision.dna
    public final void k(Object obj, rq4 rq4) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        owc.f8256a.k(obj, rq4);
        hl hlVar = this.f5125a;
        if (hlVar != null) {
            hlVar.k(obj, rq4);
        }
    }
}
