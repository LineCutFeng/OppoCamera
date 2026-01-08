package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: InputArgumentsVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.inputarguments.InputArgumentsVM$decodeOlivePhoto$1", f = "InputArgumentsVM.kt", i = {}, l = {789}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nInputArgumentsVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputArgumentsVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/inputarguments/InputArgumentsVM$decodeOlivePhoto$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1530:1\n1#2:1531\n*E\n"})
/* loaded from: classes10.dex */
public final class o2b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ b65 $source;
    Object L$0;
    int label;
    final /* synthetic */ f2b this$0;

    /* compiled from: InputArgumentsVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[decodeOlivePhoto] isLivePhoto = false. return";
        }
    }

    /* compiled from: InputArgumentsVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isSlowVideo;
        final /* synthetic */ String $oplusVideoMetaData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, boolean z) {
            super(0);
            this.$oplusVideoMetaData = str;
            this.$isSlowVideo = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "userData: " + this.$oplusVideoMetaData + " , isSlowVideo: " + this.$isSlowVideo;
        }
    }

    /* compiled from: InputArgumentsVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[decodeOlivePhoto] isSpecificStrategy = true";
        }
    }

    /* compiled from: InputArgumentsVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ opd $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(opd opd) {
            super(0);
            this.$it = opd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[decodeOlivePhoto], OLivePhotoDataSource=" + this.$it;
        }
    }

    /* compiled from: InputArgumentsVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z) {
            super(0);
            this.$it = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[decodeOlivePhoto] hasSupportRestoreOriginalExt = " + this.$it;
        }
    }

    /* compiled from: InputArgumentsVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[decodeOlivePhoto] open filePath failed, cannot judge whether support restore original or not.";
        }
    }

    /* compiled from: InputArgumentsVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.inputarguments.InputArgumentsVM$decodeOlivePhoto$1$oliveFilePath$1$1", f = "InputArgumentsVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $filePath;
        final /* synthetic */ b65 $source;
        int label;
        final /* synthetic */ f2b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(f2b f2b, b65 b65, String str, Continuation<? super g> continuation) {
            super(2, continuation);
            this.this$0 = f2b;
            this.$source = b65;
            this.$filePath = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.this$0, this.$source, this.$filePath, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                k8i<b65> k8i = this.this$0.q;
                if (k8i != null) {
                    b65 b65 = this.$source;
                    String str = this.$filePath;
                    Uri uri = b65.f2226a;
                    String str2 = b65.c;
                    String str3 = b65.d;
                    int i = b65.e;
                    Uri uri2 = b65.f;
                    String str4 = b65.g;
                    boolean z = b65.h;
                    boolean z2 = b65.i;
                    b65.getClass();
                    Intrinsics.checkNotNullParameter(uri, RequestParamConstant.PARAM_KEY_IMAGE_URI);
                    k8i.a(new b65(uri, str, str2, str3, i, uri2, str4, z, z2));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o2b(b65 b65, f2b f2b, Continuation<? super o2b> continuation) {
        super(2, continuation);
        this.$source = b65;
        this.this$0 = f2b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new o2b(this.$source, this.this$0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.String] */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x0206, code lost:
        if (r8 != null) goto L_0x020e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x01d5  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x022a  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x024c  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00ef  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
        // Method dump skipped, instructions count: 633
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o2b.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((o2b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
