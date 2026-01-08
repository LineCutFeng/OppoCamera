package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.meishe.libait.AitInfo;
import com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustVM;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AdjustVM.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustVM$startAutoEnhance$1", f = "AdjustVM.kt", i = {0}, l = {445}, m = "invokeSuspend", n = {"start$iv"}, s = {"J$0"})
@SourceDebugExtension({"SMAP\nAdjustVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdjustVM.kt\ncom/oplus/gallery/videoeditorpage/video/business/adjust/AdjustVM$startAutoEnhance$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,685:1\n17#2,6:686\n17#2,6:693\n1#3:692\n*S KotlinDebug\n*F\n+ 1 AdjustVM.kt\ncom/oplus/gallery/videoeditorpage/video/business/adjust/AdjustVM$startAutoEnhance$1\n*L\n444#1:686,6\n447#1:693,6\n*E\n"})
/* loaded from: classes11.dex */
public final class uv extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<AitInfo> $aitInfo;
    final /* synthetic */ Ref.ObjectRef<Bitmap> $bitmap;
    final /* synthetic */ boolean $switch;
    long J$0;
    Object L$0;
    int label;
    final /* synthetic */ AdjustVM this$0;

    /* compiled from: AdjustVM.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j) {
            super(0);
            this.$it = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startAutoEnhance]: getCurrentBitmap cost time: " + this.$it;
        }
    }

    /* compiled from: AdjustVM.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j) {
            super(0);
            this.$it = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startAutoEnhance]: getAutoEnhanceValueMap cost time: " + this.$it;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uv(boolean z, Ref.ObjectRef<AitInfo> objectRef, Ref.ObjectRef<Bitmap> objectRef2, AdjustVM adjustVM, Continuation<? super uv> continuation) {
        super(2, continuation);
        this.$switch = z;
        this.$aitInfo = objectRef;
        this.$bitmap = objectRef2;
        this.this$0 = adjustVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new uv(this.$switch, this.$aitInfo, this.$bitmap, this.this$0, continuation);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r15v7, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r15v19, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r15v20, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.meishe.libait.AitInfo] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00a6  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00b2  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
        // Method dump skipped, instructions count: 480
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uv.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((uv) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
