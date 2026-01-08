package com.oplus.tbluniformeditor.meicam.data;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes12.dex */
public class NveRenderConfig {
    public static final int BUFFER_BUFFER = 2;
    public static final int BUFFER_TEXTURE = 1;
    public static final int DOWN_SIDE_UP = 1;
    public static final int NV_COMMON_TEXTURE = 0;
    public static final int NV_OES_TEXTURE = 1;
    public static final int TEXTURE_TEXTURE = 0;
    public static final int UP_SIDE_DOWN = 0;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes12.dex */
    public @interface RenderMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes12.dex */
    public @interface TextureOrientation {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes12.dex */
    public @interface TextureType {
    }
}
