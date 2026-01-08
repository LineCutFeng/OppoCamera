package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AIBestTakeVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeVM$notifyLaunch$2", f = "AIBestTakeVM.kt", i = {0, 1, 1, 2, 2}, l = {792, 799, Const.CODE_IPU_BEAUTY_ADD_EFFECT_ERROR}, m = "invokeSuspend", n = {"targetBitmap", "targetBitmap", "thumbnail", "targetBitmap", "start$iv"}, s = {"L$0", "L$0", "L$1", "L$0", "J$0"})
@SourceDebugExtension({"SMAP\nAIBestTakeVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeVM$notifyLaunch$2\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2043:1\n17#2,6:2044\n1726#3,3:2050\n*S KotlinDebug\n*F\n+ 1 AIBestTakeVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeVM$notifyLaunch$2\n*L\n811#1:2044,6\n831#1:2050,3\n*E\n"})
/* loaded from: classes10.dex */
public final class v7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ u6 this$0;

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ u6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(u6 u6Var) {
            super(0);
            this.this$0 = u6Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "notifyLaunch: targetSize: " + this.this$0.s;
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeVM$notifyLaunch$2$3", f = "AIBestTakeVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $thumbnail;
        int label;
        final /* synthetic */ u6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(u6 u6Var, Bitmap bitmap, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = u6Var;
            this.$thumbnail = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, this.$thumbnail, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                k8i<Bitmap> k8i = this.this$0.k;
                if (k8i == null) {
                    return null;
                }
                k8i.a(this.$thumbnail);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyLaunch] AI best take function is banned.";
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ long $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j) {
            super(0);
            this.$it = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[BestTakeTimeCosting] notifyLaunch, recognizeFaces cost time:" + this.$it;
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "notifyLaunch: recognizing failed.";
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ List<wn7> $frameList;
        final /* synthetic */ u6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(u6 u6Var, List<wn7> list) {
            super(0);
            this.this$0 = u6Var;
            this.$frameList = list;
        }

        /* JADX WARNING: Removed duplicated region for block: B:97:0x0119 A[SYNTHETIC] */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke() {
            /*
            // Method dump skipped, instructions count: 358
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v7.f.invoke():void");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v7(u6 u6Var, Continuation<? super v7> continuation) {
        super(2, continuation);
        this.this$0 = u6Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new v7(this.this$0, continuation);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:354:0x0626 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r2v6. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r3v6. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r9v6. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r2v43. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r11v56. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r12v50. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r9v86. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r9v89. Raw type applied. Possible types: T */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r9v83, types: [T] */
    /* JADX WARN: Type inference failed for: r9v112 */
    /* JADX WARN: Type inference failed for: r9v115 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x0263  */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x0267  */
    /* JADX WARNING: Removed duplicated region for block: B:185:0x048c  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x0499  */
    /* JADX WARNING: Removed duplicated region for block: B:296:0x01b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x01a0  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01a3  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x01a6  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01ad  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0208  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0217  */
    /* JADX WARNING: Unknown variable types count: 2 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
        // Method dump skipped, instructions count: 1843
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v7.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((v7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
