package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.a3a;
import com.oplus.dmp.sdk.analyzer.local.dict.cache.control.AbstractCacheControl;
import com.oplus.tbl.exoplayer2.effect.BaseGlShaderProgram;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolNoTokenHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class np implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7689a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ np(int i, Object obj, Object obj2) {
        this.f7689a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f7689a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                AbstractCacheControl.a((AbstractCacheControl) obj2, obj);
                return;
            case 1:
                Bitmap bitmap = (Bitmap) obj2;
                ur5 ur5 = (ur5) obj;
                Intrinsics.checkNotNullParameter(ur5, "this$0");
                if (bitmap == null || bitmap.isRecycled()) {
                    ie7 ie7 = ur5.g;
                    if (ie7 != null) {
                        ie7.a(false, true);
                        return;
                    }
                    return;
                }
                r52 r52 = new r52(bitmap, false);
                r52.load();
                kg8.i("DoodleVM", new es5(r52), 2);
                Job unused = BuildersKt__Builders_commonKt.launch$default(ur5, Dispatchers.getMain(), null, new fs5(ur5, r52, null), 2, null);
                return;
            case 2:
                q17 q17 = (q17) obj2;
                l6i l6i = (l6i) obj;
                Intrinsics.checkNotNullParameter(q17, "this$0");
                a3a.a<D> aVar = q17.f10877a;
                if (aVar != 0) {
                    aVar.a(q17.b, q17.d);
                }
                if (l6i != null) {
                    l6i.dismiss();
                    return;
                }
                return;
            case 3:
                ((BaseGlShaderProgram) obj2).lambda$queueInputFrame$1((Exception) obj);
                return;
            default:
                BaseProtocolNoTokenHandle.b((BaseProtocolNoTokenHandle) obj2, obj);
                return;
        }
    }
}
