package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DetectingVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.detect.DetectingVM$executeScanningDetect$2", f = "DetectingVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nDetectingVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetectingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/detect/DetectingVM$executeScanningDetect$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,777:1\n29#2:778\n81#3:779\n1549#4:780\n1620#4,2:781\n1622#4:793\n337#5:783\n257#5,6:784\n344#5,3:790\n*S KotlinDebug\n*F\n+ 1 DetectingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/detect/DetectingVM$executeScanningDetect$2\n*L\n510#1:778\n510#1:779\n518#1:780\n518#1:781,2\n518#1:793\n523#1:783\n523#1:784,6\n523#1:790,3\n*E\n"})
/* loaded from: classes10.dex */
public final class dh5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ Function1<List<Rect>, Unit> $callback;
    final /* synthetic */ float $scale;
    int label;
    final /* synthetic */ vg5 this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.List<android.graphics.Rect>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dh5(vg5 vg5, Function1<? super List<Rect>, Unit> function1, Bitmap bitmap, float f, Continuation<? super dh5> continuation) {
        super(2, continuation);
        this.this$0 = vg5;
        this.$callback = function1;
        this.$bitmap = bitmap;
        this.$scale = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new dh5(this.this$0, this.$callback, this.$bitmap, this.$scale, continuation);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:45:0x008a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r2v0. Raw type applied. Possible types: kotlin.jvm.functions.Function1<java.util.List<android.graphics.Rect>, kotlin.Unit>, kotlin.jvm.functions.Function1 */
    /* JADX DEBUG: Type inference failed for r5v5. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Type inference failed for: r11v5, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
        // Method dump skipped, instructions count: 216
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dh5.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((dh5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
