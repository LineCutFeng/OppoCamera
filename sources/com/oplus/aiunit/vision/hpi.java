package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RelevanceModeManager.kt */
@SourceDebugExtension({"SMAP\nRelevanceModeManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RelevanceModeManager.kt\ncom/oplus/andes/photos/kit/search/strategy/RelevanceModeManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,56:1\n1855#2,2:57\n1855#2,2:59\n*S KotlinDebug\n*F\n+ 1 RelevanceModeManager.kt\ncom/oplus/andes/photos/kit/search/strategy/RelevanceModeManager\n*L\n27#1:57,2\n39#1:59,2\n*E\n"})
/* loaded from: classes7.dex */
public final class hpi {
    public static final Lazy<hpi> c = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f5170a = new ArrayList();
    public final AtomicBoolean b = new AtomicBoolean(false);

    /* compiled from: RelevanceModeManager.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<hpi> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final hpi invoke() {
            return new hpi();
        }
    }
}
