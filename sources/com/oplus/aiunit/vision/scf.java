package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: PhotoCloudSyncViewModel.kt */
/* loaded from: classes7.dex */
public final class scf implements y18 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f9847a;
    public final /* synthetic */ Function2<Integer, String, Unit> b;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.String, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public scf(Function0<Unit> function0, Function2<? super Integer, ? super String, Unit> function2) {
        this.f9847a = function0;
        this.b = function2;
    }

    @Override // com.oplus.aiunit.vision.y18
    public final void a(int i, String str, boolean z) {
        if (z) {
            this.f9847a.invoke();
        } else {
            this.b.invoke(Integer.valueOf(i), str);
        }
    }
}
