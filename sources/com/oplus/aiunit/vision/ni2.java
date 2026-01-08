package com.oplus.aiunit.vision;

import android.util.Log;
import com.oplus.vfxsdk.common.Animator;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: COEAnimator.kt */
@SourceDebugExtension({"SMAP\nCOEAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COEAnimator.kt\ncom/oplus/vfxsdk/naive/parse/COEAnimator\n+ 2 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,84:1\n32#2,2:85\n215#3:87\n216#3:91\n13309#4:88\n13310#4:90\n1#5:89\n*S KotlinDebug\n*F\n+ 1 COEAnimator.kt\ncom/oplus/vfxsdk/naive/parse/COEAnimator\n*L\n33#1:85,2\n52#1:87\n52#1:91\n54#1:88\n54#1:90\n*E\n"})
/* loaded from: classes4.dex */
public final class ni2 {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<String, Animator> f7608a = new HashMap<>();

    public final void a(String str, Animator animator) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(animator, "animator");
        Log.i("VFX:COEAnimator", "putAnim:" + str);
        this.f7608a.put(str, animator);
    }
}
