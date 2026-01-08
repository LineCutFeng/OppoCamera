package com.oplus.aiunit.vision;

import android.util.Base64;
import com.baidu.platform.comapi.UIMsg;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public final class caj {

    /* renamed from: a  reason: collision with root package name */
    public static final String f2698a = new String(Base64.decode("Y29tLmNvbG9yb3Muc2F1LmFwcF91cGRhdGU=".getBytes(StandardCharsets.UTF_8), 2), StandardCharsets.UTF_8);
    public static final String b = new String(Base64.decode("b3Bwby5pbnRlbnQuYWN0aW9uLlNBVV9BUFBfSkFSX1VQR1JBREVfU0VSVklDRQ==".getBytes(StandardCharsets.UTF_8), 2), StandardCharsets.UTF_8);
    public static final String c = new String(Base64.decode("Y29tLmNvbG9yb3Muc2F1".getBytes(StandardCharsets.UTF_8), 2), StandardCharsets.UTF_8);
    public static final Map d = Collections.unmodifiableMap(new a());

    /* loaded from: classes4.dex */
    public class a extends HashMap {
        public a() {
            put(1001, "MSG_REQUEST_BIND_SERVICE");
            put(2001, "MSG_REQUEST_APP_CHECK_UPDATE");
            put(2002, "MSG_REQUEST_APP_START_DOWNLOAD");
            put(2003, "MSG_REQUEST_APP_PAUSED_DOWNLOAD");
            put(2004, "MSG_REQUEST_APP_RESUME_DOWNLOAD");
            put(2005, "MSG_REQUEST_APP_START_INSTALL");
            put(3001, "MSG_RESPONSE_APP_CHECK_RESULT");
            put(3002, "MSG_RESPONSE_APP_DOWNLOAD_SIZE_UPDATE");
            put(3003, "MSG_RESPONSE_APP_INSTALL_RESULT");
            put(3004, "MSG_RESPONSE_APP_INFO_UPDATE");
            put(1002, "MSG_REQUEST_UNBIND_SERVICE");
            put(2011, "MSG_REQUEST_DATARES_CHECK_UPDATE");
            put(Integer.valueOf((int) UIMsg.MsgDefine.MSG_ONLINE_UPDATA), "MSG_REQUEST_DATARES_START_DOWNLOAD");
            put(Integer.valueOf((int) UIMsg.MsgDefine.MSG_ONLINE_DOWNLOAD), "MSG_REQUEST_DATARES_PAUSED_DOWNLOAD");
            put(2014, "MSG_REQUEST_DATARES_RESUME_DOWNLOAD");
            put(2015, "MSG_REQUEST_DATARES_START_INSTALL");
            put(3011, "MSG_RESPONSE_DATARES_CHECK_RESULT");
            put(3012, "MSG_RESPONSE_DATARES_DOWNLOAD_SIZE_UPDATE");
            put(3013, "MSG_RESPONSE_DATARES_INSTALL_RESULT");
            put(3014, "MSG_RESPONSE_DATARES_INFO_UPDATE");
            put(2006, "MSG_REQUEST_APP_CANCEL_DOWNLOAD");
            put(2016, "MSG_REQUEST_DATARES_CANCEL_DOWNLOAD");
            put(1004, "MSG_REQUEST_RESET_OBSERVER");
            put(1005, "MSG_REQUEST_REGISTER_OBSERVER");
        }
    }

    static {
        new String(Base64.decode("Y29tLm9wcG8ucGVybWlzc2lvbi5zYWZlLlNBVQ==".getBytes(StandardCharsets.UTF_8), 2), StandardCharsets.UTF_8);
    }
}
