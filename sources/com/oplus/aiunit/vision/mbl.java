package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: StickerVM.kt */
/* loaded from: classes10.dex */
public final class mbl extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
    final /* synthetic */ ibl this$0;

    /* compiled from: StickerVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.sticker.StickerVM$doSaveToStickerAction$1$1", f = "StickerVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $resultCode;
        final /* synthetic */ Map<String, Object> $resultMap;
        int label;
        final /* synthetic */ ibl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Map<String, ? extends Object> map, ibl ibl, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$resultCode = str;
            this.$resultMap = map;
            this.this$0 = ibl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$resultCode, this.$resultMap, this.this$0, continuation);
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
                        xpa xpa = this.this$0.c;
                        if (xpa != null) {
                            han.e(xpa, "NotificationVM/NotificationAction", new NotificationAction.ToastAction(Boxing.boxInt(R$string.picture_editor_sticker_total_num_upper_limit_remind), null, null, 6));
                        }
                    } else if (Intrinsics.areEqual(obj2, "saveAsStickerFailReason.overRatio")) {
                        xpa xpa2 = this.this$0.c;
                        if (xpa2 != null) {
                            han.e(xpa2, "NotificationVM/NotificationAction", new NotificationAction.ToastAction(Boxing.boxInt(R$string.picture_editor_lns_photo_limitation_remind), null, null, 6));
                        }
                    } else if (Intrinsics.areEqual(obj2, "saveAsStickerFailReason.noSpace")) {
                        xpa xpa3 = this.this$0.c;
                        if (xpa3 != null) {
                            han.e(xpa3, "NotificationVM/NotificationAction", new NotificationAction.ToastAction(Boxing.boxInt(R$string.picture_editor_lns_not_enough_storage_space_to_save), null, null, 6));
                        }
                    } else {
                        xpa xpa4 = this.this$0.c;
                        if (xpa4 != null) {
                            han.e(xpa4, "NotificationVM/NotificationAction", new NotificationAction.ToastAction(Boxing.boxInt(R$string.picture3d_append_to_fail), null, null, 6));
                        }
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
    public mbl(ibl ibl) {
        super(2);
        this.this$0 = ibl;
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
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0, tfj.i(Dispatchers.INSTANCE), null, new a(str, map, this.this$0, null), 2, null);
    }
}
