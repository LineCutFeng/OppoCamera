package com.oplus.aiunit.vision;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MyAlbumSqlGenerator.kt */
/* loaded from: classes9.dex */
public final class ufd extends mm1 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy<Map<Integer, vka>> f10790a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: MyAlbumSqlGenerator.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Map<Integer, vka>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Map<Integer, vka> invoke() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(1, new nai());
            linkedHashMap.put(2, new mai());
            linkedHashMap.put(3, new pai());
            linkedHashMap.put(9, new sai());
            linkedHashMap.put(8, new tai());
            linkedHashMap.put(4, new oai());
            linkedHashMap.put(5, new rai());
            linkedHashMap.put(6, new qai());
            linkedHashMap.put(7, new uai());
            return linkedHashMap;
        }
    }

    @Override // com.oplus.aiunit.vision.mm1
    public final vka d(int i) {
        return f10790a.getValue().get(Integer.valueOf(i));
    }
}
