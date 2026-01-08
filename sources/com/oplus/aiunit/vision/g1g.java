package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSSaveResultCode;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSViewModel.kt */
/* loaded from: classes8.dex */
public final class g1g extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
    final /* synthetic */ Function1<rrb, Unit> $onResult;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.rrb, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g1g(Function1<? super rrb, Unit> function1) {
        super(2);
        this.$onResult = function1;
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
        Uri uri = null;
        if (Intrinsics.areEqual(str, "result_success")) {
            Function1<rrb, Unit> function1 = this.$onResult;
            LnSSaveResultCode lnSSaveResultCode = LnSSaveResultCode.SAVE_SUCCESS;
            Object obj = map != null ? map.get("saveAsStickerCompleted.requestUri") : null;
            if (obj instanceof Uri) {
                uri = (Uri) obj;
            }
            function1.invoke(new rrb(lnSSaveResultCode, uri));
            return;
        }
        Object obj2 = map != null ? map.get("saveAsStickerFailReason.requestKey") : null;
        if (Intrinsics.areEqual(obj2, "saveAsStickerFailReason.overRatio")) {
            this.$onResult.invoke(new rrb(LnSSaveResultCode.PARAMS_ERROR, null));
        } else if (Intrinsics.areEqual(obj2, "saveAsStickerFailReason.noSpace")) {
            this.$onResult.invoke(new rrb(LnSSaveResultCode.NO_SPACE, null));
        } else if (Intrinsics.areEqual(obj2, "saveAsStickerFailReason.overQuantityLimit")) {
            this.$onResult.invoke(new rrb(LnSSaveResultCode.QUANTITY_LIMIT, null));
        } else {
            this.$onResult.invoke(new rrb(LnSSaveResultCode.SAVE_FAIL, null));
        }
    }
}
