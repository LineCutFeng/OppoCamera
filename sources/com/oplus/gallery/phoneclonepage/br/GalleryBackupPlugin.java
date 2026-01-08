package com.oplus.gallery.phoneclonepage.br;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.cj1;
import com.oplus.aiunit.vision.i4a;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.yge;
import com.oplus.aiunit.vision.zi1;
import com.oplus.backup.sdk.common.host.BREngineConfig;
import com.oplus.backup.sdk.component.BRPluginHandler;
import com.oplus.backup.sdk.component.plugin.BackupPlugin;
import com.oplus.backup.sdk.host.listener.ProgressHelper;
import com.oplus.gallery.phoneclonepage.br.GalleryBackupPlugin;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public class GalleryBackupPlugin extends BackupPlugin {
    private static final String TAG = "GalleryBackupPlugin";
    private BREngineConfig mBREngineConfig;
    private BRPluginHandler mBRPluginHandler;
    private int mCompleteCount;
    private i4a[] mComponents = null;
    private i4a mCurrentComponent = null;
    private boolean mOnCanceled = false;
    private int mErrorCode = 0;

    /* access modifiers changed from: private */
    public /* synthetic */ String lambda$onDestroy$0(int i) {
        return yge.a(new StringBuilder("[onDestroy] mErrorCode: "), this.mErrorCode, " finalErrorCode: ", i);
    }

    @Override // com.oplus.backup.sdk.component.plugin.IBRPlugin
    public void onBackup(Bundle bundle) {
        kg8.d(TAG, "onBackup");
        String backupRootPath = this.mBREngineConfig.getBackupRootPath();
        Bundle bundle2 = new Bundle();
        Context context = getContext();
        int i = 0;
        while (true) {
            i4a[] i4aArr = this.mComponents;
            if (i < i4aArr.length && !this.mOnCanceled) {
                i4a i4a = i4aArr[i];
                this.mCurrentComponent = i4a;
                String a2 = i4a.a(context, this, backupRootPath);
                kg8.b(TAG, 3, "[onBackup] mCurrentComponent: " + this.mCurrentComponent + " result: " + a2);
                ProgressHelper.putMaxCount(bundle2, this.mComponents.length);
                if ("success".equals(a2)) {
                    int i2 = this.mCompleteCount + 1;
                    this.mCompleteCount = i2;
                    ProgressHelper.putCompletedCount(bundle2, i2);
                    this.mBRPluginHandler.updateProgress(bundle2);
                } else {
                    this.mErrorCode = cj1.d(this.mCurrentComponent, this.mErrorCode);
                }
                i++;
            } else {
                return;
            }
        }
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
            int i = this.mErrorCode;
            kg8.c(TAG, 3, new Function0(i) { // from class: com.oplus.aiunit.vision.bj8
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return GalleryBackupPlugin.a(GalleryBackupPlugin.this, this.b);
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
        kg8.d(TAG, "onPreview");
        Bundle bundle2 = new Bundle();
        ProgressHelper.putMaxCount(bundle2, this.mComponents.length);
        return bundle2;
    }

    @Override // com.oplus.backup.sdk.component.plugin.IBRPlugin
    public void onContinue(Bundle bundle) {
    }

    @Override // com.oplus.backup.sdk.component.plugin.IBRPlugin
    public void onPause(Bundle bundle) {
    }
}
