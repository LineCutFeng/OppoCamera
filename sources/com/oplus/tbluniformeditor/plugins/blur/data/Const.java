package com.oplus.tbluniformeditor.plugins.blur.data;

import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class Const {
    public static final int CODE_BLUR_FAIL_INVALID_PARAM = 302;
    public static final int CODE_BLUR_FAIL_UNKNOWN = 301;
    public static final int CODE_BLUR_SUCCESS = 0;
    public static final String INDEX_FX_BLUR = "index_blur_plugin";
    public static final String KEY_BLUR_CENTER = "key_center";
    public static final String KEY_BLUR_ELLIPSE = "key_ellipse";
    public static final String KEY_BLUR_FEATHER = "key_feather";
    public static final String KEY_BLUR_POINTS = "key_points";
    public static final String KEY_BLUR_TYPE_RADIUS = "key_radius";
    public static final String MEICAM_LICENCE_FILE_PATH = "meicam_licence_file_path";
    public static final String MSG_BLUR_FAIL_INVALID_PARAM = "invalid parameter";
    public static final String MSG_BLUR_FAIL_UNKNOWN = "error unknown";
    public static final String MSG_BLUR_SUCCESS = "success";
    public static final String NVE_INDEX_FX_BLUR = "Gaussian Blur";
    public static final String NVE_KEY_BLUR_ENABLE = "Enable Region";
    public static final String NVE_KEY_BLUR_FEATHER = "Region Feather Width";
    public static final String NVE_KEY_BLUR_IGNORE = "Ignore Region Background";
    public static final String NVE_KEY_BLUR_INVERSE = "Reverse Region";
    public static final String NVE_KEY_BLUR_RADIUS = "Radius";
    public static final String NVE_KEY_BLUR_REGION = "Region Data";
    public static final String TAG = "Const";
    public static final String CMD_BLUR_CIRCLE = "cmd_circle";
    public static final String CMD_BLUR_LINE = "cmd_line";
    public static final ArrayList<String> BLUR_CMD_LIST = new ArrayList<>(Arrays.asList(CMD_BLUR_CIRCLE, CMD_BLUR_LINE));

    private Const() {
    }
}
