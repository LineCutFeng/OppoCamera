package com.oplus.gallery.photoeditor.editingvvm.aibesttake.processing;

import android.annotation.SuppressLint;
import android.content.Context;
import com.baidu.mapauto.auth.net.a;
import com.oplus.aiunit.vision.pi2;
import com.oplus.aiunit.vision.z0;
import com.oplus.vfxsdk.naive.parse.COERenderer;
import com.oplus.vfxsdk.naive.parse.COEView;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIBestTakeCOEView.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aibesttake/processing/AIBestTakeCOEView;", "Lcom/oplus/vfxsdk/naive/parse/COEView;", "Landroid/content/Context;", a.b, "Landroid/content/Context;", "getCtx", "()Landroid/content/Context;", "ctx", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SuppressLint({"ViewConstructor"})
/* loaded from: classes10.dex */
public final class AIBestTakeCOEView extends COEView {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14704a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AIBestTakeCOEView(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "ctx");
        this.f14704a = context;
    }

    public static void d(AIBestTakeCOEView aIBestTakeCOEView, String str, boolean z, z0 z0Var, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z0Var = null;
        }
        Intrinsics.checkNotNullParameter(str, "animName");
        COERenderer renderer = aIBestTakeCOEView.getRenderer(0);
        if (renderer != null) {
            renderer.onTriger(str, z, z0Var);
        }
    }

    @SuppressLint({"NewApi"})
    public final void e(String str, float... fArr) {
        com.oplus.vfxsdk.common.a animator;
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(fArr, "value");
        COERenderer renderer = getRenderer(0);
        if (renderer != null && (animator = renderer.getAnimator()) != null) {
            pi2.a(animator, str, Arrays.copyOf(fArr, fArr.length));
        }
    }

    public final Context getCtx() {
        return this.f14704a;
    }
}
