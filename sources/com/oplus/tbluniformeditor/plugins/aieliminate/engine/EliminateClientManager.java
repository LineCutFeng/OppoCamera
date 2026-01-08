package com.oplus.tbluniformeditor.plugins.aieliminate.engine;

import android.content.Context;
import androidx.annotation.WorkerThread;

/* loaded from: classes12.dex */
public class EliminateClientManager {
    private final AICompleteClient mCompleteClient;
    private final Context mContext;
    private final AIInteractiveSegmentClient mInteractiveSegmentClient;
    private final AIPasserbyDetectClient mPasserbyDetectClient;
    private final AISegmentationClient mSegmentationClient;
    private final AISignificanceSegmentClient mSignificanceSegmentClient = new AISignificanceSegmentClient();
    private final AIContourClient mContourClient = new AIContourClient();

    public EliminateClientManager(Context context) {
        this.mContext = context;
        this.mSegmentationClient = new AISegmentationClient(context);
        this.mInteractiveSegmentClient = new AIInteractiveSegmentClient(context);
        this.mCompleteClient = new AICompleteClient(context);
        this.mPasserbyDetectClient = new AIPasserbyDetectClient(context);
    }

    public AICompleteClient getCompleteClient() {
        return this.mCompleteClient;
    }

    public AIContourClient getContourClient() {
        return this.mContourClient;
    }

    public AIInteractiveSegmentClient getInteractiveSegmentClient() {
        return this.mInteractiveSegmentClient;
    }

    public AIPasserbyDetectClient getPasserbyDetectClient() {
        return this.mPasserbyDetectClient;
    }

    public AISegmentationClient getSegmentationClient() {
        return this.mSegmentationClient;
    }

    public AISignificanceSegmentClient getSignificanceSegmentClient() {
        return this.mSignificanceSegmentClient;
    }

    @WorkerThread
    public void init() {
        this.mSegmentationClient.init();
        this.mSignificanceSegmentClient.init(this.mContext);
        this.mContourClient.init(this.mContext);
        this.mCompleteClient.init();
    }

    @WorkerThread
    public void release() {
        this.mSegmentationClient.release();
        this.mSignificanceSegmentClient.release();
        this.mInteractiveSegmentClient.release();
        this.mContourClient.release();
        this.mCompleteClient.release();
        this.mPasserbyDetectClient.release();
    }
}
