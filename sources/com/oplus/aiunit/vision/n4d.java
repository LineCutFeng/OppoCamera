package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.aiunit.toolkits.callback.SettingsCallback;
import com.oplus.aiunit.vision.a3a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MosaicAIUnitPrivacyInterceptor.kt */
/* loaded from: classes10.dex */
public final class n4d extends um1<Bundle> {
    public final Context e;

    /* compiled from: MosaicAIUnitPrivacyInterceptor.kt */
    /* loaded from: classes10.dex */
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

    public n4d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = context;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        boolean e = bq4.e("is_agree_ai_unit_privacy", false, 4);
        kg8.i("MosaicAIUnitPrivacyInterceptor", new b(e), 2);
        return !e;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        return new a(this);
    }

    /* compiled from: MosaicAIUnitPrivacyInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class a implements y2a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ n4d f7432a;

        /* compiled from: MosaicAIUnitPrivacyInterceptor.kt */
        /* renamed from: com.oplus.aiunit.vision.n4d$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0344a implements SettingsCallback {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ n4d f7433a;
            public final /* synthetic */ a b;

            /* compiled from: MosaicAIUnitPrivacyInterceptor.kt */
            /* renamed from: com.oplus.aiunit.vision.n4d$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0345a extends Lambda implements Function0<Unit> {
                final /* synthetic */ n4d this$0;
                final /* synthetic */ a this$1;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0345a(n4d n4d, a aVar) {
                    super(0);
                    this.this$0 = n4d;
                    this.this$1 = aVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    z2a z2a = this.this$0.b;
                    if (z2a != null) {
                        this.this$1.getClass();
                        z2a.a(10);
                    }
                }
            }

            /* compiled from: MosaicAIUnitPrivacyInterceptor.kt */
            /* renamed from: com.oplus.aiunit.vision.n4d$a$a$b */
            /* loaded from: classes10.dex */
            public static final class b extends Lambda implements Function0<Unit> {
                final /* synthetic */ int $status;
                final /* synthetic */ n4d this$0;
                final /* synthetic */ a this$1;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(int i, n4d n4d, a aVar) {
                    super(0);
                    this.$status = i;
                    this.this$0 = n4d;
                    this.this$1 = aVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    if (this.$status == 1) {
                        n4d n4d = this.this$0;
                        a3a.a<D> aVar = n4d.f10877a;
                        if (aVar != 0) {
                            aVar.a(n4d.b, n4d.d);
                            return;
                        }
                        return;
                    }
                    z2a z2a = this.this$0.b;
                    if (z2a != null) {
                        this.this$1.getClass();
                        z2a.a(10);
                    }
                }
            }

            public C0344a(n4d n4d, a aVar) {
                this.f7433a = n4d;
                this.b = aVar;
            }

            @Override // com.oplus.aiunit.toolkits.callback.SettingsCallback
            public final void onError(int i) {
                kg8.o("MosaicAIUnitPrivacyInterceptor", "[onError] code:" + i, null);
                fw4.b(y41.f12395a, new C0345a(this.f7433a, this.b));
            }

            @Override // com.oplus.aiunit.toolkits.callback.SettingsCallback
            public final void onSwitch(int i) {
                kg8.e("MosaicAIUnitPrivacyInterceptor", "[onSwitch] status:" + i, null);
                fw4.b(y41.f12395a, new b(i, this.f7433a, this.b));
            }

            @Override // com.oplus.aiunit.toolkits.callback.SettingsCallback
            public final void onUI(int i) {
                sum.a("[onUI] status:", i, "MosaicAIUnitPrivacyInterceptor", null);
            }
        }

        public a(n4d n4d) {
            this.f7432a = n4d;
        }

        @Override // com.oplus.aiunit.vision.y2a
        public final void show() {
            n4d n4d = this.f7432a;
            AISettings.startPrivacyGuide(n4d.e, new C0344a(n4d, this), true);
        }

        @Override // com.oplus.aiunit.vision.y2a
        public final int type() {
            return 10;
        }

        @Override // com.oplus.aiunit.vision.y2a
        public final void dismiss() {
        }
    }
}
