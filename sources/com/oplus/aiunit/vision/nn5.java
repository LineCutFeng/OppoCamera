package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.andes.photos.kit.search.common.DataObserver$Operation;
import com.oplus.dmp.sdk.SearchManager;
import com.oplus.dmp.sdk.analyzer.IAnalyzer;
import com.oplus.dmp.sdk.client.SearchClient;
import com.oplus.dmp.sdk.index.IndexError;
import com.oplus.dmp.sdk.index.IndexProxy;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: DmpProxy.java */
/* loaded from: classes7.dex */
public final class nn5 {

    /* renamed from: a  reason: collision with root package name */
    public SearchManager f7663a;
    public pma f;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public p8a e = new x95();
    public float g = 0.0f;
    public boolean h = true;
    public IAnalyzer i = null;

    /* compiled from: DmpProxy.java */
    /* loaded from: classes7.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f7664a;

        static {
            int[] iArr = new int[DataObserver$Operation.values().length];
            f7664a = iArr;
            try {
                iArr[DataObserver$Operation.INSERT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7664a[DataObserver$Operation.UPDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7664a[DataObserver$Operation.DELETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7664a[DataObserver$Operation.SYNCHRONIZE_ALL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: DmpProxy.java */
    /* loaded from: classes7.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public static final nn5 f7665a = new nn5();
    }

    public nn5() {
        new ArrayList();
    }

    public static void d(IndexError indexError, DataObserver$Operation dataObserver$Operation, int i) {
        if (indexError.isSuccess()) {
            yzb.a("DmpProxy", "[handleErrorInfo] " + dataObserver$Operation + " success! count: " + i);
            return;
        }
        yzb.h("DmpProxy", "[handleErrorInfo] " + dataObserver$Operation + " failed: " + indexError.errorToString());
    }

    public final IAnalyzer a() {
        IAnalyzer iAnalyzer = this.i;
        if (iAnalyzer != null) {
            return iAnalyzer;
        }
        SearchManager searchManager = this.f7663a;
        if (searchManager == null) {
            yzb.h("DmpProxy", "[getAnalyzer] mSearchManager == null.");
            return null;
        }
        if (searchManager.isRemoteServiceAvailable()) {
            yzb.a("DmpProxy", "[getAnalyzer] return remote Analyzer.");
            this.i = this.f7663a.getAnalyzer();
        } else {
            yzb.a("DmpProxy", "[getAnalyzer] return Local Analyzer.");
            this.i = this.f7663a.getLocalAnalyzer();
        }
        return this.i;
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x057a  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0583  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.m0b b(java.lang.String r17) {
        /*
        // Method dump skipped, instructions count: 1415
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nn5.b(java.lang.String):com.oplus.aiunit.vision.m0b");
    }

    public final IndexProxy c(String str) {
        SearchClient client;
        HashMap hashMap = this.b;
        IndexProxy indexProxy = (IndexProxy) hashMap.get(str);
        if (indexProxy != null) {
            return indexProxy;
        }
        SearchManager searchManager = this.f7663a;
        if (searchManager == null || (client = searchManager.getClient(str)) == null) {
            return null;
        }
        IndexProxy indexProxy2 = client.getIndexProxy();
        if (indexProxy2 != null) {
            hashMap.put(str, indexProxy2);
        }
        return client.getIndexProxy();
    }

    public final void e(float f) {
        this.h = true;
        this.g = f;
        Context d = tt0.d();
        d.getSharedPreferences("ANDES_SEARCH_KIT", 0).edit().putFloat("sp_current_sync_ratio", this.g).apply();
    }
}
