package com.oplus.aiunit.vision;

import android.app.Activity;
import android.view.View;
import com.coloros.gallery3d.C1086R$layout;
import com.oplus.gallery.timelinepage.R$layout;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AppModule.kt */
/* loaded from: classes5.dex */
public final class h41 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Activity $activity;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h41(Activity activity) {
        super(0);
        this.$activity = activity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (bq4.e("feature_is_support_side_pane", false, 6)) {
            ConcurrentHashMap<Integer, ArrayBlockingQueue<View>> concurrentHashMap = elh.f3746a;
            elh.a(this.$activity, C1086R$layout.app_side_pane_fragment, R$layout.timeline_tab_fragment_layout, com.oplus.gallery.basebiz.R$layout.main_fragment_all_album);
            return;
        }
        ConcurrentHashMap<Integer, ArrayBlockingQueue<View>> concurrentHashMap2 = elh.f3746a;
        elh.a(this.$activity, R$layout.timeline_tab_fragment_layout, com.oplus.gallery.basebiz.R$layout.main_fragment_all_album);
    }
}
