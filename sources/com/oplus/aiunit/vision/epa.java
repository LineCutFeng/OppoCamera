package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: IUserAgent.kt */
/* loaded from: classes6.dex */
public final class epa {

    /* compiled from: IUserAgent.kt */
    /* loaded from: classes6.dex */
    public static final class a implements dpa {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f3791a;

        public a(String str) {
            this.f3791a = str;
        }

        @Override // com.oplus.aiunit.vision.dpa
        public final String a() {
            return this.f3791a;
        }
    }

    public static final void a(qx9 qx9, String str) {
        Intrinsics.checkNotNullParameter(qx9, "$this$setDefaultUserAgent");
        Intrinsics.checkNotNullParameter(str, "userAgent");
        qx9.d(dpa.class, new a(str));
    }
}
