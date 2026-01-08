package com.oplus.aiunit.vision;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* compiled from: HdrImageScene.kt */
/* loaded from: classes10.dex */
public class zr9 extends ys1 {

    /* renamed from: a  reason: collision with root package name */
    public final Function1<gr9, Unit> f13109a;
    public boolean b = bq4.d("local_hdr_switch_read", false, false);
    public gr9 c;
    public qlc d;
    public int e;
    public Job f;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.gr9, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public zr9(Function1<? super gr9, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "updateHdrEntry");
        this.f13109a = function1;
    }

    public static boolean m(qlc qlc) {
        if ((!bq4.e("feature_is_support_local_hdr_edit", false, 6) || !vlc.p(qlc)) && (!bq4.e("feature_is_support_uhdr_edit", false, 6) || !vlc.w(qlc))) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.ys1, com.oplus.aiunit.vision.fia
    public void destroy() {
        kg8.e("HdrImageScene", "destroy.", null);
        o();
        Job job = this.f;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        gr9 gr9 = this.c;
        if (gr9 != null) {
            gr9.clear();
        }
        this.c = null;
    }

    public void l() {
        kg8.e("HdrImageScene", "initHdrController, " + this.c, null);
        gr9 gr9 = this.c;
        if (gr9 == null) {
            kg8.o("HdrImageScene", "[checkHdrEntry], initialHdrEntry is null", null);
        } else {
            this.f13109a.invoke(gr9);
        }
    }

    public void n() {
    }

    public void o() {
    }
}
