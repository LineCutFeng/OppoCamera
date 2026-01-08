package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.util.Size;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.business.exportolive.EditorExportOliveUIController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditorExportOliveUIController.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.exportolive.EditorExportOliveUIController$exportSuccess$1", f = "EditorExportOliveUIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nEditorExportOliveUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorExportOliveUIController.kt\ncom/oplus/gallery/videoeditorpage/video/business/exportolive/EditorExportOliveUIController$exportSuccess$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,690:1\n1#2:691\n*E\n"})
/* loaded from: classes11.dex */
public final class ai6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ f4j $saveInfo;
    int label;
    final /* synthetic */ EditorExportOliveUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ai6(f4j f4j, EditorExportOliveUIController editorExportOliveUIController, Continuation<? super ai6> continuation) {
        super(2, continuation);
        this.$saveInfo = f4j;
        this.this$0 = editorExportOliveUIController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ai6(this.$saveInfo, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        EditorActivity editorActivity;
        Size size;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            f4j f4j = this.$saveInfo;
            if (f4j.b == null) {
                return Unit.INSTANCE;
            }
            BaseActivity baseActivity = this.this$0.m;
            if (baseActivity instanceof EditorActivity) {
                editorActivity = (EditorActivity) baseActivity;
            } else {
                editorActivity = null;
            }
            if (editorActivity == null) {
                return Unit.INSTANCE;
            }
            Bitmap bitmap = f4j.c;
            if (bitmap != null) {
                size = new Size(bitmap.getWidth(), bitmap.getHeight());
            } else {
                size = new Size(0, 0);
            }
            editorActivity.n0(this.$saveInfo, size);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ai6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
