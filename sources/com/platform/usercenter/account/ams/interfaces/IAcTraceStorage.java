package com.platform.usercenter.account.ams.interfaces;

import com.platform.usercenter.account.ams.trace.Chain;
import java.util.List;

/* loaded from: classes4.dex */
public interface IAcTraceStorage {
    void clearTraceChain();

    List<Chain> getTraceChainAll();

    long getTraceConfig(String str, long j);

    void removeTraceChain(String str);

    void removeTraceConfig(String str);

    void saveTraceChain(Chain chain);

    void saveTraceConfig(String str, long j);
}
