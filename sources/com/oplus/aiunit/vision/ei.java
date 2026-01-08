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

/* compiled from: AIUnitPrivacyInterceptor.kt */
/* loaded from: classes8.dex */
public final class ei extends um1<Bundle> {
    public final Context e;

    /* compiled from: AIUnitPrivacyInterceptor.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isIntercept;
        final /* synthetic */ int $state;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, int i) {
            super(0);
            this.$isIntercept = z;
            this.$state = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[shouldIntercept] isIntercept:" + this.$isIntercept + ", state:" + this.$state;
        }
    }

    public ei(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = context;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        boolean z = false;
        int f = bq4.f("ai_eliminate_detect_state", 0);
        if (f == 907 || f == 906) {
            z = true;
        }
        kg8.i("AIUnitPrivacyInterceptor", new b(z, f), 2);
        return z;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        return new a(this);
    }

    /* compiled from: AIUnitPrivacyInterceptor.kt */
    /* loaded from: classes8.dex */
    public static final class a implements y2a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ei f3697a;

        /* compiled from: AIUnitPrivacyInterceptor.kt */
        /* renamed from: com.oplus.aiunit.vision.ei$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0166a implements SettingsCallback {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ei f3698a;
            public final /* synthetic */ a b;

            /* compiled from: AIUnitPrivacyInterceptor.kt */
            /* renamed from: com.oplus.aiunit.vision.ei$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0167a extends Lambda implements Function0<Unit> {
                final /* synthetic */ ei this$0;
                final /* synthetic */ a this$1;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0167a(ei eiVar, a aVar) {
                    super(0);
                    this.this$0 = eiVar;
                    this.this$1 = aVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    z2a z2a = this.this$0.b;
                    if (z2a != null) {
                        this.this$1.getClass();
                        z2a.a(-1);
                    }
                }
            }

            /* compiled from: AIUnitPrivacyInterceptor.kt */
            /* renamed from: com.oplus.aiunit.vision.ei$a$a$b */
            /* loaded from: classes8.dex */
            public static final class b extends Lambda implements Function0<Unit> {
                final /* synthetic */ int $status;
                final /* synthetic */ ei this$0;
                final /* synthetic */ a this$1;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(int i, ei eiVar, a aVar) {
                    super(0);
                    this.$status = i;
                    this.this$0 = eiVar;
                    this.this$1 = aVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    if (this.$status == 1) {
                        ei eiVar = this.this$0;
                        a3a.a<D> aVar = eiVar.f10877a;
                        if (aVar != 0) {
                            aVar.a(eiVar.b, eiVar.d);
                            return;
                        }
                        return;
                    }
                    z2a z2a = this.this$0.b;
                    if (z2a != null) {
                        this.this$1.getClass();
                        z2a.a(-1);
                    }
                }
            }

            public C0166a(ei eiVar, a aVar) {
                this.f3698a = eiVar;
                this.b = aVar;
            }

            @Override // com.oplus.aiunit.toolkits.callback.SettingsCallback
            public final void onError(int i) {
                kg8.o("AIUnitPrivacyInterceptor", "[onError] code:" + i, null);
                fw4.b(y41.f12395a, new C0167a(this.f3698a, this.b));
            }

            @Override // com.oplus.aiunit.toolkits.callback.SettingsCallback
            public final void onSwitch(int i) {
                kg8.e("AIUnitPrivacyInterceptor", "[onSwitch] status:" + i, null);
                fw4.b(y41.f12395a, new b(i, this.f3698a, this.b));
            }

            @Override // com.oplus.aiunit.toolkits.callback.SettingsCallback
            public final void onUI(int i) {
                sum.a("[onUI] status:", i, "AIUnitPrivacyInterceptor", null);
            }
        }

        public a(ei eiVar) {
            this.f3697a = eiVar;
        }

        @Override // com.oplus.aiunit.vision.y2a
        public final void show() {
            ei eiVar = this.f3697a;
            AISettings.startPrivacyGuide(eiVar.e, new C0166a(eiVar, this), true);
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
