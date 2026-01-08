package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SQLSelectBuilder.kt */
@SourceDebugExtension({"SMAP\nSQLSelectBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SQLSelectBuilder.kt\ncom/oplus/gallery/foundation/database/util/SQLSelectBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,141:1\n1855#2,2:142\n*S KotlinDebug\n*F\n+ 1 SQLSelectBuilder.kt\ncom/oplus/gallery/foundation/database/util/SQLSelectBuilder\n*L\n41#1:142,2\n*E\n"})
/* loaded from: classes9.dex */
public final class t8j {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f10251a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: SQLSelectBuilder.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<StringBuilder> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final StringBuilder invoke() {
            return new StringBuilder();
        }
    }

    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "content");
        c().append(str);
    }

    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "table");
        StringBuilder c = c();
        c.append(" FROM ");
        c.append(str);
    }

    public final StringBuilder c() {
        return (StringBuilder) this.f10251a.getValue();
    }

    public final void d(String str) {
        Intrinsics.checkNotNullParameter(str, "groupBy");
        StringBuilder c = c();
        c.append(" GROUP BY ");
        c.append(str);
    }

    public final void e(String str) {
        Intrinsics.checkNotNullParameter(str, "table");
        StringBuilder c = c();
        c.append(" LEFT JOIN ");
        c.append(str);
    }

    public final void f(String str) {
        Intrinsics.checkNotNullParameter(str, "limit");
        StringBuilder c = c();
        c.append(" LIMIT ");
        c.append(str);
    }

    public final void g(String str) {
        Intrinsics.checkNotNullParameter(str, "where");
        StringBuilder c = c();
        c.append(" ON ");
        c.append(str);
    }

    public final void h(String str) {
        Intrinsics.checkNotNullParameter(str, "orderBy");
        StringBuilder c = c();
        c.append(" ORDER BY ");
        c.append(str);
    }

    public final void i(String str) {
        Intrinsics.checkNotNullParameter(str, "projection");
        StringBuilder c = c();
        c.append(" SELECT ");
        c.append(str);
    }

    public final void j(List list) {
        Intrinsics.checkNotNullParameter(list, "pro");
        if (!list.isEmpty()) {
            c().append(" SELECT ");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                StringBuilder c = c();
                c.append((String) it.next());
                c.append(",");
            }
            Intrinsics.checkNotNullExpressionValue(c().deleteCharAt(c().length() - 1), "deleteCharAt(...)");
        }
    }

    public final void k(String str) {
        Intrinsics.checkNotNullParameter(str, "where");
        StringBuilder c = c();
        c.append(" WHERE ");
        c.append(str);
    }

    public final String toString() {
        String sb = c().toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        return sb;
    }
}
