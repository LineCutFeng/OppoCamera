package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CameraConfigHandler.kt */
@SourceDebugExtension({"SMAP\nCameraConfigHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraConfigHandler.kt\ncom/oplus/gallery/framework/abilities/config/configWriter/CameraConfigHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n800#2,11:59\n*S KotlinDebug\n*F\n+ 1 CameraConfigHandler.kt\ncom/oplus/gallery/framework/abilities/config/configWriter/CameraConfigHandler\n*L\n38#1:59,11\n*E\n"})
/* loaded from: classes9.dex */
public final class px2 implements k7a<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public final List<Class<nx2>> f8726a = CollectionsKt.listOf(nx2.class);

    /* Return type fixed from 'java.util.List<java.lang.Class<com.oplus.aiunit.vision.nx2>>' to match base method */
    @Override // com.oplus.aiunit.vision.k7a
    public final List<Class<? extends yp4<Boolean>>> a() {
        return this.f8726a;
    }

    @Override // com.oplus.aiunit.vision.k7a
    public final void b(Context context, m7a m7a, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(m7a, "configAbility");
        Intrinsics.checkNotNullParameter(arrayList, "configs");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof nx2) {
                arrayList2.add(obj);
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = 0;
        Long n7 = m7a.n7(0, "camera_config_expiry");
        if (n7 != null) {
            j = n7.longValue();
        }
        if (!arrayList2.isEmpty() && currentTimeMillis >= j) {
            qx2.g.a(context, m7a).b();
        }
    }
}
