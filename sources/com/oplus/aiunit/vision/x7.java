package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.provider.GalleryProvider;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.bean.AIBestTakeState;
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

/* compiled from: AIBestTakeVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeVM$notifyManualFaceContent$2", f = "AIBestTakeVM.kt", i = {0, 0}, l = {GalleryProvider.VERSION_1500}, m = "invokeSuspend", n = {"targetCvFace", "finalCvFace"}, s = {"L$2", "L$3"})
@SourceDebugExtension({"SMAP\nAIBestTakeVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeVM$notifyManualFaceContent$2\n+ 2 MapExt.kt\ncom/oplus/gallery/foundation/util/ext/MapExtKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2043:1\n68#2,6:2044\n288#3,2:2050\n1#4:2052\n*S KotlinDebug\n*F\n+ 1 AIBestTakeVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeVM$notifyManualFaceContent$2\n*L\n1461#1:2044,6\n1475#1:2050,2\n*E\n"})
/* loaded from: classes10.dex */
public final class x7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ gn7 $faceContent;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ u6 this$0;

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ gn7 $faceContent;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gn7 gn7) {
            super(0);
            this.$faceContent = gn7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "notifyManualFaceContent  faceContent.mainID:" + this.$faceContent.f4667a + " , faceId:" + this.$faceContent.b;
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "notifyManualFaceContent  select main face. notify loading complete.";
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ AIBestTakeState $optimizingState;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AIBestTakeState aIBestTakeState) {
            super(0);
            this.$optimizingState = aIBestTakeState;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "notifyManualFaceContent: optimize failed.[" + this.$optimizingState.name() + ']';
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<y15> $finalCvFace;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Ref.ObjectRef<y15> objectRef) {
            super(0);
            this.$finalCvFace = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("notifyManualFaceContent  select [");
            y15 y15 = this.$finalCvFace.element;
            sb.append(y15 != null ? Long.valueOf(y15.f12357a) : null);
            sb.append("] face. notify loading complete.");
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x7(u6 u6Var, gn7 gn7, Continuation<? super x7> continuation) {
        super(2, continuation);
        this.this$0 = u6Var;
        this.$faceContent = gn7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        x7 x7Var = new x7(this.this$0, this.$faceContent, continuation);
        x7Var.L$0 = obj;
        return x7Var;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:213:0x0368 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v6, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3, types: [T, java.lang.Object, com.oplus.aiunit.vision.y15] */
    /* JADX WARN: Type inference failed for: r10v13, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v18, types: [T, com.oplus.aiunit.vision.y15] */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x0337  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x033c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x033d  */
    /* JADX WARNING: Removed duplicated region for block: B:186:0x0406  */
    /* JADX WARNING: Removed duplicated region for block: B:189:0x040f  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x0415  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x01cb  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0202  */
    /* JADX WARNING: Unknown variable types count: 2 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
        // Method dump skipped, instructions count: 1053
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.x7.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((x7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
