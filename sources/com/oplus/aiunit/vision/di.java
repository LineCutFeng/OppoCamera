package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.aiunit.toolkits.callback.SettingsCallback;
import com.oplus.aiunit.vision.hca;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIUnitPrivacyInterceptor.kt */
/* loaded from: classes8.dex */
public final class di extends tp4 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f3281a;
    public final boolean b;

    /* compiled from: AIUnitPrivacyInterceptor.kt */
    /* loaded from: classes8.dex */
    public static final class a implements SettingsCallback {

        /* renamed from: a  reason: collision with root package name */
        public WeakReference<hca.a<Bundle, Unit>> f3282a;

        /* compiled from: AIUnitPrivacyInterceptor.kt */
        /* renamed from: com.oplus.aiunit.vision.di$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0152a extends Lambda implements Function0<String> {
            final /* synthetic */ int $code;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0152a(int i) {
                super(0);
                this.$code = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onError] code:" + this.$code;
            }
        }

        /* compiled from: AIUnitPrivacyInterceptor.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ hca.a<Bundle, Unit> $this_apply;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(hca.a<Bundle, Unit> aVar) {
                super(0);
                this.$this_apply = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                hca.a<Bundle, Unit> aVar = this.$this_apply;
                aVar.b(aVar.getParam());
            }
        }

        /* compiled from: AIUnitPrivacyInterceptor.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onError] chain is recycled.";
            }
        }

        /* compiled from: AIUnitPrivacyInterceptor.kt */
        /* loaded from: classes8.dex */
        public static final class d extends Lambda implements Function0<String> {
            final /* synthetic */ int $status;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(int i) {
                super(0);
                this.$status = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onSwitch] status:" + this.$status;
            }
        }

        /* compiled from: AIUnitPrivacyInterceptor.kt */
        /* loaded from: classes8.dex */
        public static final class e extends Lambda implements Function0<Unit> {
            final /* synthetic */ int $status;
            final /* synthetic */ hca.a<Bundle, Unit> $this_apply;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(int i, hca.a<Bundle, Unit> aVar) {
                super(0);
                this.$status = i;
                this.$this_apply = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                if (this.$status == 1) {
                    hca.a<Bundle, Unit> aVar = this.$this_apply;
                    aVar.proceed(aVar.getParam());
                    return;
                }
                hca.a<Bundle, Unit> aVar2 = this.$this_apply;
                aVar2.b(aVar2.getParam());
            }
        }

        /* compiled from: AIUnitPrivacyInterceptor.kt */
        /* loaded from: classes8.dex */
        public static final class f extends Lambda implements Function0<String> {
            public static final f INSTANCE = new f();

            public f() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onSwitch] chain is recycled.";
            }
        }

        /* compiled from: AIUnitPrivacyInterceptor.kt */
        /* loaded from: classes8.dex */
        public static final class g extends Lambda implements Function0<String> {
            final /* synthetic */ int $status;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public g(int i) {
                super(0);
                this.$status = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onUI] status:" + this.$status;
            }
        }

        @Override // com.oplus.aiunit.toolkits.callback.SettingsCallback
        public final void onError(int i) {
            hca.a<Bundle, Unit> aVar;
            kg8.s("AIUnitPrivacyInterceptor", 3, null, new C0152a(i), 4);
            WeakReference<hca.a<Bundle, Unit>> weakReference = this.f3282a;
            if (weakReference == null || (aVar = weakReference.get()) == null) {
                aVar = null;
            } else {
                fw4.b(y41.f12395a, new b(aVar));
            }
            if (aVar == null) {
                kg8.s("AIUnitPrivacyInterceptor", 3, null, c.INSTANCE, 4);
            }
        }

        @Override // com.oplus.aiunit.toolkits.callback.SettingsCallback
        public final void onSwitch(int i) {
            hca.a<Bundle, Unit> aVar;
            kg8.c("AIUnitPrivacyInterceptor", 3, new d(i));
            WeakReference<hca.a<Bundle, Unit>> weakReference = this.f3282a;
            if (weakReference == null || (aVar = weakReference.get()) == null) {
                aVar = null;
            } else {
                fw4.b(y41.f12395a, new e(i, aVar));
            }
            if (aVar == null) {
                kg8.s("AIUnitPrivacyInterceptor", 3, null, f.INSTANCE, 4);
            }
        }

        @Override // com.oplus.aiunit.toolkits.callback.SettingsCallback
        public final void onUI(int i) {
            kg8.c("AIUnitPrivacyInterceptor", 3, new g(i));
        }
    }

    /* compiled from: AIUnitPrivacyInterceptor.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $privacyAvailable;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z) {
            super(0);
            this.$privacyAvailable = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[shouldIntercept] privacyAvailable:" + this.$privacyAvailable;
        }
    }

    public di(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f3281a = context;
        this.b = z;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        boolean e = bq4.e("is_agree_ai_unit_privacy", false, 4);
        kg8.i("AIUnitPrivacyInterceptor", new b(e), 2);
        return e;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final void c(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        if (this.b) {
            a aVar2 = new a();
            Intrinsics.checkNotNullParameter(aVar, "interceptorChain");
            aVar2.f3282a = new WeakReference<>(aVar);
            AISettings.startPrivacyGuide(this.f3281a, aVar2, true);
            return;
        }
        super.c(aVar);
    }
}
