package com.baidu.mapauto.auth;

import java.util.Map;

/* loaded from: classes.dex */
public interface ILicenseAuthListener {
    void onError(int i, String str, Exception exc);

    void onSuccess(Map<String, Integer> map);
}
