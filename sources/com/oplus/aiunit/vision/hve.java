package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.util.SavePdfResult;
import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.io.FilenameUtils;

/* compiled from: PdfCreator.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.util.PdfCreator$savePdfToExternal$2", f = "PdfCreator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPdfCreator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PdfCreator.kt\ncom/oplus/gallery/business_lib/util/PdfCreator$savePdfToExternal$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,170:1\n1855#2,2:171\n*S KotlinDebug\n*F\n+ 1 PdfCreator.kt\ncom/oplus/gallery/business_lib/util/PdfCreator$savePdfToExternal$2\n*L\n70#1:171,2\n*E\n"})
/* loaded from: classes8.dex */
public final class hve extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
    final /* synthetic */ Function2<SavePdfResult, Integer, Unit> $callback;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ jve this$0;

    /* compiled from: PdfCreator.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ jve this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(jve jve) {
            super(0);
            this.this$0 = jve;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "savePdfToExternal: start write. total " + this.this$0.b.size() + FilenameUtils.EXTENSION_SEPARATOR;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super com.oplus.gallery.business_lib.util.SavePdfResult, ? super java.lang.Integer, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hve(jve jve, Function2<? super SavePdfResult, ? super Integer, Unit> function2, Continuation<? super hve> continuation) {
        super(2, continuation);
        this.this$0 = jve;
        this.$callback = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        hve hve = new hve(this.this$0, this.$callback, continuation);
        hve.L$0 = obj;
        return hve;
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [T, android.graphics.pdf.PdfDocument$Page] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
        // Method dump skipped, instructions count: 479
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hve.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
        return ((hve) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
