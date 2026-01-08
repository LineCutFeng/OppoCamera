package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditingTransitionParams.kt */
@SourceDebugExtension({"SMAP\nEditingTransitionParams.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditingTransitionParams.kt\ncom/oplus/gallery/photoeditor/editingvvm/inputarguments/transition/BackgroundParams\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,199:1\n26#2:200\n*S KotlinDebug\n*F\n+ 1 EditingTransitionParams.kt\ncom/oplus/gallery/photoeditor/editingvvm/inputarguments/transition/BackgroundParams\n*L\n190#1:200\n*E\n"})
/* loaded from: classes10.dex */
public final class tj1 {

    /* renamed from: a  reason: collision with root package name */
    public final xx0<Integer> f10366a;

    public tj1() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof tj1) && Intrinsics.areEqual(this.f10366a, ((tj1) obj).f10366a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f10366a.hashCode();
    }

    public final String toString() {
        return "BackgroundParams(color=" + this.f10366a + ')';
    }

    public tj1(xx0<Integer> xx0) {
        Intrinsics.checkNotNullParameter(xx0, "color");
        this.f10366a = xx0;
    }

    public /* synthetic */ tj1(int i) {
        this(new xx0(0, 0, new Integer[0], null, null, null, null, 0.0f, 0.0f, 0, 1019));
    }
}
