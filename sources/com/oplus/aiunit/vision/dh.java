package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import com.oplus.aiunit.download.api.AIDownload;
import com.oplus.aiunit.download.api.CustomTerms;
import com.oplus.aiunit.download.api.DownloadRequest;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.aiunit.vision.do4;
import com.oplus.aiunit.vision.uh;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.searchpage.SearchActivity;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AIUnitDownloadAbility.kt */
@SourceDebugExtension({"SMAP\nAIUnitDownloadAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIUnitDownloadAbility.kt\ncom/oplus/gallery/framework/abilities/download/AIUnitDownloadAbility\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,452:1\n1855#2,2:453\n187#3,3:455\n1#4:458\n*S KotlinDebug\n*F\n+ 1 AIUnitDownloadAbility.kt\ncom/oplus/gallery/framework/abilities/download/AIUnitDownloadAbility\n*L\n116#1:453,2\n223#1:455,3\n*E\n"})
/* loaded from: classes9.dex */
public final class dh extends fl implements w1a {
    public h7a c;
    public yla d;
    public final dh b = this;
    public final Lazy e = LazyKt.lazy(c.INSTANCE);
    public final LinkedHashSet f = new LinkedHashSet();
    public final ch g = new ch(this);

    /* compiled from: AIUnitDownloadAbility.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.download.AIUnitDownloadAbility$aiunitConfigAvailableListener$1$1", f = "AIUnitDownloadAbility.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nAIUnitDownloadAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIUnitDownloadAbility.kt\ncom/oplus/gallery/framework/abilities/download/AIUnitDownloadAbility$aiunitConfigAvailableListener$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,452:1\n1855#2,2:453\n*S KotlinDebug\n*F\n+ 1 AIUnitDownloadAbility.kt\ncom/oplus/gallery/framework/abilities/download/AIUnitDownloadAbility$aiunitConfigAvailableListener$1$1\n*L\n92#1:453,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $delayTime;
        final /* synthetic */ boolean $isAvailable;
        int label;
        final /* synthetic */ dh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, dh dhVar, boolean z, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$delayTime = j;
            this.this$0 = dhVar;
            this.$isAvailable = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$delayTime, this.this$0, this.$isAvailable, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = this.$delayTime;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dh dhVar = this.this$0;
            LinkedHashSet linkedHashSet = dhVar.f;
            boolean z2 = this.$isAvailable;
            synchronized (linkedHashSet) {
                for (Function1 function1 : dhVar.f) {
                    if (z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    function1.invoke(Boxing.boxBoolean(z));
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AIUnitDownloadAbility.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.download.AIUnitDownloadAbility$download$1$4", f = "AIUnitDownloadAbility.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ jh $listener;
        final /* synthetic */ x1a $pluginState;
        final /* synthetic */ DownloadRequest $this_apply;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ dh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(dh dhVar, x1a x1a, Context context, DownloadRequest downloadRequest, jh jhVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = dhVar;
            this.$pluginState = x1a;
            this.$context = context;
            this.$this_apply = downloadRequest;
            this.$listener = jhVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.this$0, this.$pluginState, this.$context, this.$this_apply, this.$listener, continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Set<String> a1 = this.this$0.a1();
                dh dhVar = this.this$0;
                x1a x1a = this.$pluginState;
                synchronized (a1) {
                    dhVar.a1().add(x1a.g().a());
                }
                Context context = this.$context;
                DownloadRequest downloadRequest = this.$this_apply;
                try {
                    Result.Companion companion = Result.Companion;
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    AIDownload.start(applicationContext, downloadRequest);
                    obj2 = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                jh jhVar = this.$listener;
                Throwable r4 = Result.m102exceptionOrNullimpl(obj2);
                if (r4 != null) {
                    kg8.l("AIUnitDownloadAbility", 3, "AIDownload [download] error", r4);
                    if (jhVar != null) {
                        jhVar.onFail(-1);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AIUnitDownloadAbility.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Set<String>> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Set<String> invoke() {
            return new LinkedHashSet();
        }
    }

    @Override // com.oplus.aiunit.vision.w1a
    public final void B7(Application application) {
        Intrinsics.checkNotNullParameter(application, "context");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new ih(this, application, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        AppAbilityBrokerImpl appAbilityBrokerImpl = (AppAbilityBrokerImpl) z1a;
        this.c = (h7a) appAbilityBrokerImpl.c(m7a.class);
        this.d = (yla) appAbilityBrokerImpl.c(yla.class);
    }

    @Override // com.oplus.aiunit.vision.w1a
    public final void O1(Application application, do4.c cVar) {
        h7a h7a;
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(cVar, "listener");
        synchronized (this.f) {
            if (this.f.isEmpty() && (h7a = this.c) != null) {
                h7a.Y7("is_aiunit_config_available", this.g);
            }
            this.f.add(cVar);
        }
    }

    public final void Y0(Context context, x1a x1a, kh khVar, boolean z, boolean z2, jh jhVar) {
        boolean z3;
        eh ehVar;
        String str;
        String str2;
        String str3;
        DownloadRequest downloadRequest = new DownloadRequest();
        String c2 = x1a.g().c();
        if (c2 != null) {
            downloadRequest.setSceneName(c2);
        }
        String b2 = x1a.g().b();
        if (b2 != null) {
            downloadRequest.setDetectName(b2);
        }
        List<String> d = x1a.g().d();
        if (d != null) {
            downloadRequest.setDetectNames(new ArrayList<>(d));
        }
        boolean booleanValue = x1a.c().invoke().booleanValue();
        if (khVar != null) {
            CustomTerms customTerms = new CustomTerms();
            customTerms.setTitle(String.valueOf(context.getString(khVar.f6307a)));
            if (booleanValue) {
                str = String.valueOf(context.getString(khVar.b));
            } else {
                str = String.valueOf(context.getString(khVar.c));
            }
            customTerms.setDescription(str);
            customTerms.setDownloadRetry(String.valueOf(context.getString(khVar.d)));
            customTerms.setInstallRetry(String.valueOf(context.getString(khVar.e)));
            if (booleanValue) {
                str2 = String.valueOf(context.getString(khVar.f));
            } else {
                str2 = String.valueOf(context.getString(khVar.g));
            }
            customTerms.setDownloading(str2);
            if (booleanValue) {
                str3 = String.valueOf(context.getString(khVar.h));
            } else {
                str3 = String.valueOf(context.getString(khVar.i));
            }
            customTerms.setComplete(str3);
            downloadRequest.setTerms(customTerms);
        }
        downloadRequest.setEnableProgressUI(z);
        downloadRequest.setEnableProgressCallback(true);
        if (!z || z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        downloadRequest.setSkipConfirmUI(z3);
        downloadRequest.setSilence(true ^ z);
        if (jhVar != null) {
            ehVar = new eh(jhVar, this, context, booleanValue);
        } else {
            ehVar = null;
        }
        downloadRequest.setDownloadListener(ehVar);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new b(this, x1a, context, downloadRequest, jhVar, null), 2, null);
    }

    public final Set<String> a1() {
        return (Set) this.e.getValue();
    }

    @Override // com.oplus.aiunit.vision.w1a
    public final void d2(String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "pluginName");
        try {
            Result.Companion companion = Result.Companion;
            synchronized (a1()) {
                a1().remove(str);
            }
            AIDownload.removeOnly(str);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.l("AIUnitDownloadAbility", 3, "AIDownload [unregisterListener] error", r2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:46:0x0105 A[SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.w1a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i2(android.app.Application r13) {
        /*
        // Method dump skipped, instructions count: 278
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dh.i2(android.app.Application):void");
    }

    @Override // com.oplus.aiunit.vision.w1a
    public final void j7(do4.c cVar) {
        h7a h7a;
        Intrinsics.checkNotNullParameter(cVar, "listener");
        synchronized (this.f) {
            this.f.remove(cVar);
        }
        if (this.f.isEmpty() && (h7a = this.c) != null) {
            h7a.i8("is_aiunit_config_available", this.g);
        }
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.w1a
    public final void o6(Application application, String str, s5b s5b) {
        Object obj;
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(str, "pluginName");
        Intrinsics.checkNotNullParameter(s5b, Constants.METHOD_CALLBACK);
        try {
            Result.Companion companion = Result.Companion;
            AIDownload.queryByName$default(application, str, new fh(s5b), 0, false, 16, null);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj);
        if (r7 != null) {
            kg8.l("AIUnitDownloadAbility", 3, "AIDownload [queryDownloadState] error", r7);
            s5b.invoke((s5b) 0, (int) 0);
        }
    }

    public final boolean q1() {
        Boolean l6;
        h7a h7a = this.c;
        if (h7a == null || (l6 = h7a.l6("is_aiunit_config_available", true)) == null) {
            return true;
        }
        return l6.booleanValue();
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void s(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.s(z1a, a2a);
        h7a h7a = this.c;
        if (h7a != null) {
            h7a.i8("is_aiunit_config_available", this.g);
        }
        h7a h7a2 = this.c;
        if (h7a2 != null) {
            h7a2.close();
        }
        this.c = null;
        yla yla = this.d;
        if (yla != null) {
            yla.close();
        }
        this.d = null;
        if (!a1().isEmpty()) {
            synchronized (a1()) {
                try {
                    Result.Companion companion = Result.Companion;
                    for (String str : a1()) {
                        AIDownload.removeOnly(str);
                    }
                    Throwable r2 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
                    if (r2 != null) {
                        kg8.l("AIUnitDownloadAbility", 3, "[onUnload] removeOnly error", r2);
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.w1a
    public final void s3(SearchActivity searchActivity, eij eij) {
        Object obj;
        Intrinsics.checkNotNullParameter(searchActivity, "context");
        Intrinsics.checkNotNullParameter("ai_caption", "pluginName");
        Intrinsics.checkNotNullParameter(eij, Constants.METHOD_CALLBACK);
        try {
            Result.Companion companion = Result.Companion;
            AIDownload.queryByName(searchActivity, "ai_caption", new gh(eij), 0, true);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.l("AIUnitDownloadAbility", 3, "AIDownload [queryDownloadState] error", r4);
            eij.invoke("", 0, 0L, 0L);
        }
    }

    @Override // com.oplus.aiunit.vision.w1a
    public final void s6(Context context, x1a x1a, kh khVar, boolean z, boolean z2, uh.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(x1a, "pluginState");
        if (z || q1()) {
            Y0(context, x1a, khVar, z, z2, aVar);
        } else {
            AISettings.requestConfigurationUpdate(context, new hh(this, context, x1a, khVar, z, z2, aVar));
        }
    }

    @Override // com.oplus.aiunit.vision.w1a
    public final void x7(Context context, String str, jh jhVar) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "pluginName");
        Intrinsics.checkNotNullParameter(jhVar, "listener");
        eh ehVar = new eh(jhVar, this, context, false);
        try {
            Result.Companion companion = Result.Companion;
            synchronized (a1()) {
                a1().add(str);
            }
            AIDownload.register(context, str, ehVar);
            AIDownload.queryByName$default(context, str, ehVar, 0, false, 16, null);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r8 = Result.m102exceptionOrNullimpl(obj);
        if (r8 != null) {
            kg8.l("AIUnitDownloadAbility", 3, "AIDownload [registerListener] error", r8);
            jhVar.onFail(-1);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
