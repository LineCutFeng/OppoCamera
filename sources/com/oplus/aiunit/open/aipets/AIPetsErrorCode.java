package com.oplus.aiunit.open.aipets;

import com.oplus.aiunit.aikit.base.constants.RequestParamConstant;

/* loaded from: classes7.dex */
public enum AIPetsErrorCode {
    OK(0),
    JSON_PARSING_ERROR(800001),
    PLUGIN_NO_RESPONSE(RequestParamConstant.ERROR_CODE_AIUNIT_INNER_ERROR),
    SDK_RUNTIME_ERROR(RequestParamConstant.ERROR_CODE_NETWORK_NOT_CONNECT);
    
    private final int value;

    AIPetsErrorCode(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
