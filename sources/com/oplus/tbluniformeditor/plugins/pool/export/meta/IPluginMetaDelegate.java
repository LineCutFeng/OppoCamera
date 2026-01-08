package com.oplus.tbluniformeditor.plugins.pool.export.meta;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* loaded from: classes3.dex */
public interface IPluginMetaDelegate {

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes3.dex */
    public @interface HdrEditScheme {
        public static final String EDIT_SCHEME_COMBINE = "combine";
        public static final String EDIT_SCHEME_INDEPENDENT = "independent";
        public static final String EDIT_SCHEME_NONE = "none";
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes3.dex */
    public @interface HdrScheme {
        public static final String SCHEME_HDR_DOLBY = "hdr_dolby";
        public static final String SCHEME_HDR_HLG = "hdr_hlg";
        public static final String SCHEME_HDR_NONE = "hdr_none";
        public static final String SCHEME_HDR_PQ = "hdr_pq";
        public static final String SCHEME_LOCAL_HDR = "local_hdr";
        public static final String SCHEME_ULTRA_HDR = "ultra_hdr";
    }

    /* loaded from: classes3.dex */
    public interface Parameter<T> {
        @Nullable
        T getDefault();

        @Nullable
        String getDescription();

        List<T> getDiscreteValues();

        @Nullable
        default String getExtras() {
            return null;
        }

        @NonNull
        String getIdentifier();

        @Nullable
        T getMax();

        @Nullable
        T getMin();

        @NonNull
        String getType();

        boolean isDiscrete();
    }

    @Nullable
    String getCopyright();

    @Nullable
    String getCreator();

    @Nullable
    String getDescription();

    List<String> getHDREditSchemes();

    List<String> getHDRSchemes();

    @NonNull
    String getIdentifier();

    @NonNull
    String getName();

    @Nullable
    <T> Parameter<T> getParameter(@NonNull String str, @Nullable Parameter<T> parameter);

    List<Parameter<?>> getParameters();

    long getVersion();

    boolean supportHDR();
}
