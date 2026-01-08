package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.aiunit.toolkits.callback.AuthorizeCallback;
import com.oplus.aiunit.vision.hca;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIUnitInterceptors.kt */
/* loaded from: classes10.dex */
public class ph extends tp4 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8503a;
    public final String b;

    /* compiled from: AIUnitInterceptors.kt */
    /* loaded from: classes10.dex */
    public static final class a implements AuthorizeCallback {

        /* renamed from: a  reason: collision with root package name */
        public WeakReference<hca.a<Bundle, Unit>> f8504a;

        @Override // com.oplus.aiunit.toolkits.callback.AuthorizeCallback
        public final void onFail(int i) {
            hca.a<Bundle, Unit> aVar;
            WeakReference<hca.a<Bundle, Unit>> weakReference = this.f8504a;
            if (weakReference != null && (aVar = weakReference.get()) != null) {
                if (e01.c().u()) {
                    aVar.proceed(aVar.getParam());
                } else {
                    aVar.b(aVar.getParam());
                }
            }
        }

        @Override // com.oplus.aiunit.toolkits.callback.AuthorizeCallback
        public final void onSuccess() {
            hca.a<Bundle, Unit> aVar;
            WeakReference<hca.a<Bundle, Unit>> weakReference = this.f8504a;
            if (weakReference != null && (aVar = weakReference.get()) != null) {
                aVar.proceed(aVar.getParam());
            }
        }
    }

    public ph(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        this.f8503a = context;
        this.b = str;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        return e01.c().u();
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final void c(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        a aVar2 = new a();
        Intrinsics.checkNotNullParameter(aVar, "interceptorChain");
        aVar2.f8504a = new WeakReference<>(aVar);
        AISettings.startAuthorizeGuide$default(this.f8503a, this.b, aVar2, false, 8, null);
    }
}
