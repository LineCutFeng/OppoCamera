package com.oplus.tbluniformeditor.plugins.mosaic;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes3.dex */
public class Consts {
    public static final String KEY_AUTO_MOSAIC_RECTS = "key_auto_mosaic_rects";
    public static final String KEY_AUTO_MOSAIC_TYPE = "key_auto_mosaic_type";
    public static final String KEY_BLUR_LEVEL = "key_blur_level";
    public static final String KEY_DOT_SIZE = "key_dot_size";
    public static final String KEY_PAINT_POINTS = "key_paint_points";
    public static final String KEY_PAINT_POINTS_OFFSET = "key_paint_points_offset";
    public static final String KEY_PAINT_POINTS_SIZE = "key_paint_points_size";
    public static final String KEY_PAINT_SIZE = "key_paint_size";
    public static final String KEY_PAINT_TYPE = "key_paint_type";
    public static final String KEY_PIXEL_SIZE = "key_pixel_size";
    public static final String KEY_RESET_CONTEXT = "key_reset_context";
    public static final String PLUGIN_NAME = "mosaic_plugin";
    public static final int RTN_CODE_EXECUTE_COMMAND_INVALID = 15;
    public static final int RTN_CODE_FAILED = 1;
    public static final int RTN_CODE_INPUT_SOURCE_MAP_FORMAT_INVALID = 6;
    public static final int RTN_CODE_INPUT_SOURCE_MAP_HEIGHT_INVALID = 12;
    public static final int RTN_CODE_INPUT_SOURCE_MAP_INVALID = 13;
    public static final int RTN_CODE_INPUT_SOURCE_MAP_WIDTH_INVALID = 11;
    public static final int RTN_CODE_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME_INVALID = 2;
    public static final int RTN_CODE_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_INVALID = 4;
    public static final int RTN_CODE_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_INVALID = 5;
    public static final int RTN_CODE_INPUT_SOURCE_ROAD_MAP_COUNT_INVALID = 7;
    public static final int RTN_CODE_INPUT_SOURCE_ROAD_MAP_INDEX_INVALID = 8;
    public static final int RTN_CODE_INPUT_SOURCE_ROAD_MAP_PACKAGE_INVALID = 9;
    public static final int RTN_CODE_INPUT_SOURCE_ROAD_MAP_SEMANTIC_INVALID = 10;
    public static final int RTN_CODE_INPUT_SOURCE_ROAD_Z_ORDER_INVALID = 14;
    public static final int RTN_CODE_MOSAIC_PAINTER_CONTEXT_INVALID = 17;
    public static final int RTN_CODE_MOSAIC_PAINTER_NO_CONTEXT = 16;
    public static final int RTN_CODE_MOSAIC_PAINTER_PARAM_INVALID = 18;
    public static final int RTN_CODE_SUCCESS = 0;
    public static final int RTN_INPUT_SOURCE_ROAD_COUNT_INVALID = 3;
    public static final String CMD_MOSAIC_DOWN = "cmd_down";
    public static final String CMD_MOSAIC_MOVE = "cmd_move";
    public static final String CMD_MOSAIC_UP = "cmd_up";
    public static final String CMD_MOSAIC_MANUAL_MOSAIC = "cmd_manual_mosaic";
    public static final String CMD_MOSAIC_AUTO_MOSAIC = "cmd_auto_mosaic";
    public static final String CMD_MOSAIC_RELEASE = "cmd_release";
    public static final List<String> MOSAIC_PLUGIN_CMDS = Arrays.asList(CMD_MOSAIC_DOWN, CMD_MOSAIC_MOVE, CMD_MOSAIC_UP, CMD_MOSAIC_MANUAL_MOSAIC, CMD_MOSAIC_AUTO_MOSAIC, CMD_MOSAIC_RELEASE);

    private Consts() {
    }

    public static String getErrorMessage(int i) {
        switch (i) {
            case 0:
                return "mosaic_plugin success";
            case 1:
                return "mosaic_plugin fail";
            case 2:
                return "mosaic_plugin invalid input source dynamic range edit scheme";
            case 3:
                return "mosaic_plugin invalid input source road count";
            case 4:
            default:
                return "mosaic_plugin unknown error";
            case 5:
                return "mosaic_plugin invalid input source dynamic range scheme";
            case 6:
                return "mosaic_plugin invalid input source map format";
            case 7:
                return "mosaic_plugin invalid input source road map count";
            case 8:
                return "mosaic_plugin invalid input source road map index";
            case 9:
                return "mosaic_plugin invalid input source road map package";
            case 10:
                return "mosaic_plugin invalid input source road map semantic";
            case 11:
                return "mosaic_plugin invalid input source map width";
            case 12:
                return "mosaic_plugin invalid input source map height";
            case 13:
                return "mosaic_plugin invalid input source map";
            case 14:
                return "mosaic_plugin invalid input source z order";
            case 15:
                return "mosaic_plugin invalid execute command";
            case 16:
                return "mosaic_plugin  can't get context";
            case 17:
                return "mosaic_plugin context is invalid";
            case 18:
                return "mosaic_plugin param is invalid";
        }
    }
}
