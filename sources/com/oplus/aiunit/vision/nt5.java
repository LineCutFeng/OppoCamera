package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.download.ProcessResultCode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DownloadProcessor.kt */
/* loaded from: classes9.dex */
public final class nt5 extends u5i {
    public final Context c;
    public final a d;
    public final boolean e;
    public final s6i f;
    public final g3j g;
    public vt5 h;
    public final String i;

    /* compiled from: DownloadProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f7756a;
        public final String b;
        public final tt7 c;

        public a(tt7 tt7, String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "modelName");
            Intrinsics.checkNotNullParameter(tt7, "downloadFile");
            this.f7756a = str;
            this.b = str2;
            this.c = tt7;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f7756a, aVar.f7756a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = this.f7756a.hashCode() * 31;
            String str = this.b;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            return this.c.hashCode() + ((hashCode + i) * 31);
        }

        public final String toString() {
            return "DownloadInfo(modelName=" + this.f7756a + ", downloadUrl=" + this.b + ", downloadFile=" + this.c + ')';
        }
    }

    /* compiled from: DownloadProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ nt5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(nt5 nt5) {
            super(0);
            this.this$0 = nt5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onProcess, downloadInfo=" + this.this$0.d;
        }
    }

    /* compiled from: DownloadProcessor.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.download.processor.DownloadProcessor$onProcess$2", f = "DownloadProcessor.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super c5i>, Object> {
        int label;
        final /* synthetic */ nt5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(nt5 nt5, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = nt5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer num;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                nt5 nt5 = this.this$0;
                this.label = 1;
                nt5.getClass();
                SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
                Context context = nt5.c;
                a aVar = nt5.d;
                String str2 = aVar.b;
                tt7 tt7 = aVar.c;
                s6i s6i = nt5.f;
                vt5 vt5 = new vt5(s6i, str2, new ot5(safeContinuation), tt7, context, s6i);
                ihd.c().a(vt5);
                nt5.h = vt5;
                obj = safeContinuation.getOrThrow();
                if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pyi pyi = (pyi) obj;
            String c = this.this$0.c();
            StringBuilder sb = new StringBuilder("onProcess, response=");
            if (pyi != null) {
                num = Boxing.boxInt(pyi.a());
            } else {
                num = null;
            }
            sb.append(num);
            sb.append(", msg=");
            if (pyi != null) {
                str = pyi.b();
            } else {
                str = null;
            }
            zr2.e(sb, str, c, null);
            if (pyi == null || pyi.a() != 0) {
                return new c5i(ProcessResultCode.FAIL_DOWNLOAD_RESULT_ERROR);
            }
            return new c5i(ProcessResultCode.SUCCESS);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super c5i> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ nt5(Context context, a aVar, boolean z, s6i s6i, b4j b4j, String str) {
        this(context, aVar, z, s6i, null, b4j, str);
    }

    @Override // com.oplus.aiunit.vision.u5i
    public final void a() {
        vt5 vt5 = this.h;
        if (vt5 != null) {
            vt5.a(true);
        }
    }

    @Override // com.oplus.aiunit.vision.u5i
    public final String b() {
        return this.i;
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00ad  */
    @Override // com.oplus.aiunit.vision.u5i
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.c5i d() {
        /*
        // Method dump skipped, instructions count: 244
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nt5.d():com.oplus.aiunit.vision.c5i");
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nt5(Context context, a aVar, boolean z, s6i s6i, g3j g3j, b4j b4j, String str) {
        super(str, b4j);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "downloadInfo");
        Intrinsics.checkNotNullParameter(s6i, "progressListener");
        Intrinsics.checkNotNullParameter(b4j, "resultListener");
        Intrinsics.checkNotNullParameter(str, "businessName");
        this.c = context;
        this.d = aVar;
        this.e = z;
        this.f = s6i;
        this.g = g3j;
        this.i = "DownloadProcessor";
    }
}
