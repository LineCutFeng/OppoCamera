package com.oplus.aiunit.vision;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaTypeAlbumSqlGenerator.kt */
/* loaded from: classes9.dex */
public final class cpc extends mm1 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy<Map<Integer, vka>> f2941a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: MediaTypeAlbumSqlGenerator.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Map<Integer, vka>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Map<Integer, vka> invoke() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(1, new fai());
            linkedHashMap.put(2, new eai());
            linkedHashMap.put(3, new hai());
            linkedHashMap.put(9, new kai());
            linkedHashMap.put(8, new lai());
            linkedHashMap.put(4, new gai());
            linkedHashMap.put(5, new jai());
            linkedHashMap.put(6, new iai());
            return linkedHashMap;
        }
    }

    @Override // com.oplus.aiunit.vision.mm1
    public final vka d(int i) {
        return f2941a.getValue().get(Integer.valueOf(i));
    }
}
