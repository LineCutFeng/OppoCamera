package com.oplus.aiunit.vision;

import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.pictureeditorpage.app.sticker.EditorStickerUIController;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorStickerUIController.kt */
/* loaded from: classes10.dex */
public final class ps6 extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
    final /* synthetic */ EditorStickerUIController this$0;

    /* compiled from: EditorStickerUIController.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.sticker.EditorStickerUIController$doSaveToStickerAction$2$1", f = "EditorStickerUIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $resultCode;
        final /* synthetic */ Map<String, Object> $resultMap;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Map<String, ? extends Object> map, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$resultCode = str;
            this.$resultMap = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$resultCode, this.$resultMap, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!Intrinsics.areEqual(this.$resultCode, "result_success")) {
                    Map<String, Object> map = this.$resultMap;
                    if (map != null) {
                        obj2 = map.get("saveAsStickerFailReason.requestKey");
                    } else {
                        obj2 = null;
                    }
                    if (Intrinsics.areEqual(obj2, "saveAsStickerFailReason.overQuantityLimit")) {
                        kim.g(R$string.picture_editor_sticker_total_num_upper_limit_remind);
                    } else if (Intrinsics.areEqual(obj2, "saveAsStickerFailReason.overRatio")) {
                        kim.g(R$string.picture_editor_lns_photo_limitation_remind);
                    } else if (Intrinsics.areEqual(obj2, "saveAsStickerFailReason.noSpace")) {
                        kim.g(R$string.picture_editor_lns_not_enough_storage_space_to_save);
                    } else {
                        kim.g(R$string.picture3d_append_to_fail);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ps6(EditorStickerUIController editorStickerUIController) {
        super(2);
        this.this$0 = editorStickerUIController;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
        invoke(str, map);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.TRACE_EVENT_KEY_RESULT_CODE);
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0), tfj.i(Dispatchers.INSTANCE), null, new a(str, map, null), 2, null);
    }
}
