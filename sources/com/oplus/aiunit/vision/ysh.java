package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.zw0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewAnimControllerImpl.kt */
/* loaded from: classes11.dex */
public final class ysh implements ege {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ rsh f12701a;

    /* compiled from: PreviewAnimControllerImpl.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ zw0 $operation;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(zw0 zw0) {
            super(0);
            this.$operation = zw0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[operationChange] operation=" + this.$operation;
        }
    }

    public ysh(rsh rsh) {
        this.f12701a = rsh;
    }

    @Override // com.oplus.aiunit.vision.ege
    public final void a(zw0 zw0) {
        Intrinsics.checkNotNullParameter(zw0, "operation");
        kg8.c("PreviewAnimControllerImpl", 3, new a(zw0));
        rsh rsh = this.f12701a;
        mth mth = (mth) rsh.g.getValue();
        iy0 iy0 = new iy0(zw0);
        mth.getClass();
        Intrinsics.checkNotNullParameter(iy0, "<set-?>");
        mth.f = iy0;
        if (zw0 instanceof zw0.g) {
            rsh.y.a();
        }
    }
}
