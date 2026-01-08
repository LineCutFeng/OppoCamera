package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.ljk;
import com.oplus.aiunit.vision.zd6;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOBiConsumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class y2e implements ljk.d, IOBiConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f12378a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y2e(Object obj, Object obj2) {
        this.f12378a = obj;
        this.b = obj2;
    }

    @Override // com.oplus.aiunit.vision.ljk.d
    public final void a(boolean z, Bitmap bitmap, yyl yyl) {
        z2e z2e = (z2e) this.f12378a;
        Intrinsics.checkNotNullParameter(z2e, "this$0");
        kg8.e("OliveSheet", "[saveInternal] end, isSuccess: " + z, null);
        z2e.q((zd6.b) this.b, z);
    }

    @Override // org.apache.commons.io.function.IOBiConsumer
    public final void accept(Object obj, Object obj2) {
        IOBiConsumer.c((IOBiConsumer) this.f12378a, (IOBiConsumer) this.b, obj, obj2);
    }
}
