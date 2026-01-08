package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import androidx.graphics.opengl.GLFrameBufferRenderer$SurfaceViewProvider$createSurfaceControl$1$surfaceHolderCallback$1;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.oplus.aiunit.core.service.ServiceManager;
import com.oplus.aiunit.vision.id3;
import com.oplus.gallery.basebiz.uikit.animation.expandable.ExpandItemAnimator;
import com.oplus.gallery.basebiz.uikit.animation.expandable.ViewHolderStateOperator;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.AutoEndMarqueeTextView;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection;
import com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class bf8 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2339a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bf8(Object obj, int i) {
        this.f2339a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2339a) {
            case 0:
                GLFrameBufferRenderer$SurfaceViewProvider$createSurfaceControl$1$surfaceHolderCallback$1.surfaceRedrawNeeded$lambda$0((CountDownLatch) this.b);
                return;
            case 1:
                kv3 kv3 = (kv3) this.b;
                glm d = glm.d(107600);
                HashMap hashMap = kv3.f6480a;
                Context context = tsb.b;
                hashMap.put("cloudkit_version", CloudDeviceInfoUtil.getCloudKitVersionName());
                hashMap.put("module_version", CloudDeviceInfoUtil.getIntegrationAppVersionCode(context));
                hashMap.put("reqpkg", context.getPackageName());
                hashMap.put("login_status", Integer.valueOf(id3.a.f5451a.e() ? 1 : 0));
                d.n(new JSONObject(hashMap), kv3.b, kv3.c);
                return;
            case 2:
                ServiceManager.a((List) this.b);
                return;
            case 3:
                ExpandItemAnimator expandItemAnimator = (ExpandItemAnimator) this.b;
                COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = ExpandItemAnimator.f;
                Intrinsics.checkNotNullParameter(expandItemAnimator, "this$0");
                Iterator<ViewHolderStateOperator> it = expandItemAnimator.c.iterator();
                while (it.hasNext()) {
                    expandItemAnimator.a(it.next(), -1.0f);
                }
                expandItemAnimator.c.clear();
                return;
            case 4:
                PhotoFragment photoFragment = (PhotoFragment) this.b;
                int i = PhotoFragment.p0;
                Intrinsics.checkNotNullParameter(photoFragment, "this$0");
                photoFragment.E3();
                return;
            case 5:
                AutoEndMarqueeTextView autoEndMarqueeTextView = (AutoEndMarqueeTextView) this.b;
                int i2 = AutoEndMarqueeTextView.f;
                Intrinsics.checkNotNullParameter(autoEndMarqueeTextView, "this$0");
                float a2 = autoEndMarqueeTextView.a();
                vl3 vl3 = autoEndMarqueeTextView.e;
                autoEndMarqueeTextView.removeCallbacks(vl3);
                if (a2 > 0.0f) {
                    autoEndMarqueeTextView.postDelayed(vl3, (long) a2);
                    return;
                }
                return;
            case 6:
                EliminateSection eliminateSection = (EliminateSection) this.b;
                doj doj = EliminateSection.g0;
                Intrinsics.checkNotNullParameter(eliminateSection, "this$0");
                View view = null;
                kg8.e("EliminateSection", "destroyView remove pathPainter", null);
                View view2 = eliminateSection.w;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pathPainter");
                    view2 = null;
                }
                if (view2 instanceof View) {
                    view = view2;
                }
                if (view != null) {
                    eliminateSection.u0(view);
                    return;
                }
                return;
            case 7:
                svk svk = (svk) this.b;
                Intrinsics.checkNotNullParameter(svk, "this$0");
                svk.a();
                return;
            default:
                MemoriesActivity memoriesActivity = (MemoriesActivity) this.b;
                synchronized (memoriesActivity.Q) {
                    memoriesActivity.s0(true);
                }
                return;
        }
    }
}
