package com.oplus.coreapp.appfeature;

import android.net.Uri;
import com.oplus.coreapp.appfeature.AppFeatureProviderUtils;
import java.util.ArrayList;

/* compiled from: AppFeatureCache.java */
/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final AppFeatureProviderUtils.CACHE_MODE f13284a = AppFeatureProviderUtils.CACHE_MODE.CACHE_AND_DB;

    static {
        new ArrayList();
        Uri.parse("content://com.oplus.customize.coreapp.configmanager.configprovider.AppFeatureProvider").buildUpon().appendPath("app_feature").build();
    }
}
