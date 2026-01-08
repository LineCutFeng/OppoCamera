package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photo_page.R$string;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuHdrToSdrActionRule.kt */
/* loaded from: classes8.dex */
public final class yag extends Lambda implements Function0<Unit> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ zag this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yag(zag zag, qlc qlc, Function0<Unit> function0) {
        super(0);
        this.this$0 = zag;
        this.$mediaItem = qlc;
        this.$onDone = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        zag zag = this.this$0;
        qlc qlc = this.$mediaItem;
        Function0<Unit> function0 = this.$onDone;
        zag.getClass();
        if (!ypc.c().a().booleanValue()) {
            kim.g(R$string.photopage_menu_can_not_create_multiple_editor_and_export);
            kg8.b("PhotoMenuHdrToSdrActionRule", 3, "[doHdrToSdrAction] have exist a video engine, can't enter. ignore!");
            function0.invoke();
            return;
        }
        vl9 vl9 = new vl9();
        BaseActivity baseActivity = zag.l;
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        vl9.d = new WeakReference<>(baseActivity);
        Intrinsics.checkNotNullParameter(qlc, "videoItem");
        vl9.e = qlc;
        t5o t5o = zag.m;
        Intrinsics.checkNotNullParameter(t5o, "session");
        vl9.f = t5o;
        vl9.f8198a = zag.h();
        jxc.e(30, vl9.a(), new wag(zag, function0), null);
    }
}
