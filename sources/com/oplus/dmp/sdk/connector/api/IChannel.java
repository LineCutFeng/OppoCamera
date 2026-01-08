package com.oplus.dmp.sdk.connector.api;

import android.os.Bundle;
import com.oplus.dmp.sdk.connector.api.IResponse;

/* loaded from: classes5.dex */
public interface IChannel<Response> {
    Response call(String str, Bundle bundle);

    IResponse.IWrapper<Response> getResponseWrapper();

    ISite getSite();
}
