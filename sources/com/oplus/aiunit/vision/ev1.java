package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.dv1;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseRetrievalResponse.kt */
/* loaded from: classes7.dex */
public abstract class ev1<T, S extends dv1> {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public int f3857a;
    public S c;
    @JvmField
    public pma e;
    @JvmField
    public String b = "";
    @JvmField
    public List<T> d = new ArrayList();

    public final String a() {
        return st0.i(this.f3857a);
    }

    public final S b() {
        S s = this.c;
        if (s != null) {
            return s;
        }
        Intrinsics.throwUninitializedPropertyAccessException(SearchProtocol.ARG_REQUEST);
        return null;
    }

    public abstract int c();

    public String toString() {
        int i = this.f3857a;
        String a2 = a();
        int c = c();
        String str = this.b;
        List<T> list = this.d;
        StringBuilder b = s13.b("BaseRetrievalResponse{entityType=", i, "(", a2, "), retrievalType=");
        y8b.a(b, c, ", name='", str, "', dataList=");
        b.append(list);
        b.append("}");
        return b.toString();
    }
}
