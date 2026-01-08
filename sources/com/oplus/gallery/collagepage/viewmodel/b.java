package com.oplus.gallery.collagepage.viewmodel;

import android.net.Uri;
import com.oplus.aiunit.vision.fwb;
import com.oplus.aiunit.vision.h3b;
import com.oplus.aiunit.vision.qlc;
import java.util.Set;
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

/* compiled from: CollageViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.CollageViewModel$collectTranscodeArtifacts$1$1$1", f = "CollageViewModel.kt", i = {0, 0, 0, 0}, l = {426}, m = "invokeSuspend", n = {"isSolutionChanged", "artifact", "srcUri", "slot"}, s = {"L$0", "L$4", "L$5", "I$0"})
@SourceDebugExtension({"SMAP\nCollageViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/CollageViewModel$collectTranscodeArtifacts$1$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1369:1\n1747#2,3:1370\n766#2:1373\n857#2,2:1374\n1549#2:1376\n1620#2,3:1377\n766#2:1380\n857#2,2:1381\n1855#2,2:1383\n766#2:1386\n857#2,2:1387\n2634#2:1389\n350#2,7:1391\n1#3:1385\n1#3:1390\n*S KotlinDebug\n*F\n+ 1 CollageViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/CollageViewModel$collectTranscodeArtifacts$1$1$1\n*L\n385#1:1370,3\n390#1:1373\n390#1:1374,2\n391#1:1376\n391#1:1377,3\n392#1:1380\n392#1:1381,2\n392#1:1383,2\n419#1:1386\n419#1:1387,2\n419#1:1389\n420#1:1391,7\n419#1:1390\n*E\n"})
/* loaded from: classes8.dex */
public final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Set<CollagePrebuildArtifact> $artifacts;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ CollageViewModel this$0;

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[collectTranscodeArtifacts] Prebuild actions are still executing, no need to update solutions.";
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* renamed from: com.oplus.gallery.collagepage.viewmodel.b$b  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0750b extends Lambda implements Function0<String> {
        public static final C0750b INSTANCE = new C0750b();

        public C0750b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[collectPrebuildArtifacts] It's illegal to import assets more than we have, duplicate importing happened or empty assets slots exist.";
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[collectPrebuildArtifacts] transcode error!";
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $slot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i) {
            super(0);
            this.$slot = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[collectTranscodeArtifacts] slot = " + this.$slot;
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ h3b $bestResolution;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(h3b h3b) {
            super(0);
            this.$bestResolution = h3b;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[collectTranscodeArtifacts] bestResolution = " + this.$bestResolution;
        }
    }

    /* compiled from: CollageViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.CollageViewModel$collectTranscodeArtifacts$1$1$1$8$mediaItem$1", f = "CollageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super qlc>, Object> {
        final /* synthetic */ Uri $srcUri;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Uri uri, Continuation<? super f> continuation) {
            super(2, continuation);
            this.$srcUri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.$srcUri, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                qlc g = fwb.g(this.$srcUri);
                if (g instanceof qlc) {
                    return g;
                }
                return null;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super qlc> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[collectTranscodeArtifacts] Solution is not changed, no need to update solutions.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(Set<CollagePrebuildArtifact> set, CollageViewModel collageViewModel, Continuation<? super b> continuation) {
        super(2, continuation);
        this.$artifacts = set;
        this.this$0 = collageViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b(this.$artifacts, this.this$0, continuation);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v2, resolved type: android.net.Uri */
    /* JADX DEBUG: Multi-variable search result rejected for r7v11, resolved type: android.net.Uri */
    /* JADX DEBUG: Multi-variable search result rejected for r7v12, resolved type: android.net.Uri */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x02b4  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x01cb  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x022a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
        // Method dump skipped, instructions count: 838
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.collagepage.viewmodel.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
