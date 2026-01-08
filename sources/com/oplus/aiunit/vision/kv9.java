package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.health.classify.ClassifyClient;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HealthClassifyClientApi.kt */
@SourceDebugExtension({"SMAP\nHealthClassifyClientApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthClassifyClientApi.kt\ncom/oplus/gallery/foundation/ai/health/HealthClassifyClientApi\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1549#2:93\n1620#2,3:94\n1549#2:97\n1620#2,3:98\n1#3:101\n*S KotlinDebug\n*F\n+ 1 HealthClassifyClientApi.kt\ncom/oplus/gallery/foundation/ai/health/HealthClassifyClientApi\n*L\n67#1:93\n67#1:94,3\n68#1:97\n68#1:98,3\n*E\n"})
/* loaded from: classes9.dex */
public final class kv9 {

    /* renamed from: a  reason: collision with root package name */
    public ClassifyClient f6483a;
    public final String b;

    /* compiled from: HealthClassifyClientApi.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ kv9 $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(kv9 kv9) {
            super(0);
            this.$this_runCatching = kv9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "current runs HealthClassifyClient version is: " + this.$this_runCatching.b;
        }
    }

    /* compiled from: HealthClassifyClientApi.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "HealthClassifyClient init failed: " + this.$it;
        }
    }

    public kv9(Context context) {
        Object obj;
        Long l;
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = "";
        try {
            Result.Companion companion = Result.Companion;
            ClassifyClient classifyClient = new ClassifyClient(context);
            this.f6483a = classifyClient;
            classifyClient.start();
            ClassifyClient classifyClient2 = this.f6483a;
            if (classifyClient2 != null) {
                l = Long.valueOf(classifyClient2.getModelVersion());
            } else {
                l = null;
            }
            this.b = String.valueOf(l);
            kg8.c("HealthClassifyClientApi", 3, new a(this));
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            kg8.s("HealthClassifyClientApi", 3, null, new b(r5), 4);
        }
    }
}
