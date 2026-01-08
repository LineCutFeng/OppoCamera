package com.oplus.aiunit.vision;

import androidx.lifecycle.LifecycleOwner;
import com.oplus.aiunit.download.core.AIDownloadImpl;
import com.oplus.aiunit.vision.at6;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.bean.LightType;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.processing.AiLightingCapsuleStateView;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.statemachine.State;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.ui.AiLightingSectionViewBinding;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class w9 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11605a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w9(int i, Object obj, Object obj2) {
        this.f11605a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pil z0;
        pil pil;
        int[] d;
        int i = this.f11605a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                AIDownloadImpl.DownloadConnection.onServiceDisconnected$lambda$5((AIDownloadImpl) obj2, (AIDownloadImpl.DownloadConnection) obj);
                return;
            case 1:
                AiLightingSectionViewBinding aiLightingSectionViewBinding = (AiLightingSectionViewBinding) obj2;
                LifecycleOwner lifecycleOwner = (LifecycleOwner) obj;
                Intrinsics.checkNotNullParameter(aiLightingSectionViewBinding, "this$0");
                Intrinsics.checkNotNullParameter(lifecycleOwner, "$lifecycleOwner");
                if (Intrinsics.areEqual(aiLightingSectionViewBinding.o.getValue(), Boolean.TRUE)) {
                    AiLightingCapsuleStateView aiLightingCapsuleStateView = aiLightingSectionViewBinding.l;
                    if (aiLightingCapsuleStateView != null) {
                        aiLightingCapsuleStateView.k();
                    }
                    State state = State.STATE_ANALYZE;
                    LightType lightType = LightType.BASIC;
                    AiLightingCapsuleStateView aiLightingCapsuleStateView2 = aiLightingSectionViewBinding.l;
                    if (aiLightingCapsuleStateView2 != null) {
                        aiLightingCapsuleStateView2.m(state, lightType);
                        return;
                    }
                    return;
                }
                aiLightingSectionViewBinding.o.observe(lifecycleOwner, new AiLightingSectionViewBinding.j(new s70(aiLightingSectionViewBinding, lifecycleOwner)));
                return;
            default:
                mhl mhl = (mhl) obj2;
                at6 at6 = (at6) obj;
                Intrinsics.checkNotNullParameter(mhl, "$this_apply");
                Intrinsics.checkNotNullParameter(at6, "this$0");
                if (mhl.L(new at6.a(at6)) != 0) {
                    at6.c.g0 = false;
                    at6.f.post(new b73(at6, 2));
                }
                at6.getClass();
                HashMap hashMap = new HashMap();
                dt6 dt6 = at6.p;
                if (!(dt6 == null || (z0 = dt6.z0(null)) == null)) {
                    mhl mhl2 = at6.q;
                    if (!(mhl2 == null || (pil = mhl2.s) == null || (d = pil.d()) == null)) {
                        hashMap.put("is_adjusted", String.valueOf(!Arrays.equals(d, z0.d())));
                    }
                    hashMap.put("enhance_effect", String.valueOf(z0.d.e));
                }
                hashMap.put("oper_type", "1");
                c9h.j(hashMap);
                return;
        }
    }
}
