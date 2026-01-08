package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.album.entry.b;
import com.oplus.gallery.foundation.database.trigger.operator.entry.UseType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OperationEntry.kt */
/* loaded from: classes9.dex */
public final class dge extends b {
    public UseType o;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dge(int i, String str, String str2, UseType useType) {
        super(i, str == null ? "" : str, str2 == null ? "" : str2, "");
        Intrinsics.checkNotNullParameter(useType, "useType");
        this.o = useType;
    }

    public /* synthetic */ dge(int i, String str, String str2, UseType useType, int i2) {
        this(i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? UseType.UNKNOWN : useType);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public dge(int i, UseType useType, b bVar) {
        this(i, null, null, useType, 6);
        Intrinsics.checkNotNullParameter(useType, "useType");
        Intrinsics.checkNotNullParameter(bVar, "bucket");
        this.b = bVar.b;
        this.c = bVar.c;
        List<Integer> list = bVar.e;
        Intrinsics.checkNotNullParameter(list, "idList");
        for (Number number : list) {
            a(number.intValue());
        }
        int i2 = bVar.f;
        int i3 = 0;
        this.f = i2 < 0 ? 0 : i2;
        int i4 = bVar.g;
        this.g = i4 < 0 ? 0 : i4;
        int i5 = bVar.h;
        this.h = i5 < 0 ? 0 : i5;
        e(bVar.i);
        f(bVar.j);
        int i6 = bVar.k;
        this.k = i6 < 0 ? 0 : i6;
        int i7 = bVar.l;
        this.l = i7 < 0 ? 0 : i7;
        int i8 = bVar.m;
        this.m = i8 >= 0 ? i8 : i3;
        this.n = bVar.n;
    }
}
