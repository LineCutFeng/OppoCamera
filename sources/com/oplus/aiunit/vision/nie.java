package com.oplus.aiunit.vision;

import com.heytap.addon.view.OplusWindowManager;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OplusWindowManagerWrapper.kt */
/* loaded from: classes6.dex */
public final class nie {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f7612a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: OplusWindowManagerWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<OplusWindowManager> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final OplusWindowManager invoke() {
            return new OplusWindowManager();
        }
    }

    @JvmStatic
    public static final void a() {
        Intrinsics.checkNotNullParameter("unlockOrShowSecurity", "command");
        try {
            Result.Companion companion = Result.Companion;
            ((OplusWindowManager) f7612a.getValue()).requestKeyguard("unlockOrShowSecurity");
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            ResultKt.throwOnFailure(Result.m99constructorimpl(ResultKt.createFailure(th)));
            throw new KotlinNothingValueException();
        }
    }
}
