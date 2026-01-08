package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AiFilterSheet.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.aifilter.AiFilterSheet$queryLabels$1", f = "AiFilterSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class f40 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ Uri $sourceUri;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a40 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f40(String str, Uri uri, a40 a40, Continuation<? super f40> continuation) {
        super(2, continuation);
        this.$filePath = str;
        this.$sourceUri = uri;
        this.this$0 = a40;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        f40 f40 = new f40(this.$filePath, this.$sourceUri, this.this$0, continuation);
        f40.L$0 = obj;
        return f40;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v23, resolved type: android.net.Uri */
    /* JADX DEBUG: Multi-variable search result rejected for r5v9, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r5v10, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r5v16, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.CharSequence, java.lang.String] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00e6  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x011e  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
        // Method dump skipped, instructions count: 337
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f40.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((f40) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
