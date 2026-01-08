package com.baidu.platform.comapi.store;

import com.baidu.platform.comapi.cache.sp.AbsStoreClient;
import com.baidu.platform.comapi.cache.sp.SpStorageConfig;

/* compiled from: AbsMapConfigClient.java */
/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class a extends AbsStoreClient {
    public a(String str) {
        super(new SpStorageConfig.Builder().setStorageName("map_config_record").setCacheModel(true).build(), str);
    }
}
