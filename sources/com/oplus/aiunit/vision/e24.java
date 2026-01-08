package com.oplus.aiunit.vision;

import com.oplus.ocs.camera.hdrtransform.HdrTransform;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxHdrTransform.kt */
/* loaded from: classes8.dex */
public final class e24 implements d24 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3515a;
    public final Lazy b = LazyKt.lazy(new a(this));

    /* compiled from: CoBoxHdrTransform.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<HdrTransform> {
        final /* synthetic */ e24 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(e24 e24) {
            super(0);
            this.this$0 = e24;
        }

        @Override // kotlin.jvm.functions.Function0
        public final HdrTransform invoke() {
            return new HdrTransform(this.this$0.f3515a);
        }
    }

    public e24(boolean z) {
        this.f3515a = z;
    }

    @Override // com.oplus.aiunit.vision.d24
    public final void destroy() {
    }
}
