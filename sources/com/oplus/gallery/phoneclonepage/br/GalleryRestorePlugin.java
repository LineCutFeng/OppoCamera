package com.oplus.gallery.phoneclonepage.br;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.oplus.aiunit.vision.cj1;
import com.oplus.aiunit.vision.i4a;
import com.oplus.aiunit.vision.jii;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kii;
import com.oplus.aiunit.vision.nk1;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yge;
import com.oplus.aiunit.vision.yxh;
import com.oplus.aiunit.vision.zi1;
import com.oplus.backup.sdk.common.host.BREngineConfig;
import com.oplus.backup.sdk.component.BRPluginHandler;
import com.oplus.backup.sdk.component.plugin.RestorePlugin;
import com.oplus.backup.sdk.host.listener.ProgressHelper;
import com.oplus.gallery.phoneclonepage.br.GalleryRestorePlugin;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* loaded from: classes9.dex */
public class GalleryRestorePlugin extends RestorePlugin {
    private static final String TAG = "GalleryRestorePlugin";
    private BREngineConfig mBREngineConfig;
    private BRPluginHandler mBRPluginHandler;
    private int mCompleteCount;
    private i4a[] mComponents = null;
    private i4a mCurrentComponent = null;
    private boolean mOnCanceled = false;
    private int mErrorCode = 0;

    /* access modifiers changed from: private */
    public /* synthetic */ String lambda$onDestroy$0(int i) {
        return yge.a(new StringBuilder("[onDestroy] mErrorCode: "), this.mErrorCode, " finalErrorCode", i);
    }

    @Override // com.oplus.backup.sdk.component.plugin.IBRPlugin
    public void onCancel(Bundle bundle) {
        kg8.d(TAG, "onCancel");
        this.mOnCanceled = true;
        i4a i4a = this.mCurrentComponent;
        if (i4a != null) {
            i4a.onCancel();
        }
    }

    @Override // com.oplus.backup.sdk.component.plugin.AbstractPlugin
    public void onCreate(Context context, BRPluginHandler bRPluginHandler, BREngineConfig bREngineConfig) {
        super.onCreate(context, bRPluginHandler, bREngineConfig);
        kg8.d(TAG, "onCreate");
        this.mCompleteCount = 0;
        this.mComponents = zi1.e();
        this.mBRPluginHandler = bRPluginHandler;
        this.mBREngineConfig = bREngineConfig;
        this.mOnCanceled = false;
    }

    @Override // com.oplus.backup.sdk.component.plugin.IBRPlugin
    public Bundle onDestroy(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        int b = cj1.b(this.mComponents.length, this.mCompleteCount, this.mErrorCode, this.mOnCanceled);
        ProgressHelper.putBRResult(bundle2, b);
        if (b == 2) {
            int i = -this.mErrorCode;
            kg8.c(TAG, 3, new Function0(i) { // from class: com.oplus.aiunit.vision.um8
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return GalleryRestorePlugin.a(GalleryRestorePlugin.this, this.b);
                }
            });
            bundle2.putInt(ProgressHelper.BR_ERROR_CODE, i);
            bundle2.putString(ProgressHelper.BR_ERROR_MSG, "");
        }
        ProgressHelper.putMaxCount(bundle2, this.mComponents.length);
        ProgressHelper.putCompletedCount(bundle2, this.mCompleteCount);
        kg8.d(TAG, "onDestroy result: " + bundle2);
        return bundle2;
    }

    @Override // com.oplus.backup.sdk.component.plugin.IBRPlugin
    public Bundle onPrepare(Bundle bundle) {
        return null;
    }

    @Override // com.oplus.backup.sdk.component.plugin.IBRPlugin
    public Bundle onPreview(Bundle bundle) {
        return null;
    }

    @Override // com.oplus.backup.sdk.component.plugin.IBRPlugin
    public void onRestore(Bundle bundle) {
        kg8.e(TAG, "onRestore", null);
        String restoreRootPath = this.mBREngineConfig.getRestoreRootPath();
        Bundle bundle2 = new Bundle();
        Context context = getContext();
        jii value = jii.d.getValue();
        value.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        kg8.e("RecoveryAIData", "cancelAndWaitEnd start", null);
        synchronized (value.b) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = 0;
            while (j < 30000 && !value.c) {
                if (!value.f5911a.isEmpty()) {
                    Iterator<nk1> it = value.f5911a.iterator();
                    while (it.hasNext()) {
                        it.next().b = true;
                    }
                }
                value.b.wait(2000);
                j = SystemClock.elapsedRealtime() - elapsedRealtime;
                kg8.e("RecoveryAIData", "cancelAndWaitEnd waitTime " + j + ' ' + value.c, null);
            }
            Unit unit = Unit.INSTANCE;
        }
        int i = 0;
        jii.a(context, "", true, false);
        kg8.e("RecoveryAIData", "cancelAndWaitEnd end", null);
        while (true) {
            i4a[] i4aArr = this.mComponents;
            if (i >= i4aArr.length || this.mOnCanceled) {
                break;
            }
            i4a i4a = i4aArr[i];
            this.mCurrentComponent = i4a;
            String b = i4a.b(context, this, restoreRootPath);
            StringBuilder a2 = yxh.a("onRestore result ", b, ",");
            a2.append(this.mCurrentComponent);
            kg8.e(TAG, a2.toString(), null);
            ProgressHelper.putMaxCount(bundle2, this.mComponents.length);
            if ("success".equals(b)) {
                int i2 = this.mCompleteCount + 1;
                this.mCompleteCount = i2;
                ProgressHelper.putCompletedCount(bundle2, i2);
                this.mBRPluginHandler.updateProgress(bundle2);
            } else {
                this.mErrorCode = cj1.d(this.mCurrentComponent, this.mErrorCode);
            }
            i++;
        }
        jii value2 = jii.d.getValue();
        value2.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new kii(true, value2, context, null), 2, null);
    }

    @Override // com.oplus.backup.sdk.component.plugin.IBRPlugin
    public void onContinue(Bundle bundle) {
    }

    @Override // com.oplus.backup.sdk.component.plugin.IBRPlugin
    public void onPause(Bundle bundle) {
    }
}
