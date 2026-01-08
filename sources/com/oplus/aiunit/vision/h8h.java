package com.oplus.aiunit.vision;

import android.net.Uri;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class h8h implements ecb {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k8h f4965a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ Function2 d;
    public final /* synthetic */ Function1 e;

    public /* synthetic */ h8h(k8h k8h, HashMap hashMap, HashMap hashMap2, u7h u7h, v7h v7h) {
        this.f4965a = k8h;
        this.b = hashMap;
        this.c = hashMap2;
        this.d = u7h;
        this.e = v7h;
    }

    @Override // com.oplus.aiunit.vision.ecb
    public final Object e(fcb fcb) {
        k8h k8h = this.f4965a;
        HashMap hashMap = this.b;
        HashMap hashMap2 = this.c;
        Function2<? super Map<fue, Uri>, ? super Map<String, Pair<String, String>>, Unit> function2 = this.d;
        Function1<? super Integer, Unit> function1 = this.e;
        Intrinsics.checkNotNullParameter(k8h, "this$0");
        Intrinsics.checkNotNullParameter(hashMap, "$convertedMaps");
        Intrinsics.checkNotNullParameter(hashMap2, "$convertedStatusMaps");
        Intrinsics.checkNotNullParameter(function2, "$transformCompleteFunc");
        Intrinsics.checkNotNullParameter(function1, "$status");
        Intrinsics.checkNotNullParameter(fcb, "it");
        k8h.b(0, hashMap, hashMap2, function2, function1);
        return null;
    }
}
