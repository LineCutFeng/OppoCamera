package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.aiunit.toolkits.callback.AuthorizeCallback;
import com.oplus.aiunit.vision.a3a;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIEliminateLoginInterceptor.kt */
/* loaded from: classes10.dex */
public final class qa extends um1<Bundle> {
    public final Context e;
    public final Lazy f = LazyKt.lazy(new b(this));

    /* compiled from: AIEliminateLoginInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class a implements AuthorizeCallback {

        /* renamed from: a  reason: collision with root package name */
        public WeakReference<qa> f8882a;

        /* compiled from: AIEliminateLoginInterceptor.kt */
        /* renamed from: com.oplus.aiunit.vision.qa$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0409a extends Lambda implements Function0<Unit> {
            final /* synthetic */ qa $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0409a(qa qaVar) {
                super(0);
                this.$it = qaVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                if (e01.c().u()) {
                    qa qaVar = this.$it;
                    a3a.a<D> aVar = qaVar.f10877a;
                    if (aVar != 0) {
                        aVar.a(qaVar.b, qaVar.d);
                        return;
                    }
                    return;
                }
                qa qaVar2 = this.$it;
                z2a z2a = qaVar2.b;
                if (z2a != null) {
                    y2a y2a = qaVar2.c;
                    z2a.a(y2a != null ? y2a.type() : -1);
                }
            }
        }

        /* compiled from: AIEliminateLoginInterceptor.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ qa $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(qa qaVar) {
                super(0);
                this.$it = qaVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                qa qaVar = this.$it;
                a3a.a<D> aVar = qaVar.f10877a;
                if (aVar != 0) {
                    aVar.a(qaVar.b, qaVar.d);
                }
            }
        }

        @Override // com.oplus.aiunit.toolkits.callback.AuthorizeCallback
        public final void onFail(int i) {
            qa qaVar;
            WeakReference<qa> weakReference = this.f8882a;
            if (weakReference != null && (qaVar = weakReference.get()) != null) {
                fw4.b(y41.f12395a, new C0409a(qaVar));
            }
        }

        @Override // com.oplus.aiunit.toolkits.callback.AuthorizeCallback
        public final void onSuccess() {
            qa qaVar;
            WeakReference<qa> weakReference = this.f8882a;
            if (weakReference != null && (qaVar = weakReference.get()) != null) {
                fw4.b(y41.f12395a, new b(qaVar));
            }
        }
    }

    /* compiled from: AIEliminateLoginInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<a> {
        final /* synthetic */ qa this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(qa qaVar) {
            super(0);
            this.this$0 = qaVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }

        /* compiled from: AIEliminateLoginInterceptor.kt */
        /* loaded from: classes10.dex */
        public static final class a implements y2a {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ qa f8883a;

            public a(qa qaVar) {
                this.f8883a = qaVar;
            }

            @Override // com.oplus.aiunit.vision.y2a
            public final void show() {
                a aVar = new a();
                qa qaVar = this.f8883a;
                Intrinsics.checkNotNullParameter(qaVar, "aiEliminateLoginInterceptor");
                aVar.f8882a = new WeakReference<>(qaVar);
                AISettings.startAuthorizeGuide$default(qaVar.e, "aigc_sdinpainting", aVar, false, 8, null);
            }

            @Override // com.oplus.aiunit.vision.y2a
            public final int type() {
                return -1;
            }

            @Override // com.oplus.aiunit.vision.y2a
            public final void dismiss() {
            }
        }
    }

    public qa(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = context;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        kg8.e("AIEliminateLoginInterceptor", "[shouldIntercept] isLogin:" + e01.c().u(), null);
        return !e01.c().u();
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        return (b.a) this.f.getValue();
    }
}
