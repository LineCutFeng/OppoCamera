package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.data.Dimension;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Params.kt */
@SourceDebugExtension({"SMAP\nParams.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Params.kt\ncom/oplus/gallery/framework/abilities/data/LoadOptions\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n1#2:124\n*E\n"})
/* loaded from: classes9.dex */
public final class vsb {

    /* renamed from: a  reason: collision with root package name */
    public final List<l1l> f11398a;
    public final int b;

    static {
        new vsb(CollectionsKt.emptyList());
    }

    public vsb() {
        throw null;
    }

    public vsb(List list) {
        Intrinsics.checkNotNullParameter(list, "sortRules");
        this.f11398a = list;
        this.b = -1;
    }

    public final boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vsb)) {
            return false;
        }
        vsb vsb = (vsb) obj;
        List<l1l> list = vsb.f11398a;
        Iterator<T> it = this.f11398a.iterator();
        while (true) {
            obj2 = null;
            if (!it.hasNext()) {
                obj3 = null;
                break;
            }
            obj3 = it.next();
            if (((l1l) obj3).b == Dimension.DateTaken) {
                z2 = true;
                continue;
            } else {
                z2 = false;
                continue;
            }
            if (z2) {
                break;
            }
        }
        l1l l1l = (l1l) obj3;
        Iterator<T> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (((l1l) next).b == Dimension.DateTaken) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                obj2 = next;
                break;
            }
        }
        if (Intrinsics.areEqual(l1l, (l1l) obj2) && this.b == vsb.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f11398a.hashCode() * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LoadOptions(sortRules=");
        sb.append(this.f11398a);
        sb.append(", hint=");
        return kj1.a(sb, this.b, ')');
    }
}
