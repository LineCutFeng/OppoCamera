package com.oplus.aiunit.vision;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CacheDBCustomFuncManager.kt */
@SourceDebugExtension({"SMAP\nCacheDBCustomFuncManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheDBCustomFuncManager.kt\ncom/oplus/gallery/foundation/database/util/CacheDBCustomFuncManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,161:1\n1855#2:162\n1855#2,2:163\n1856#2:165\n*S KotlinDebug\n*F\n+ 1 CacheDBCustomFuncManager.kt\ncom/oplus/gallery/foundation/database/util/CacheDBCustomFuncManager\n*L\n124#1:162\n125#1:163,2\n124#1:165\n*E\n"})
/* loaded from: classes9.dex */
public final class eu2 {

    /* renamed from: a  reason: collision with root package name */
    public static final eu2 f3847a = new eu2();
    public static final Lazy b = LazyKt.lazy(a.INSTANCE);

    /* compiled from: CacheDBCustomFuncManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Map<String, List<? extends String>>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        /* Return type fixed from 'java.util.Map<java.lang.String, java.util.List<java.lang.String>>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Map<String, List<? extends String>> invoke() {
            return new LinkedHashMap();
        }
    }
}
