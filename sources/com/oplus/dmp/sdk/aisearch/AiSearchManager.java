package com.oplus.dmp.sdk.aisearch;

import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.lda;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.DMPAbilityService;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.dmp.sdk.connector.AIServiceProxy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes5.dex */
public final class AiSearchManager implements RagAgent {
    private static final String ABILITY_NAME_AI_SEARCH;
    private static final String ABILITY_NAME_DOWNLOAD_MODEL;
    private static final int DOWNLOAD_MODEL_STATE_END;
    private static final int DOWNLOAD_MODEL_STATE_FINISHED;
    private static final int DOWNLOAD_MODEL_STATE_PROGRESS;
    private static final int DOWNLOAD_MODEL_STATE_SETUP;
    private static final int DOWNLOAD_MODEL_STATE_START;
    private static final String KEY_AI_SEARCH_ACTION_INTENT;
    private static final String KEY_AI_SEARCH_CONTENT;
    private static final String KEY_AI_SEARCH_DOC_INFO;
    private static final String KEY_AI_SEARCH_ERROR_CODE;
    private static final String KEY_AI_SEARCH_ERROR_MSG;
    private static final String KEY_AI_SEARCH_IS_COMPLETED;
    private static final String KEY_AI_SEARCH_QUERY_ID;
    private static final String KEY_DOWNLOAD_MODEL_ERROR_CODE;
    private static final String KEY_DOWNLOAD_MODEL_ERROR_MESSAGE;
    private static final String KEY_DOWNLOAD_MODEL_PROGRESS_CURRENT;
    private static final String KEY_DOWNLOAD_MODEL_PROGRESS_PERCENT;
    private static final String KEY_DOWNLOAD_MODEL_PROGRESS_TOTAL;
    private static final String KEY_DOWNLOAD_MODEL_STATE;
    private static final String KEY_QUERY;
    private static final String KEY_QUERY_PARAMS;
    private static final String TAG;
    public static final Companion Companion = new Companion(null);
    private static final AiSearchManager INSTANCE = new AiSearchManager();
    private final AIServiceProxy mAISearchServiceProxy = new AIServiceProxy();
    private final CoroutineScope mainScope = CoroutineScopeKt.MainScope();
    private final DMPAbilityService abilityService = new DMPAbilityService();

    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AiSearchManager getInstance() {
            return AiSearchManager.INSTANCE;
        }
    }

    public final void aiSearchCallback(int i, IdoAiSearchCallback idoAiSearchCallback, Bundle bundle) {
        String str;
        String str2;
        String str3;
        String str4;
        if (i == -4) {
            idoAiSearchCallback.onResult(i, "", "", true, "", "", null);
        } else if (bundle == null) {
            idoAiSearchCallback.onResult(-6, "", "", true, "", "", null);
        } else {
            int i2 = bundle.getInt("errorCode");
            String string = bundle.getString("content");
            if (string == null) {
                str = "";
            } else {
                str = string;
            }
            String string2 = bundle.getString("docInfo");
            if (string2 == null) {
                str2 = "";
            } else {
                str2 = string2;
            }
            boolean z = bundle.getBoolean("isCompleted");
            String string3 = bundle.getString("errorMsg");
            if (string3 == null) {
                str3 = "";
            } else {
                str3 = string3;
            }
            String string4 = bundle.getString("queryId");
            if (string4 == null) {
                str4 = "";
            } else {
                str4 = string4;
            }
            idoAiSearchCallback.onResult(i2, str, str2, z, str3, str4, (Intent) bundle.getParcelable("actionIntent"));
        }
    }

    public final void downloadModelCallback(IAiSearchDownloadCallback iAiSearchDownloadCallback, Bundle bundle) {
        String str = "";
        if (bundle == null) {
            iAiSearchDownloadCallback.onEnd(-6, str);
            return;
        }
        int i = bundle.getInt("state");
        Logger.d(TAG, bic.a("downloadModel state=", i), new Object[0]);
        if (i == 1) {
            iAiSearchDownloadCallback.onStart();
        } else if (i == 2) {
            iAiSearchDownloadCallback.onSetup();
        } else if (i == 3) {
            iAiSearchDownloadCallback.onProgress(new ParamPackage(bundle.getLong(KEY_DOWNLOAD_MODEL_PROGRESS_CURRENT), bundle.getLong(KEY_DOWNLOAD_MODEL_PROGRESS_PERCENT), bundle.getLong(KEY_DOWNLOAD_MODEL_PROGRESS_TOTAL)));
        } else if (i == 4) {
            iAiSearchDownloadCallback.onFinished();
        } else if (i == 5) {
            int i2 = bundle.getInt("errorCode");
            String string = bundle.getString("errorMessage");
            if (string != null) {
                str = string;
            }
            iAiSearchDownloadCallback.onEnd(i2, str);
        }
    }

    @Override // com.oplus.dmp.sdk.aisearch.RagAgent
    public void aiSearchSatisfaction(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "queryId");
        try {
            this.mAISearchServiceProxy.aiSearchSatisfaction(str, i);
        } catch (RemoteException e) {
            Logger.e(TAG, lda.b("indexAvailable failed: ", e.getMessage()), new Object[0]);
        }
    }

    @Override // com.oplus.dmp.sdk.aisearch.RagAgent
    public void doAiSearch(String str, Bundle bundle, IdoAiSearchCallback idoAiSearchCallback) {
        Intrinsics.checkNotNullParameter(str, "query");
        Intrinsics.checkNotNullParameter(idoAiSearchCallback, Constants.METHOD_CALLBACK);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.mainScope, null, null, new AiSearchManager$doAiSearch$1(bundle, this, idoAiSearchCallback, str, null), 3, null);
    }

    @Override // com.oplus.dmp.sdk.aisearch.RagAgent
    public void downloadModel(IAiSearchDownloadCallback iAiSearchDownloadCallback) {
        Intrinsics.checkNotNullParameter(iAiSearchDownloadCallback, Constants.METHOD_CALLBACK);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.mainScope, null, null, new AiSearchManager$downloadModel$1(this, iAiSearchDownloadCallback, null), 3, null);
    }

    @Override // com.oplus.dmp.sdk.aisearch.RagAgent
    public boolean indexAvailable() {
        try {
            return this.mAISearchServiceProxy.getIndexAvailable();
        } catch (RemoteException e) {
            Logger.e(TAG, lda.b("indexAvailable failed: ", e.getMessage()), new Object[0]);
            return false;
        }
    }

    @Override // com.oplus.dmp.sdk.aisearch.RagAgent
    public void initAiSearch(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.mAISearchServiceProxy.initAiSearch(bundle);
    }

    @Override // com.oplus.dmp.sdk.aisearch.RagAgent
    public boolean isAiSearchSupported() {
        try {
            return this.mAISearchServiceProxy.isAiSearchSupported();
        } catch (RemoteException e) {
            Logger.e(TAG, lda.b("isAiSearchSupported failed: ", e.getMessage()), new Object[0]);
            return false;
        }
    }

    @Override // com.oplus.dmp.sdk.aisearch.RagAgent
    public boolean isModelDownloading() {
        try {
            return this.mAISearchServiceProxy.isModelDownloading();
        } catch (RemoteException e) {
            Logger.e(TAG, lda.b("isModelDownloading failed: ", e.getMessage()), new Object[0]);
            return false;
        }
    }

    @Override // com.oplus.dmp.sdk.aisearch.RagAgent
    public boolean isNeedDownloadModel() {
        try {
            return this.mAISearchServiceProxy.isNeedDownloadModel();
        } catch (RemoteException e) {
            Logger.e(TAG, lda.b("isNeedDownloadModel failed: ", e.getMessage()), new Object[0]);
            return false;
        }
    }

    @Override // com.oplus.dmp.sdk.aisearch.RagAgent
    public void release() {
        Logger.i(TAG, "release", new Object[0]);
        this.abilityService.unbind();
    }

    @Override // com.oplus.dmp.sdk.aisearch.RagAgent
    public boolean stopAiSearch() {
        try {
            return this.mAISearchServiceProxy.getStopAiSearch();
        } catch (RemoteException e) {
            Logger.e(TAG, lda.b("stopAiSearch failed: ", e.getMessage()), new Object[0]);
            return false;
        }
    }
}
