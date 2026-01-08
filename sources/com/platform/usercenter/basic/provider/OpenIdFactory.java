package com.platform.usercenter.basic.provider;

import android.annotation.SuppressLint;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class OpenIdFactory implements IOpenIdFactory {
    @SuppressLint({"StaticFieldLeak"})
    private static volatile OpenIdFactory mFactory;
    private final Context mContext;
    private final List<IOpenIdProvider> mProviderList;

    private OpenIdFactory(Context context) {
        this.mContext = context;
        ArrayList arrayList = new ArrayList();
        this.mProviderList = arrayList;
        arrayList.add(new InternalOpenIdProvider(context));
    }

    public static OpenIdFactory getInstance(Context context) {
        if (mFactory == null) {
            synchronized (OpenIdFactory.class) {
                if (mFactory == null) {
                    mFactory = new OpenIdFactory(context);
                }
            }
        }
        return mFactory;
    }

    @Override // com.platform.usercenter.basic.provider.IOpenIdFactory
    public void addProvider(IOpenIdProvider iOpenIdProvider) {
        this.mProviderList.add(this.mProviderList.size() - 1, iOpenIdProvider);
    }

    public <T> T iterator() {
        for (IOpenIdProvider iOpenIdProvider : this.mProviderList) {
            T t = (T) iOpenIdProvider.create();
            if (t != null) {
                return t;
            }
        }
        return null;
    }
}
