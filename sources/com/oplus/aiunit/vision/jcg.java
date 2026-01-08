package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListDialog;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuProjectionActionRule.kt */
/* loaded from: classes8.dex */
public final class jcg extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ icg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jcg(icg icg, Function0<Unit> function0) {
        super(2);
        this.this$0 = icg;
        this.$onDone = function0;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
        invoke(str, map);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
        q5a q5a = (q5a) this.this$0.m.getValue();
        if (q5a != null) {
            icg icg = this.this$0;
            if (q5a.j6() != null) {
                icg.l.getIntent().putExtra("intent_key_request_code", icg.k);
                new PhotoCastingDeviceListDialog(icg.l).show();
            }
        }
        this.$onDone.invoke();
    }
}
