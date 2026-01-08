package com.oplus.aiunit.vision;

import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SecurityShareCleanCacheStrategy.kt */
/* loaded from: classes8.dex */
public final class ooj extends qn1 {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f8141a = LazyKt.lazy(new a(this));

    /* compiled from: SecurityShareCleanCacheStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<tt7> {
        final /* synthetic */ ooj this$0;

        /* compiled from: SecurityShareCleanCacheStrategy.kt */
        /* renamed from: com.oplus.aiunit.vision.ooj$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0372a extends Lambda implements Function0<String> {
            public static final C0372a INSTANCE = new C0372a();

            public C0372a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[targetCacheDir] SecurityShareCacheFileUtils.getSecurityCacheDir return null, invalid path!";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ooj ooj) {
            super(0);
            this.this$0 = ooj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final tt7 invoke() {
            String b = noj.b();
            if (b != null) {
                return new tt7(b);
            }
            this.this$0.getClass();
            kg8.u("SecurityShareCleanUpTask", null, C0372a.INSTANCE, 2);
            return new tt7("");
        }
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final long d() {
        return 172800000;
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final long e() {
        return 209715200;
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final long f() {
        return SDKConfig.ACCOUNT_INTERVAL_TIME;
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final int g() {
        return 40;
    }

    @Override // com.oplus.aiunit.vision.d5a
    public final String getTag() {
        return "SecurityShareCleanUpTask";
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final tt7 i() {
        return (tt7) this.f8141a.getValue();
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final void h() {
    }
}
