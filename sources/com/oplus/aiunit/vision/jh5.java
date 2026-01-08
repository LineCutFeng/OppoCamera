package com.oplus.aiunit.vision;

import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.oplus.gallery.settingpage.dev.DevActivity;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DevActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.settingpage.dev.DevActivity$capture$1", f = "DevActivity.kt", i = {}, l = {60, 65}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class jh5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TextView $captureInfoTextView;
    final /* synthetic */ Button $jumpFileButton;
    int label;
    final /* synthetic */ DevActivity this$0;

    /* compiled from: DevActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.settingpage.dev.DevActivity$capture$1$1", f = "DevActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TextView $captureInfoTextView;
        final /* synthetic */ Button $jumpFileButton;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(TextView textView, Button button, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$captureInfoTextView = textView;
            this.$jumpFileButton = button;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$captureInfoTextView, this.$jumpFileButton, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$captureInfoTextView.setText("正在抓取，请稍后...");
                this.$jumpFileButton.setVisibility(8);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: DevActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.settingpage.dev.DevActivity$capture$1$2", f = "DevActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TextView $captureInfoTextView;
        final /* synthetic */ String $dest;
        final /* synthetic */ Button $jumpFileButton;
        int label;
        final /* synthetic */ DevActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(DevActivity devActivity, String str, TextView textView, Button button, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = devActivity;
            this.$dest = str;
            this.$captureInfoTextView = textView;
            this.$jumpFileButton = button;
        }

        public static final void invokeSuspend$lambda$0(DevActivity devActivity, String str, View view) {
            boolean z;
            int i = DevActivity.B;
            devActivity.getClass();
            boolean z2 = false;
            if (str == null || str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                try {
                    z2 = new File(str).exists();
                } catch (SecurityException unused) {
                }
            }
            if (z2) {
                Intent intent = new Intent();
                intent.setAction("oplus.intent.action.filemanager.BROWSER_FILE");
                intent.putExtra("CurrentDir", str);
                intent.putExtra("fromDetail", true);
                yt4.d(devActivity, intent);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, this.$dest, this.$captureInfoTextView, this.$jumpFileButton, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.A = false;
                if (this.$dest == null) {
                    this.$captureInfoTextView.setText("抓取失败");
                    this.$jumpFileButton.setVisibility(8);
                    return Unit.INSTANCE;
                }
                TextView textView = this.$captureInfoTextView;
                textView.setText("导出完成！\n存放在" + this.$dest);
                this.$jumpFileButton.setVisibility(0);
                this.$jumpFileButton.setOnClickListener(new f1f(2, this.this$0, this.$dest));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jh5(TextView textView, Button button, DevActivity devActivity, Continuation<? super jh5> continuation) {
        super(2, continuation);
        this.$captureInfoTextView = textView;
        this.$jumpFileButton = button;
        this.this$0 = devActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new jh5(this.$captureInfoTextView, this.$jumpFileButton, this.this$0, continuation);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v1, resolved type: com.oplus.aiunit.vision.tt7 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Can't wrap try/catch for region: R(17:2|(1:(1:(3:6|40|41)(2:7|8))(1:9))(2:10|(1:12))|13|(1:17)|46|18|47|19|(4:22|(3:50|24|54)(1:53)|52|20)|51|25|26|37|(1:39)|40|41|(1:(0))) */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00ea, code lost:
        r5 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00ec, code lost:
        r5 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00ee, code lost:
        r13 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00f0, code lost:
        r5 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00f1, code lost:
        r6 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00f2, code lost:
        com.oplus.aiunit.vision.kg8.o("DevCapture", "capture fail, unexpected error", r5);
        new com.oplus.aiunit.vision.tt7(r4).d();
        new com.oplus.aiunit.vision.tt7(r1).d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0108, code lost:
        r5 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0109, code lost:
        r6 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x010a, code lost:
        com.oplus.aiunit.vision.kg8.o("DevCapture", "capture fail, IO error", r5);
        new com.oplus.aiunit.vision.tt7(r4).d();
        new com.oplus.aiunit.vision.tt7(r1).d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x011f, code lost:
        com.oplus.aiunit.vision.yfa.a(r6);
        r9 = null;
     */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x013e A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
        // Method dump skipped, instructions count: 328
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jh5.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((jh5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
