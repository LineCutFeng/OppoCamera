package com.oplus.gallery.videoeditorpage.resource.manager.filter;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: VideoFilterConstant.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\rB\u0007\b\u0002¢\u0006\u0002\u0010\u0002R/\u0010\u0003\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00070\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR#\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/manager/filter/VideoFilterConstant;", "", "()V", "FILTER_CONFIG", "Lkotlin/Lazy;", "", "", "Lkotlin/Pair;", "", "getFILTER_CONFIG", "()Lkotlin/Lazy;", "IPU_FILTER_CONFIG", "getIPU_FILTER_CONFIG", "FxNameKey", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class VideoFilterConstant {
    public static final VideoFilterConstant INSTANCE = new VideoFilterConstant();
    private static final Lazy<Map<String, Pair<Integer, Integer>>> FILTER_CONFIG = LazyKt.lazy(VideoFilterConstant$FILTER_CONFIG$1.INSTANCE);
    private static final Lazy<Map<String, Integer>> IPU_FILTER_CONFIG = LazyKt.lazy(VideoFilterConstant$IPU_FILTER_CONFIG$1.INSTANCE);

    /* compiled from: VideoFilterConstant.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/manager/filter/VideoFilterConstant$FxNameKey;", "", "()V", "BIN_800T_BLUES", "", "BIN_800T_HDR", "BIN_800T_SDR", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class FxNameKey {
        public static final String BIN_800T_BLUES = "800t_blues.bin";
        public static final String BIN_800T_HDR = "800t_hdr.bin";
        public static final String BIN_800T_SDR = "800t_sdr.bin";
        public static final FxNameKey INSTANCE = new FxNameKey();

        private FxNameKey() {
        }
    }

    private VideoFilterConstant() {
    }

    public final Lazy<Map<String, Pair<Integer, Integer>>> getFILTER_CONFIG() {
        return FILTER_CONFIG;
    }

    public final Lazy<Map<String, Integer>> getIPU_FILTER_CONFIG() {
        return IPU_FILTER_CONFIG;
    }
}
