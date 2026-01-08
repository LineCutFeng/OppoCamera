package com.oplus.aiunit.vision;

import android.app.Application;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AvContext.kt */
/* loaded from: classes9.dex */
public final class ah1 {

    /* renamed from: a  reason: collision with root package name */
    public final Application f1927a;
    public boolean b;
    public Function2<? super Integer, ? super String, Unit> c = e.INSTANCE;
    public final LinkedHashMap d = new LinkedHashMap();
    public final ssd<di1> e = new ssd<>(new c(this));
    public final ssd<wg1> f = new ssd<>(new a(this));
    public final ssd<fh1> g = new ssd<>(new b(this));
    public final ssd<vi1> h = new ssd<>(new d(this));

    /* compiled from: AvContext.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function2<Integer, String, Unit> {
        final /* synthetic */ ah1 this$0;

        /* compiled from: AvContext.kt */
        /* renamed from: com.oplus.aiunit.vision.ah1$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0091a extends Lambda implements Function0<String> {
            final /* synthetic */ int $requestCode;
            final /* synthetic */ String $sinkDescriptionKey;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0091a(int i, String str) {
                super(0);
                this.$requestCode = i;
                this.$sinkDescriptionKey = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "activeClips change , notifyTrackTopologyChangedCallback requestCode = " + this.$requestCode + " sinkDescriptionKey = " + this.$sinkDescriptionKey;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ah1 ah1) {
            super(2);
            this.this$0 = ah1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
            invoke(num.intValue(), str);
            return Unit.INSTANCE;
        }

        public final void invoke(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "sinkDescriptionKey");
            f96.a(kg8.f6299a, "AvContext", new C0091a(i, str));
            ah1.a(this.this$0, i, str);
        }
    }

    /* compiled from: AvContext.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function2<Integer, String, Unit> {
        final /* synthetic */ ah1 this$0;

        /* compiled from: AvContext.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $requestCode;
            final /* synthetic */ String $sinkDescriptionKey;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, String str) {
                super(0);
                this.$requestCode = i;
                this.$sinkDescriptionKey = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "activeEffectUsages change , notifyTrackTopologyChangedCallback requestCode = " + this.$requestCode + " sinkDescriptionKey = " + this.$sinkDescriptionKey;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ah1 ah1) {
            super(2);
            this.this$0 = ah1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
            invoke(num.intValue(), str);
            return Unit.INSTANCE;
        }

        public final void invoke(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "sinkDescriptionKey");
            f96.a(kg8.f6299a, "AvContext", new a(i, str));
            ah1.a(this.this$0, i, str);
        }
    }

    /* compiled from: AvContext.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function2<Integer, String, Unit> {
        final /* synthetic */ ah1 this$0;

        /* compiled from: AvContext.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $requestCode;
            final /* synthetic */ String $sinkDescriptionKey;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, String str) {
                super(0);
                this.$requestCode = i;
                this.$sinkDescriptionKey = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "activeTracks change , notifyTrackTopologyChangedCallback requestCode = " + this.$requestCode + " sinkDescriptionKey = " + this.$sinkDescriptionKey;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ah1 ah1) {
            super(2);
            this.this$0 = ah1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
            invoke(num.intValue(), str);
            return Unit.INSTANCE;
        }

        public final void invoke(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "sinkDescriptionKey");
            f96.a(kg8.f6299a, "AvContext", new a(i, str));
            ah1.a(this.this$0, i, str);
        }
    }

    /* compiled from: AvContext.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function2<Integer, String, Unit> {
        final /* synthetic */ ah1 this$0;

        /* compiled from: AvContext.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $requestCode;
            final /* synthetic */ String $sinkDescriptionKey;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, String str) {
                super(0);
                this.$requestCode = i;
                this.$sinkDescriptionKey = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "activeTransitionUsages change , notifyTrackTopologyChangedCallback requestCode = " + this.$requestCode + " sinkDescriptionKey = " + this.$sinkDescriptionKey;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(ah1 ah1) {
            super(2);
            this.this$0 = ah1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
            invoke(num.intValue(), str);
            return Unit.INSTANCE;
        }

        public final void invoke(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "sinkDescriptionKey");
            f96.a(kg8.f6299a, "AvContext", new a(i, str));
            ah1.a(this.this$0, i, str);
        }
    }

    /* compiled from: AvContext.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function2<Integer, String, Unit> {
        public static final e INSTANCE = new e();

        public e() {
            super(2);
        }

        public final void invoke(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "<anonymous parameter 1>");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
            invoke(num.intValue(), str);
            return Unit.INSTANCE;
        }
    }

    public ah1(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.f1927a = application;
    }

    public static final void a(ah1 ah1, int i, String str) {
        if (!ah1.b) {
            ah1.c.invoke(Integer.valueOf(i), str);
        }
    }
}
