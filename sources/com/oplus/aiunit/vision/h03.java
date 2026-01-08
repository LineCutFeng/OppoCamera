package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.aicaption.AICaptionClient;
import com.oplus.aiunit.core.callback.AICallback;
import com.oplus.aiunit.core.data.AIConfig;
import com.oplus.channel.client.utils.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.codec.language.Soundex;
import org.json.JSONObject;

/* compiled from: CaptionAbilityImpl.kt */
@SourceDebugExtension({"SMAP\nCaptionAbilityImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CaptionAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/search/caption/CaptionAbilityImpl\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,355:1\n26#2:356\n26#2:357\n1490#3:358\n1520#3,3:359\n1523#3,3:369\n372#4,7:362\n*S KotlinDebug\n*F\n+ 1 CaptionAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/search/caption/CaptionAbilityImpl\n*L\n247#1:356\n260#1:357\n270#1:358\n270#1:359,3\n270#1:369,3\n270#1:362,7\n*E\n"})
/* loaded from: classes9.dex */
public final class h03 extends fl implements l5a {
    public final Context b;
    public boolean c;
    public n5a g;
    public final h03 d = this;
    public final Lazy e = LazyKt.lazy(new b(this));
    public final Lazy f = LazyKt.lazy(new c(this));
    public String h = "";
    public final a i = new a();
    public final String j = Thread.currentThread().getId() + Soundex.SILENT_MARKER + Thread.currentThread().getName();

    /* compiled from: CaptionAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a implements AICallback {

        /* compiled from: CaptionAbilityImpl.kt */
        /* renamed from: com.oplus.aiunit.vision.h03$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0223a extends Lambda implements Function0<String> {
            final /* synthetic */ String $detectName;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0223a(String str) {
                super(0);
                this.$detectName = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "CaptionAbilityImpl onAllDestroy detectName:" + this.$detectName;
            }
        }

        /* compiled from: CaptionAbilityImpl.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ String $detectName;
            final /* synthetic */ int $err;
            final /* synthetic */ String $msg;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, int i, String str2) {
                super(0);
                this.$detectName = str;
                this.$err = i;
                this.$msg = str2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "CaptionAbilityImpl onAllFail detectName:" + this.$detectName + ", err:" + this.$err + ", msg:" + this.$msg;
            }
        }

        /* compiled from: CaptionAbilityImpl.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ AIConfig $config;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(AIConfig aIConfig) {
                super(0);
                this.$config = aIConfig;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "CaptionAbilityImpl onOneDestroy config:" + this.$config;
            }
        }

        /* compiled from: CaptionAbilityImpl.kt */
        /* loaded from: classes9.dex */
        public static final class d extends Lambda implements Function0<String> {
            final /* synthetic */ AIConfig $config;
            final /* synthetic */ int $err;
            final /* synthetic */ String $msg;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(AIConfig aIConfig, int i, String str) {
                super(0);
                this.$config = aIConfig;
                this.$err = i;
                this.$msg = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "CaptionAbilityImpl onOneFail config:" + this.$config + ", err:" + this.$err + ", msg:" + this.$msg;
            }
        }

        /* compiled from: CaptionAbilityImpl.kt */
        /* loaded from: classes9.dex */
        public static final class e extends Lambda implements Function0<String> {
            final /* synthetic */ AIConfig $config;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(AIConfig aIConfig) {
                super(0);
                this.$config = aIConfig;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "CaptionAbilityImpl onStart config:" + this.$config;
            }
        }

        @Override // com.oplus.aiunit.core.callback.DetectStateCallback
        public final void onAllDestroy(String str) {
            Intrinsics.checkNotNullParameter(str, "detectName");
            kg8.c("Search.CaptionAbilityImpl", 3, new C0223a(str));
        }

        @Override // com.oplus.aiunit.core.callback.DetectStateCallback
        public final void onAllFail(String str, int i, String str2) {
            Intrinsics.checkNotNullParameter(str, "detectName");
            kg8.c("Search.CaptionAbilityImpl", 3, new b(str, i, str2));
        }

        @Override // com.oplus.aiunit.core.callback.DetectStateCallback
        @Deprecated(message = "replace with onDestroy(detectName)")
        public final void onDestroy() {
            AICallback.DefaultImpls.onDestroy(this);
        }

        @Override // com.oplus.aiunit.core.callback.DetectStateCallback
        @Deprecated(message = "replace with onFail(detectName, err, msg)")
        public final void onFail(int i, String str) {
            AICallback.DefaultImpls.onFail(this, i, str);
        }

        @Override // com.oplus.aiunit.core.callback.DetectStateCallback
        public final void onOneDestroy(AIConfig aIConfig) {
            Intrinsics.checkNotNullParameter(aIConfig, "config");
            kg8.c("Search.CaptionAbilityImpl", 3, new c(aIConfig));
        }

        @Override // com.oplus.aiunit.core.callback.DetectStateCallback
        public final void onOneFail(AIConfig aIConfig, int i, String str) {
            Intrinsics.checkNotNullParameter(aIConfig, "config");
            kg8.c("Search.CaptionAbilityImpl", 3, new d(aIConfig, i, str));
        }

        @Override // com.oplus.aiunit.core.callback.AICallback, com.oplus.aiunit.core.callback.ConnectionCallback
        public final void onServiceConnect() {
            AICallback.DefaultImpls.onServiceConnect(this);
        }

        @Override // com.oplus.aiunit.core.callback.AICallback, com.oplus.aiunit.core.callback.ConnectionCallback
        public final void onServiceConnectFailed(int i) {
            AICallback.DefaultImpls.onServiceConnectFailed(this, i);
        }

        @Override // com.oplus.aiunit.core.callback.DetectStateCallback
        public final void onStart() {
            AICallback.DefaultImpls.onStart(this);
        }

        @Override // com.oplus.aiunit.core.callback.DetectStateCallback
        public final void onStart(AIConfig aIConfig) {
            Intrinsics.checkNotNullParameter(aIConfig, "config");
            kg8.c("Search.CaptionAbilityImpl", 3, new e(aIConfig));
        }
    }

    /* compiled from: CaptionAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<AICaptionClient> {
        final /* synthetic */ h03 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(h03 h03) {
            super(0);
            this.this$0 = h03;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AICaptionClient invoke() {
            return new AICaptionClient(this.this$0.b);
        }
    }

    /* compiled from: CaptionAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ h03 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(h03 h03) {
            super(0);
            this.this$0 = h03;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.Y0().getVersion();
        }
    }

    /* compiled from: CaptionAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initCaption, caption is not supported, return";
        }
    }

    /* compiled from: CaptionAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ h03 $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(h03 h03) {
            super(0);
            this.$this_runCatching = h03;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initCaption, captionVersion is invalid: " + this.$this_runCatching.y5() + ", return";
        }
    }

    /* compiled from: CaptionAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ h03 $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(h03 h03) {
            super(0);
            this.$this_runCatching = h03;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initCaption init successful, captionSdk:" + this.$this_runCatching.y5();
        }
    }

    /* compiled from: CaptionAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initCaption exception, " + this.$it;
        }
    }

    /* compiled from: CaptionAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ Boolean $result;
        final /* synthetic */ h03 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Boolean bool, h03 h03) {
            super(0);
            this.$result = bool;
            this.this$0 = h03;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initEmbeddingAbility, result:" + this.$result + ", thread = " + this.this$0.j + ", embeddingAbilityImpl:" + this.this$0.g;
        }
    }

    /* compiled from: CaptionAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ h03 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(h03 h03) {
            super(0);
            this.this$0 = h03;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "processCaptions, thread = " + this.this$0.j + ", captionClient = " + this.this$0.Y0();
        }
    }

    /* compiled from: CaptionAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "processCaptions exception, " + this.$it;
        }
    }

    /* compiled from: CaptionAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "searchByEmbedding, embeddingAbilityImpl is null";
        }
    }

    /* compiled from: CaptionAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "searchByEmbedding, result is null";
        }
    }

    /* compiled from: CaptionAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ String $query;
        final /* synthetic */ skj $result;
        final /* synthetic */ h03 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, h03 h03, skj skj) {
            super(0);
            this.$query = str;
            this.this$0 = h03;
            this.$result = skj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "searchByEmbedding, query:" + this.$query + ", thread:" + this.this$0.j + ", original result:" + this.$result;
        }
    }

    public h03(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.l5a
    public final n5a G1() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.m5a
    public final Float Q() {
        n5a n5a = this.g;
        if (n5a != null) {
            return n5a.h();
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.l5a
    public final void T5(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.h = str;
    }

    @Override // com.oplus.aiunit.vision.m5a
    @WorkerThread
    public final synchronized r3j<String[]> X(String str) {
        int code;
        String msg;
        String[] data;
        Intrinsics.checkNotNullParameter(str, "data");
        kg8.c("Search.CaptionAbilityImpl", 3, new i(this));
        Result.Companion companion = Result.Companion;
        String jSONObject = new JSONObject().put("re_predict", 0).toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
        com.oplus.aiunit.aicaption.Result<String[]> process = Y0().process(str, jSONObject);
        Intrinsics.checkNotNullExpressionValue(process, "process(...)");
        code = process.getCode();
        msg = process.getMsg();
        Intrinsics.checkNotNullExpressionValue(msg, "getMsg(...)");
        data = process.getData();
        Intrinsics.checkNotNull(data);
        return new r3j<>(code, msg, data);
    }

    public final AICaptionClient Y0() {
        return (AICaptionClient) this.e.getValue();
    }

    @Override // com.oplus.aiunit.vision.l5a
    public final void g(boolean z) {
        this.c = z;
    }

    @Override // com.oplus.aiunit.vision.l5a
    public final synchronized List<Long> h0(List<d13> list) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(list, "list");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            String str = ((d13) obj).A;
            Object obj2 = linkedHashMap.get(str);
            if (obj2 == null) {
                obj2 = new ArrayList();
                linkedHashMap.put(str, obj2);
            }
            ((List) obj2).add(Long.valueOf(((d13) obj).f2950a));
        }
        n5a n5a = this.g;
        if (n5a == null || (arrayList = n5a.O4(linkedHashMap)) == null) {
            arrayList = new ArrayList();
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.l5a
    @WorkerThread
    public final synchronized boolean init() {
        try {
            Result.Companion companion = Result.Companion;
            if (!Y0().checkSupported()) {
                kg8.s("Search.CaptionAbilityImpl", 3, null, d.INSTANCE, 4);
                return false;
            }
            if (y5() != null && !Intrinsics.areEqual(y5(), "")) {
                a aVar = this.i;
                Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
                Y0().add(aVar);
                kg8.c("Search.CaptionAbilityImpl", 3, new f(this));
                return true;
            }
            kg8.s("Search.CaptionAbilityImpl", 3, null, new e(this), 4);
            return false;
        } catch (Throwable th) {
            try {
                Result.Companion companion2 = Result.Companion;
                Throwable r4 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(ResultKt.createFailure(th)));
                if (r4 != null) {
                    kg8.s("Search.CaptionAbilityImpl", 3, null, new g(r4), 4);
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.l5a
    public final boolean isDownloading() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.m5a
    public final boolean m() {
        Boolean bool;
        n5a n5a = this.g;
        if (n5a != null) {
            bool = Boolean.valueOf(n5a.init());
        } else {
            bool = null;
        }
        kg8.c("Search.CaptionAbilityImpl", 3, new h(bool, this));
        return Intrinsics.areEqual(bool, Boolean.TRUE);
    }

    @Override // com.oplus.aiunit.vision.m5a
    public final skj n(String str) {
        skj skj;
        n5a n5a = this.g;
        if (n5a == null) {
            kg8.s("Search.CaptionAbilityImpl", 3, null, k.INSTANCE, 4);
            return null;
        }
        if (str != null) {
            skj = n5a.k(str);
        } else {
            skj = null;
        }
        if (skj == null) {
            kg8.c("Search.CaptionAbilityImpl", 3, l.INSTANCE);
            return null;
        }
        kg8.c("Search.CaptionAbilityImpl", 3, new m(str, this, skj));
        return skj;
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.l5a
    public final void r5(n5a n5a) {
        this.g = n5a;
    }

    @Override // com.oplus.aiunit.vision.l5a
    public final String r6() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.l5a
    @WorkerThread
    public final synchronized void release() {
        try {
            n5a n5a = this.g;
            if (n5a != null) {
                n5a.release();
            }
            Y0().stopAndClear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.l5a
    public final String y5() {
        return (String) this.f.getValue();
    }

    @Override // com.oplus.aiunit.vision.l5a, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // com.oplus.aiunit.vision.m5a
    public final void t0() {
    }
}
