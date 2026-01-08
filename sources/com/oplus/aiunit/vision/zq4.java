package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: ConfigTree.kt */
/* loaded from: classes9.dex */
public final class zq4 extends Lambda implements Function0<Unit> {
    final /* synthetic */ ar4 this$0;

    /* compiled from: ConfigTree.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("initTrees: cost = ");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zq4(ar4 ar4) {
        super(0);
        this.this$0 = ar4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        long currentTimeMillis = System.currentTimeMillis();
        Map<String, rq4> map = ar4.b;
        this.this$0.getClass();
        LinkedHashMap g = x16.g();
        Intrinsics.checkNotNull(g, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, com.oplus.gallery.framework.abilityapt.annotations.ConfigNode>");
        Map<String, rq4> asMutableMap = TypeIntrinsics.asMutableMap(g);
        Intrinsics.checkNotNullParameter(asMutableMap, "<set-?>");
        ar4.b = asMutableMap;
        ar4 ar4 = this.this$0;
        Collection<rq4> values = asMutableMap.values();
        ar4.getClass();
        ArrayList arrayList = new ArrayList();
        for (rq4 rq4 : values) {
            if (rq4.b == null) {
                arrayList.add(rq4);
            }
        }
        ar4.f2040a = arrayList;
        kg8.c("ConfigTree", 3, new a(currentTimeMillis));
    }
}
