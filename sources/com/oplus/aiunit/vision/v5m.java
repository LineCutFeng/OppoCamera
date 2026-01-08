package com.oplus.aiunit.vision;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditingTransitionParams.kt */
@SourceDebugExtension({"SMAP\nEditingTransitionParams.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditingTransitionParams.kt\ncom/oplus/gallery/photoeditor/editingvvm/inputarguments/transition/ThumbnailParams\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,199:1\n26#2:200\n*S KotlinDebug\n*F\n+ 1 EditingTransitionParams.kt\ncom/oplus/gallery/photoeditor/editingvvm/inputarguments/transition/ThumbnailParams\n*L\n198#1:200\n*E\n"})
/* loaded from: classes10.dex */
public final class v5m {

    /* renamed from: a  reason: collision with root package name */
    public final xx0<Rect> f11109a;

    public v5m() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof v5m) && Intrinsics.areEqual(this.f11109a, ((v5m) obj).f11109a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f11109a.hashCode();
    }

    public final String toString() {
        return "ThumbnailParams(bounds=" + this.f11109a + ')';
    }

    public v5m(xx0<Rect> xx0) {
        Intrinsics.checkNotNullParameter(xx0, "bounds");
        this.f11109a = xx0;
    }

    public /* synthetic */ v5m(int i) {
        this(new xx0(0, 0, new Rect[0], null, null, null, null, 0.0f, 0.0f, 0, 1019));
    }
}
