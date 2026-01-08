package com.oplus.aiunit.vision;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PluginRouterRegister.kt */
/* loaded from: classes9.dex */
public final class zdh {

    /* renamed from: a  reason: collision with root package name */
    public static final ConcurrentHashMap<Class<? extends nka>, Boolean> f12956a = new ConcurrentHashMap<>();

    /* compiled from: PluginRouterRegister.kt */
    @SourceDebugExtension({"SMAP\nPluginRouterRegister.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PluginRouterRegister.kt\ncom/oplus/gallery/foundation/arch/router/PluginRouterRegister$register$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,71:1\n3792#2:72\n4307#2,2:73\n1855#3,2:75\n*S KotlinDebug\n*F\n+ 1 PluginRouterRegister.kt\ncom/oplus/gallery/foundation/arch/router/PluginRouterRegister$register$1\n*L\n42#1:72\n42#1:73,2\n44#1:75,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Class<? extends nka> $routerClazz;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class<? extends nka> cls) {
            super(0);
            this.$routerClazz = cls;
        }

        /* JADX WARNING: Removed duplicated region for block: B:28:0x007a  */
        /* JADX WARNING: Removed duplicated region for block: B:48:0x009a A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:55:0x0036 A[SYNTHETIC] */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke() {
            /*
            // Method dump skipped, instructions count: 275
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zdh.a.invoke():void");
        }
    }

    public static boolean a(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "routerClazz");
        Boolean bool = f12956a.get(cls);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static void b(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "routerClazz");
        qi8.b("PluginRouterRegister.register", new a(cls));
    }
}
