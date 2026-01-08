package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.business_lib.api.IEditorAiDM;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SaveAsStickerOperation.kt */
/* loaded from: classes8.dex */
public final class eaj extends Lambda implements Function2<Boolean, tt7, Unit> {
    final /* synthetic */ daj this$0;

    /* compiled from: SaveAsStickerOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ tt7 $file;
        final /* synthetic */ daj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(daj daj, tt7 tt7) {
            super(0);
            this.this$0 = daj;
            this.$file = tt7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            daj daj = this.this$0;
            HashMap hashMap = new HashMap();
            hashMap.put("saveAsStickerCompleted.requestUri", this.$file.z());
            Unit unit = Unit.INSTANCE;
            gxc.m(daj, "result_success", hashMap, null, false, 12);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eaj(daj daj) {
        super(2);
        this.this$0 = daj;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, tt7 tt7) {
        invoke(bool.booleanValue(), tt7);
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, tt7 tt7) {
        Context context = null;
        if (!z || tt7 == null) {
            kg8.K("SaveAsStickerOperation", "onSelectionFinished: saveBitmapToSticker fail", null);
            gxc.m(this.this$0, "result_failed", null, null, false, 14);
            return;
        }
        Object obj = this.this$0.b.get("action_save_drag_to_sticker_request_time");
        Long l = obj instanceof Long ? (Long) obj : null;
        IEditorAiDM iEditorAiDM = (IEditorAiDM) u6j.b.b(IEditorAiDM.class, ga5.f4494a);
        Context context2 = zt4.f13129a;
        if (context2 != null) {
            context = context2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        iEditorAiDM.c(context, tt7, l, new a(this.this$0, tt7));
    }
}
