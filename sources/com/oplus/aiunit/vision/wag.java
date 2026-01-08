package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuHdrToSdrActionRule.kt */
/* loaded from: classes8.dex */
public final class wag extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ zag this$0;

    /* compiled from: PhotoMenuHdrToSdrActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> $onDone;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0) {
            super(0);
            this.$onDone = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$onDone.invoke();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wag(zag zag, Function0<Unit> function0) {
        super(2);
        this.this$0 = zag;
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
        Intrinsics.checkNotNullParameter(str, AIAskManager.TRACE_EVENT_KEY_RESULT_CODE);
        if (Intrinsics.areEqual("result_success", str)) {
            zag zag = this.this$0;
            a aVar = new a(this.$onDone);
            PhotoViewModel photoViewModel = zag.c;
            photoViewModel.U().w();
            e01.c().t("sync_incr", "sync_type_edit_video");
            IAudioVolumeController m = photoViewModel.U().m();
            if (m != null) {
                m.d(true);
            }
            zag.o(zag.k, MapsKt.mapOf(TuplesKt.to("media-uri", map != null ? map.get("uri") : null)), aVar);
            return;
        }
        this.$onDone.invoke();
    }
}
