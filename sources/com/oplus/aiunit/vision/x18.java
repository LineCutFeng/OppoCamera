package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.RecordFindType;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FindRecordParams.kt */
/* loaded from: classes10.dex */
public final class x18 {

    /* renamed from: a  reason: collision with root package name */
    public final int f11932a;
    public final RecordFindType b;
    public final Function1<yde, Boolean> c;

    public x18() {
        this(0, (RecordFindType) null, 7);
    }

    public final boolean equals(Object obj) {
        x18 x18;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof x18) && this.f11932a == (x18 = (x18) obj).f11932a && this.b == x18.b && Intrinsics.areEqual(this.c, x18.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return this.c.hashCode() + ((hashCode + (Integer.hashCode(this.f11932a) * 31)) * 31);
    }

    public final String toString() {
        return "FindRecordParams(stackIndex=" + this.f11932a + ", findType=" + this.b + ", predicate=" + this.c + ')';
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.yde, java.lang.Boolean> */
    /* JADX WARN: Multi-variable type inference failed */
    public x18(int i, RecordFindType recordFindType, Function1<? super yde, Boolean> function1) {
        Intrinsics.checkNotNullParameter(recordFindType, "findType");
        Intrinsics.checkNotNullParameter(function1, "predicate");
        this.f11932a = i;
        this.b = recordFindType;
        this.c = function1;
    }

    public /* synthetic */ x18(int i, RecordFindType recordFindType, int i2) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? RecordFindType.FIND_ALL : recordFindType, (i2 & 4) != 0 ? w18.INSTANCE : null);
    }
}
