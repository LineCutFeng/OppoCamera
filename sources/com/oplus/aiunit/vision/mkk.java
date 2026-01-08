package com.oplus.aiunit.vision;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShortcutAlbumSqlGenerator.kt */
/* loaded from: classes9.dex */
public final class mkk extends mm1 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy<Map<Integer, vka>> f7217a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: ShortcutAlbumSqlGenerator.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Map<Integer, vka>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Map<Integer, vka> invoke() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(1, new lbi());
            linkedHashMap.put(2, new kbi());
            linkedHashMap.put(3, new nbi());
            linkedHashMap.put(9, new qbi());
            linkedHashMap.put(8, new rbi());
            linkedHashMap.put(4, new mbi());
            linkedHashMap.put(5, new pbi());
            linkedHashMap.put(6, new obi());
            linkedHashMap.put(7, new sbi());
            return linkedHashMap;
        }
    }

    @Override // com.oplus.aiunit.vision.mm1
    public final vka d(int i) {
        return f7217a.getValue().get(Integer.valueOf(i));
    }
}
