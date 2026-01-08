package com.heytap.nearx.cloudconfig.api;

import com.heytap.nearx.cloudconfig.bean.ConfigData;
import java.util.List;
import kotlin.Metadata;

/* compiled from: IConfigStateListener.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0000H&J\u0016\u0010\u0005\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u0016\u0010\t\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\n0\u0007H&J,\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J \u0010\u0012\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\rH&J \u0010\u0014\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\rH&J(\u0010\u0016\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\nH&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\nH&J\u0016\u0010\u0019\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\nH&¨\u0006\u001c"}, d2 = {"Lcom/heytap/nearx/cloudconfig/api/IConfigStateListener;", "", "addConfigStateListener", "", "stateListener", "onCacheConfigLoaded", "configIdList", "", "Lcom/heytap/nearx/cloudconfig/bean/ConfigData;", "onConfigBuild", "", "onConfigLoadFailed", "configType", "", "configId", "errorCode", "e", "", "onConfigLoading", "status", "onConfigNewVersion", "version", "onConfigUpdated", "path", "onConfigVersionChecking", "onHardCodeLoaded", "onNetStateChanged", "networkType", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public interface IConfigStateListener {

    /* compiled from: IConfigStateListener.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void onConfigLoadFailed$default(IConfigStateListener iConfigStateListener, int i, String str, int i2, Throwable th, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 8) != 0) {
                    th = null;
                }
                iConfigStateListener.onConfigLoadFailed(i, str, i2, th);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onConfigLoadFailed");
        }
    }

    void addConfigStateListener(IConfigStateListener iConfigStateListener);

    void onCacheConfigLoaded(List<ConfigData> list);

    void onConfigBuild(List<String> list);

    void onConfigLoadFailed(int i, String str, int i2, Throwable th);

    void onConfigLoading(int i, String str, int i2);

    void onConfigNewVersion(int i, String str, int i2);

    void onConfigUpdated(int i, String str, int i2, String str2);

    void onConfigVersionChecking(String str);

    void onHardCodeLoaded(List<ConfigData> list);

    void onNetStateChanged(String str);
}
