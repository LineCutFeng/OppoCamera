package com.oplus.tbluniformeditor.plugins.aieliminate.engine;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.antispam.client.AntiSpamCallback;
import com.oplus.aiunit.antispam.client.AntiSpamClient;
import com.oplus.aiunit.antispam.client.AntiSpamResult;
import com.oplus.aiunit.antispam.image.AntiSpamImageCallback;
import com.oplus.aiunit.antispam.image.AntiSpamImageClient;
import com.oplus.aiunit.antispam.image.AntiSpamImageResult;
import com.oplus.aiunit.core.data.DetectData;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.iyl;
import com.oplus.tbluniformeditor.plugins.aieliminate.engine.AIAntiSpamClient;

/* loaded from: classes12.dex */
public class AIAntiSpamClient {
    private static final int CONTENT_SENSITIVE = 1;
    private static final String SCENE_ID = "900001";
    private static final String TAG = "AIAntiSpamClient";
    private final Context mContext;
    private AntiSpamImageClient mImageClient;
    private AntiSpamClient mTextClient;

    /* loaded from: classes12.dex */
    public interface Callback {
        void onResult(boolean z);
    }

    public AIAntiSpamClient(Context context) {
        this.mContext = context.getApplicationContext();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$checkContent$0(Callback callback, Bitmap bitmap, boolean z) {
        if (z) {
            callback.onResult(true);
        } else {
            checkImage(bitmap, callback);
        }
    }

    public void checkContent(Bitmap bitmap, String str, Callback callback) {
        checkText(str, new Callback(callback, bitmap) { // from class: com.oplus.aiunit.vision.j
            public final /* synthetic */ AIAntiSpamClient.Callback b;
            public final /* synthetic */ Bitmap c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // com.oplus.tbluniformeditor.plugins.aieliminate.engine.AIAntiSpamClient.Callback
            public final void onResult(boolean z) {
                AIAntiSpamClient.this.lambda$checkContent$0(this.b, this.c, z);
            }
        });
    }

    public void checkImage(Bitmap bitmap, final Callback callback) {
        cj0.c(TAG, "[checkImage] image:" + bitmap);
        if (!isSpamImageEnable()) {
            callback.onResult(false);
            cj0.c(TAG, "[checkImage] not support");
            return;
        }
        if (this.mImageClient == null) {
            this.mImageClient = new AntiSpamImageClient(this.mContext);
        }
        final long currentTimeMillis = System.currentTimeMillis();
        try {
            this.mImageClient.checkImage(bitmap, SCENE_ID, new AntiSpamImageCallback() { // from class: com.oplus.tbluniformeditor.plugins.aieliminate.engine.AIAntiSpamClient.1
                @Override // com.oplus.aiunit.antispam.image.AntiSpamImageCallback
                public void onFailure(int i, @Nullable String str) {
                    cj0.f(AIAntiSpamClient.TAG, dl2.a("[onFailure] error, code:", i, ", message:", str), null);
                    callback.onResult(false);
                }

                @Override // com.oplus.aiunit.antispam.image.AntiSpamImageCallback
                public void onSuccess(AntiSpamImageResult antiSpamImageResult) {
                    boolean z = false;
                    if (antiSpamImageResult == null) {
                        cj0.f(AIAntiSpamClient.TAG, "[checkImage] error, result is null", null);
                    } else if (antiSpamImageResult.getStatus().intValue() == 1) {
                        z = true;
                    }
                    cj0.c(AIAntiSpamClient.TAG, "[checkImage.onSuccess] isSensitive:" + z + ",cost " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
                    callback.onResult(z);
                }
            });
        } catch (Exception e) {
            cj0.f(TAG, "[checkImage] error", e);
        }
    }

    public void checkText(String str, final Callback callback) {
        cj0.c(TAG, "[checkText] text:" + str);
        if (iyl.a(str)) {
            callback.onResult(false);
        } else if (!isSpamTextEnable()) {
            callback.onResult(false);
            cj0.c(TAG, "[checkText] not support");
        } else {
            if (this.mTextClient == null) {
                this.mTextClient = new AntiSpamClient(this.mContext, AntiSpamClient.getDetectName());
            }
            final long currentTimeMillis = System.currentTimeMillis();
            try {
                this.mTextClient.checkText(str, SCENE_ID, true, new AntiSpamCallback() { // from class: com.oplus.tbluniformeditor.plugins.aieliminate.engine.AIAntiSpamClient.2
                    @Override // com.oplus.aiunit.antispam.client.AntiSpamCallback
                    public void onFailure(int i, @Nullable String str2) {
                        cj0.f(AIAntiSpamClient.TAG, dl2.a("[checkText.onFailure] error, code:", i, ", message:", str2), null);
                        callback.onResult(false);
                    }

                    @Override // com.oplus.aiunit.antispam.client.AntiSpamCallback
                    public void onProcess(@NonNull AntiSpamResult antiSpamResult) {
                        cj0.c(AIAntiSpamClient.TAG, "[checkText.onProcess] antiSpamResult:" + antiSpamResult.getMsg());
                    }

                    @Override // com.oplus.aiunit.antispam.client.AntiSpamCallback
                    public void onSuccess(AntiSpamResult antiSpamResult) {
                        boolean z = false;
                        if (antiSpamResult == null) {
                            cj0.f(AIAntiSpamClient.TAG, "[checkText] error, result is null", null);
                        } else if (antiSpamResult.getStatus().intValue() == 1) {
                            z = true;
                        }
                        cj0.c(AIAntiSpamClient.TAG, "[checkText.onSuccess] isSensitive:" + z + ",cost " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
                        callback.onResult(z);
                    }
                });
            } catch (Exception e) {
                cj0.f(TAG, "[checkText] error", e);
            }
        }
    }

    public boolean isSpamImageEnable() {
        try {
            DetectData detectData = AISettings.getDetectData(this.mContext, AntiSpamImageClient.getDetectName());
            cj0.c(TAG, "[isEnable] plugin State:" + detectData);
            return detectData.isAvailable();
        } catch (Exception e) {
            cj0.f(TAG, "[isEnable] error", e);
            return false;
        }
    }

    public boolean isSpamTextEnable() {
        try {
            DetectData detectData = AISettings.getDetectData(this.mContext, AntiSpamClient.getDetectName());
            cj0.c(TAG, "[isEnable] plugin State:" + detectData);
            return detectData.isAvailable();
        } catch (Exception e) {
            cj0.f(TAG, "[isEnable] error", e);
            return false;
        }
    }

    public void release() {
        AntiSpamImageClient antiSpamImageClient = this.mImageClient;
        if (antiSpamImageClient != null) {
            antiSpamImageClient.destroy();
        }
        AntiSpamClient antiSpamClient = this.mTextClient;
        if (antiSpamClient != null) {
            antiSpamClient.destroy();
        }
    }
}
