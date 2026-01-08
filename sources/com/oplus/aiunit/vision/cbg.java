package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuHeifToJpegActionRule.kt */
/* loaded from: classes8.dex */
public final class cbg extends Lambda implements Function0<Unit> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ dbg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cbg(dbg dbg, qlc qlc, Function0<Unit> function0) {
        super(0);
        this.this$0 = dbg;
        this.$mediaItem = qlc;
        this.$onDone = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        dbg dbg = this.this$0;
        qlc qlc = this.$mediaItem;
        Function0<Unit> function0 = this.$onDone;
        dbg.getClass();
        hm9 hm9 = new hm9();
        BaseActivity baseActivity = dbg.l;
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        hm9.d = new WeakReference<>(baseActivity);
        Intrinsics.checkNotNullParameter(qlc, "imgItem");
        hm9.e = qlc;
        t5o t5o = dbg.m;
        Intrinsics.checkNotNullParameter(t5o, "session");
        hm9.f = t5o;
        hm9.f8198a = dbg.h();
        jxc.e(29, hm9.a(), new abg(dbg, function0), null);
    }
}
