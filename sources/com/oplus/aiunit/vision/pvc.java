package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.search.entry.SearchResultEntry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MemoriesSearchResultAssembler.kt */
@SourceDebugExtension({"SMAP\nMemoriesSearchResultAssembler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemoriesSearchResultAssembler.kt\ncom/oplus/gallery/framework/abilities/search/result/assemble/MemoriesSearchResultAssembler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n1#2:73\n*E\n"})
/* loaded from: classes9.dex */
public final class pvc implements ukj {

    /* renamed from: a  reason: collision with root package name */
    public final qfb f8704a;
    public final int b = 1024;

    public pvc(qfb qfb) {
        Intrinsics.checkNotNullParameter(qfb, "keywordCacheManager");
        this.f8704a = qfb;
    }

    @Override // com.oplus.aiunit.vision.ukj
    public final gsk a(gsk gsk, djj djj) {
        List<tsc> list;
        Intrinsics.checkNotNullParameter(gsk, "singleQueryResult");
        Intrinsics.checkNotNullParameter(djj, "searchEntry");
        String str = gsk.f4730a;
        if (str == null) {
            return gsk;
        }
        boolean z = djj.d;
        kg8.e("Search.MemoriesSearchResultAssembler", "[assemble] singleKeyword:".concat(str), null);
        long currentTimeMillis = System.currentTimeMillis();
        mfb mfb = this.f8704a.d;
        if (z) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            ArrayList e = k25.e(context);
            if (e != null) {
                list = Collections.unmodifiableList(e);
            } else {
                list = null;
            }
            mfb.l = list;
        }
        if (mfb.l != null) {
            Context context2 = zt4.f13129a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            Iterator it = ((ArrayList) new ewc(context2, this.f8704a).e(str)).iterator();
            while (it.hasNext()) {
                tsc tsc = (tsc) it.next();
                String str2 = tsc.d;
                String str3 = tsc.e;
                int i = tsc.b;
                String str4 = tsc.c;
                int i2 = tsc.f10493a;
                int i3 = this.b;
                if ((i3 & 1024) != 0) {
                    ArrayList arrayList = gsk.i;
                    SearchResultEntry.a aVar = new SearchResultEntry.a();
                    aVar.d = str4;
                    aVar.e = str2;
                    aVar.f = str3;
                    aVar.b = i2;
                    aVar.c = i2;
                    aVar.f14238a = i3;
                    aVar.h = i;
                    aVar.i = i;
                    aVar.j = i;
                    arrayList.add(aVar.a());
                }
            }
        }
        xn.c(currentTimeMillis, new StringBuilder("[assemble] costTime:"), "Search.MemoriesSearchResultAssembler", null);
        return gsk;
    }
}
