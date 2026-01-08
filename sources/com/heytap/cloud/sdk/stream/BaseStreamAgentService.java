package com.heytap.cloud.sdk.stream;

import com.heytap.cloud.sdk.AgentService;
import com.oplus.aiunit.vision.vdl;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public abstract class BaseStreamAgentService extends AgentService {
    public abstract void I();

    public abstract void J();

    public abstract void K(ArrayList arrayList);

    public abstract ArrayList<StreamSyncFileParams> L(ArrayList<StreamSyncFileParams> arrayList);

    public abstract boolean M(ArrayList<StreamSyncFileParams> arrayList);

    public abstract boolean N(ArrayList<StreamSyncFileParams> arrayList);

    public abstract void O(StreamSyncFileParams streamSyncFileParams);

    public abstract boolean P(StreamSyncFileParams streamSyncFileParams);

    public abstract void Q(StreamSyncFileParams streamSyncFileParams);

    public abstract boolean R(StreamSyncFileParams streamSyncFileParams);

    public abstract void S(StreamSyncFileParams streamSyncFileParams);

    public abstract boolean T(StreamSyncFileParams streamSyncFileParams);

    public abstract void U();

    @Override // com.heytap.cloud.sdk.AgentService
    public final void n() {
        this.f1498a = new AgentService.a(this, getMainLooper(), new vdl(this, this.d.getLooper()), new vdl(this, this.b.getLooper()), new vdl(this, this.c.getLooper()));
    }
}
