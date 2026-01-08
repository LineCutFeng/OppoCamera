package com.oplus.aiunit.vision;

import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentManager;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudBizError;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.oplus.aiunit.vision.utc;
import com.oplus.cloudkitlib.metadata.b;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.supertext.core.view.InvokeTextView;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class ff3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4108a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ff3(int i, Object obj, Object obj2) {
        this.f4108a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f4108a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                b bVar = (b) obj2;
                jnl jnl = (jnl) obj;
                Intrinsics.checkNotNullParameter(bVar, "$metaDataListener");
                Intrinsics.checkNotNullParameter(jnl, "$syncLock");
                kg8.e("CloudDebugUtil", "recoveryMetaData debug on RECOVERY_NETWORK_ERROR", null);
                CloudKitError cloudKitError = new CloudKitError(-1, "debug error", CloudBizError.NETWORK);
                bVar.e(cloudKitError);
                jnl.a(new lnl(cloudKitError));
                return;
            case 1:
                he0 he0 = (he0) obj2;
                utc.b bVar2 = (utc.b) obj;
                Intrinsics.checkNotNullParameter(he0, "this$0");
                Intrinsics.checkNotNullParameter(bVar2, "$it");
                String fue = t1l.N0.c(bVar2.f10973a).toString();
                Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
                he0.getClass();
                if3.b("jumpToMemoriesDetail, path = ", fue, "AlbumCreateMemoryOperation", null);
                WeakReference<BaseActivity> weakReference = he0.j;
                if (weakReference == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentActivityRef");
                    weakReference = null;
                }
                BaseActivity baseActivity = weakReference.get();
                if (baseActivity != null) {
                    FragmentManager supportFragmentManager = baseActivity.getSupportFragmentManager();
                    int i2 = R$id.base_fragment_container;
                    Bundle bundle = new Bundle();
                    bundle.putString("album_title", he0.m);
                    bundle.putString("media-path", fue);
                    pkh pkh = new pkh("router://main/memories_detail_fragment");
                    int[] iArr = BaseFragment.B;
                    Intrinsics.checkNotNull(supportFragmentManager);
                    if (i58.e(supportFragmentManager, null, i2, pkh, null, null, bundle, baseActivity, true, iArr, 0, 537) != null) {
                        return;
                    }
                }
                kg8.o("AlbumCreateMemoryOperation", "jumpToMemoriesDetail, activity = null", null);
                Unit unit = Unit.INSTANCE;
                return;
            default:
                InvokeTextView invokeTextView = (InvokeTextView) obj2;
                int i3 = InvokeTextView.v;
                Intrinsics.checkNotNullParameter(invokeTextView, "this$0");
                invokeTextView.onTouchEvent((MotionEvent) obj);
                if (Build.VERSION.SDK_INT > 33) {
                    invokeTextView.f();
                    return;
                }
                return;
        }
    }
}
