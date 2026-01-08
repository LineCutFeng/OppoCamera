package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CommonConfigHandler.kt */
@SourceDebugExtension({"SMAP\nCommonConfigHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonConfigHandler.kt\ncom/oplus/gallery/framework/abilities/config/configWriter/CommonConfigHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,67:1\n1855#2,2:68\n*S KotlinDebug\n*F\n+ 1 CommonConfigHandler.kt\ncom/oplus/gallery/framework/abilities/config/configWriter/CommonConfigHandler\n*L\n31#1:68,2\n*E\n"})
/* loaded from: classes9.dex */
public final class dm4 implements k7a<Object> {

    /* renamed from: a  reason: collision with root package name */
    public final List<Class<? extends cm4<?>>> f3329a = CollectionsKt.listOf((Object[]) new Class[]{cm4.class, kfj.class, eg5.class});

    /* Return type fixed from 'java.util.List<java.lang.Class<? extends com.oplus.aiunit.vision.cm4<?>>>' to match base method */
    @Override // com.oplus.aiunit.vision.k7a
    public final List<Class<? extends yp4<Object>>> a() {
        return this.f3329a;
    }

    @Override // com.oplus.aiunit.vision.k7a
    public final void b(Context context, m7a m7a, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(m7a, "configAbility");
        Intrinsics.checkNotNullParameter(arrayList, "configs");
        for (cm4 cm4 : CollectionsKt.filterIsInstance(arrayList, cm4.class)) {
            long currentTimeMillis = System.currentTimeMillis();
            Object invoke = cm4.b.invoke(context);
            if (invoke != null) {
                StringBuilder sb = new StringBuilder("[process] get Config:");
                sb.append(cm4);
                sb.append(" cost time:");
                kg8 kg8 = kg8.f6299a;
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                sb.append(" ms");
                kg8.e("CommonConfigHandler", sb.toString(), null);
                cm4.a(m7a, invoke);
            }
        }
    }
}
