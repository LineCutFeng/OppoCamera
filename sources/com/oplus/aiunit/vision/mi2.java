package com.oplus.aiunit.vision;

import androidx.annotation.CallSuper;
import com.oplus.vfxsdk.naive.parse.COERenderer;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COEAnimListener.kt */
/* loaded from: classes10.dex */
public final class mi2 implements COERenderer.d {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<String, gl> f7192a = new HashMap<>();

    @Override // com.oplus.vfxsdk.naive.parse.COERenderer.d
    @CallSuper
    public final void a(String str, float... fArr) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(fArr, "values");
        if (this.f7192a.get(str) != null) {
            Intrinsics.checkNotNullParameter(Arrays.copyOf(fArr, fArr.length), "values");
        }
    }

    @Override // com.oplus.vfxsdk.naive.parse.COERenderer.d
    @CallSuper
    public final void onAnimEnd(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        HashMap<String, gl> hashMap = this.f7192a;
        gl glVar = hashMap.get(str);
        if (glVar != null) {
            glVar.b();
        }
        hashMap.remove(str);
    }

    @Override // com.oplus.vfxsdk.naive.parse.COERenderer.d
    @CallSuper
    public final void onAnimStart(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        gl glVar = this.f7192a.get(str);
        if (glVar != null) {
            glVar.c();
        }
    }
}
