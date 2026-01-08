package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.download.api.AIDownload;
import com.oplus.aiunit.download.api.CustomTerms;
import com.oplus.aiunit.download.api.DownloadRequest;
import com.oplus.aiunit.download.core.DownloadInfo;
import com.oplus.aiunit.download.core.DownloadListener;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: BaseModelUpdater.kt */
@Deprecated(message = "此模型下载器已废弃，迁移到IAIUnitDownloadAbility", replaceWith = @ReplaceWith(expression = "IAIUnitDownloadAbility, AIUnitModelDownloadInterceptor", imports = {}))
/* loaded from: classes8.dex */
public abstract class cs1 implements DownloadListener {

    /* renamed from: a  reason: collision with root package name */
    public Context f2967a;
    public boolean b;
    public Function0<Unit> c;
    public Function1<? super Integer, Unit> d;
    public p3d e;
    public boolean f;

    /* compiled from: BaseModelUpdater.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.aiunitdownload.BaseModelUpdater$start$1", f = "BaseModelUpdater.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ DownloadRequest $request;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, DownloadRequest downloadRequest, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$request = downloadRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$context, this.$request, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Context applicationContext = this.$context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                AIDownload.start(applicationContext, this.$request);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public abstract CustomTerms a(Context context, boolean z);

    public abstract String b();

    public abstract String c();

    public abstract String d();

    public final void e(Context context, boolean z, Function0<Unit> function0, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        String d = d();
        kg8.e(d, "[start] start download,isUpdate:" + z, null);
        this.f2967a = context.getApplicationContext();
        this.b = z;
        this.c = function0;
        this.d = function1;
        DownloadRequest downloadRequest = new DownloadRequest();
        downloadRequest.setSceneName(c());
        downloadRequest.setDetectName(b());
        downloadRequest.setTerms(a(context, z));
        downloadRequest.setEnableProgressUI(true);
        downloadRequest.setEnableProgressCallback(true);
        downloadRequest.setDownloadListener(this);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new a(context, downloadRequest, null), 3, null);
    }

    public abstract void f(Context context);

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onCancel() {
        kg8.e(d(), "[onCancel],download is calling cancel", null);
        this.f = false;
        p3d p3d = this.e;
        if (p3d != null) {
            p3d.f();
        }
    }

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onFail(int i) {
        Function0<Unit> function0;
        sum.a("[onFail],code is ", i, d(), null);
        Context context = this.f2967a;
        if (context != null) {
            f(context);
        }
        this.f = false;
        if (i == 110) {
            p3d p3d = this.e;
            if (p3d != null) {
                p3d.c();
            }
        } else if (i == 116) {
            Function1<? super Integer, Unit> function1 = this.d;
            if (function1 != null) {
                function1.invoke(1);
            }
        } else if (i == 123) {
            p3d p3d2 = this.e;
            if (p3d2 != null) {
                p3d2.b();
            }
        } else if (i == 119 || i == 120) {
            p3d p3d3 = this.e;
            if (p3d3 != null) {
                p3d3.f();
            }
        } else {
            p3d p3d4 = this.e;
            if (p3d4 != null) {
                p3d4.c();
            }
        }
        if (!this.b) {
            return;
        }
        if ((i == 119 || i == 120) && (function0 = this.c) != null) {
            function0.invoke();
        }
    }

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onInstall() {
        kg8.e(d(), "[onInstall]", null);
        p3d p3d = this.e;
        if (p3d != null) {
            p3d.e();
        }
    }

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onPrepare(long j, long j2) {
        db1.a("[onPrepare],download is calling, fullSize", j, d(), null);
        this.f = true;
        p3d p3d = this.e;
        if (p3d != null) {
            p3d.d(0, 1);
        }
    }

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onProgress(long j, long j2, long j3) {
        p3d p3d = this.e;
        if (p3d != null) {
            p3d.d(j2, j);
        }
    }

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onQuery(DownloadInfo downloadInfo) {
        DownloadListener.DefaultImpls.onQuery(this, downloadInfo);
    }

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onStart(long j, long j2) {
        kg8.e(d(), "[onStart],download is calling start", null);
        this.f = true;
    }

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onSuccess(long j, long j2, boolean z) {
        String d = d();
        StringBuilder a2 = gq.a("[onSuccess] fullSize:", j, ", downloadSize:");
        a2.append(j2);
        a2.append(", fromBreakpoint:");
        a2.append(z);
        kg8.e(d, a2.toString(), null);
        this.f = false;
        Context context = this.f2967a;
        if (context != null) {
            f(context);
        }
        p3d p3d = this.e;
        if (p3d != null) {
            p3d.a();
        }
        Function1<? super Integer, Unit> function1 = this.d;
        if (function1 != null) {
            function1.invoke(0);
        }
    }
}
