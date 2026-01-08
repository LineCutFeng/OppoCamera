package com.oplus.aiunit.vision;

import android.content.Intent;
import android.net.Uri;
import com.oplus.aiunit.vision.is6;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.business.ringtone.EditorRingtoneUIController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditorRingtoneUIController.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.ringtone.EditorRingtoneUIController$onCompileResultChange$3", f = "EditorRingtoneUIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class xp6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ eme<f4j> $outputData;
    final /* synthetic */ int $result;
    int label;
    final /* synthetic */ EditorRingtoneUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xp6(EditorRingtoneUIController editorRingtoneUIController, int i, eme<f4j> eme, Continuation<? super xp6> continuation) {
        super(2, continuation);
        this.this$0 = editorRingtoneUIController;
        this.$result = i;
        this.$outputData = eme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new xp6(this.this$0, this.$result, this.$outputData, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Uri uri;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            np6 np6 = this.this$0.t;
            Intent intent = new Intent();
            int i = this.$result;
            eme<f4j> eme = this.$outputData;
            intent.putExtra("ringtone_result", i);
            if (i == 1) {
                f4j f4j = eme.c;
                if (f4j != null) {
                    uri = f4j.b;
                } else {
                    uri = null;
                }
                intent.setData(uri);
            }
            np6.getClass();
            Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
            is6.b bVar = np6.c.getEditorStateManager().f;
            if (bVar != null) {
                EditorActivity editorActivity = (EditorActivity) bVar;
                editorActivity.h0.o(editorActivity, intent);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xp6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
