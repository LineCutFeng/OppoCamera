package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.rn;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MateriaDownloadListener.kt */
/* loaded from: classes9.dex */
public class csk implements rn.a {

    /* renamed from: a  reason: collision with root package name */
    public final String f2974a;

    public csk(String str) {
        Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_URL);
        this.f2974a = str;
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public void c(c5i c5i) {
        Intrinsics.checkNotNullParameter(c5i, "result");
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public void onCancel() {
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onStart() {
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public void onSuccess() {
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public void onProgress(int i) {
    }
}
