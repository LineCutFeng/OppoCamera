package com.oplus.tbluniformeditor.plugins.portraitblur.node.blur;

import com.oplus.tbluniformeditor.plugins.portraitblur.data.HdrTransformData;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.frontblur.CameraFrontConfig;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur.CameraRearConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BlurParam.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0015\u0016B\u0007\b\u0004¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\b\u0001\u0002\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/BlurParam;", "", "()V", "configRotation", "", "getConfigRotation", "()I", "setConfigRotation", "(I)V", "shouldMirror", "", "getShouldMirror", "()Z", "setShouldMirror", "(Z)V", "srcHeight", "getSrcHeight", "setSrcHeight", "srcWidth", "getSrcWidth", "setSrcWidth", "FrontBlurParam", "RearBlurParam", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/BlurParam$FrontBlurParam;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/BlurParam$RearBlurParam;", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class BlurParam {
    private int configRotation;
    private boolean shouldMirror;
    private int srcHeight;
    private int srcWidth;

    /* compiled from: BlurParam.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/BlurParam$FrontBlurParam;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/BlurParam;", "cameraFrontConfig", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/frontblur/CameraFrontConfig;", "hdrTransformData", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/HdrTransformData;", "(Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/frontblur/CameraFrontConfig;Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/HdrTransformData;)V", "getCameraFrontConfig", "()Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/frontblur/CameraFrontConfig;", "getHdrTransformData", "()Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/HdrTransformData;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class FrontBlurParam extends BlurParam {
        private final CameraFrontConfig cameraFrontConfig;
        private final HdrTransformData hdrTransformData;

        public /* synthetic */ FrontBlurParam(CameraFrontConfig cameraFrontConfig, HdrTransformData hdrTransformData, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(cameraFrontConfig, (i & 2) != 0 ? null : hdrTransformData);
        }

        public static /* synthetic */ FrontBlurParam copy$default(FrontBlurParam frontBlurParam, CameraFrontConfig cameraFrontConfig, HdrTransformData hdrTransformData, int i, Object obj) {
            if ((i & 1) != 0) {
                cameraFrontConfig = frontBlurParam.cameraFrontConfig;
            }
            if ((i & 2) != 0) {
                hdrTransformData = frontBlurParam.hdrTransformData;
            }
            return frontBlurParam.copy(cameraFrontConfig, hdrTransformData);
        }

        public final CameraFrontConfig component1() {
            return this.cameraFrontConfig;
        }

        public final HdrTransformData component2() {
            return this.hdrTransformData;
        }

        public final FrontBlurParam copy(CameraFrontConfig cameraFrontConfig, HdrTransformData hdrTransformData) {
            Intrinsics.checkNotNullParameter(cameraFrontConfig, "cameraFrontConfig");
            return new FrontBlurParam(cameraFrontConfig, hdrTransformData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FrontBlurParam)) {
                return false;
            }
            FrontBlurParam frontBlurParam = (FrontBlurParam) obj;
            if (Intrinsics.areEqual(this.cameraFrontConfig, frontBlurParam.cameraFrontConfig) && Intrinsics.areEqual(this.hdrTransformData, frontBlurParam.hdrTransformData)) {
                return true;
            }
            return false;
        }

        public final CameraFrontConfig getCameraFrontConfig() {
            return this.cameraFrontConfig;
        }

        public final HdrTransformData getHdrTransformData() {
            return this.hdrTransformData;
        }

        public int hashCode() {
            int i;
            int hashCode = this.cameraFrontConfig.hashCode() * 31;
            HdrTransformData hdrTransformData = this.hdrTransformData;
            if (hdrTransformData == null) {
                i = 0;
            } else {
                i = hdrTransformData.hashCode();
            }
            return hashCode + i;
        }

        public String toString() {
            return "FrontBlurParam(cameraFrontConfig=" + this.cameraFrontConfig + ", hdrTransformData=" + this.hdrTransformData + ')';
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public FrontBlurParam(CameraFrontConfig cameraFrontConfig, HdrTransformData hdrTransformData) {
            super(null);
            Intrinsics.checkNotNullParameter(cameraFrontConfig, "cameraFrontConfig");
            this.cameraFrontConfig = cameraFrontConfig;
            this.hdrTransformData = hdrTransformData;
        }
    }

    /* compiled from: BlurParam.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/BlurParam$RearBlurParam;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/BlurParam;", "cameraRearConfig", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraRearConfig;", "hdrTransformData", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/HdrTransformData;", "(Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraRearConfig;Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/HdrTransformData;)V", "getCameraRearConfig", "()Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraRearConfig;", "getHdrTransformData", "()Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/HdrTransformData;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class RearBlurParam extends BlurParam {
        private final CameraRearConfig cameraRearConfig;
        private final HdrTransformData hdrTransformData;

        public /* synthetic */ RearBlurParam(CameraRearConfig cameraRearConfig, HdrTransformData hdrTransformData, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(cameraRearConfig, (i & 2) != 0 ? null : hdrTransformData);
        }

        public static /* synthetic */ RearBlurParam copy$default(RearBlurParam rearBlurParam, CameraRearConfig cameraRearConfig, HdrTransformData hdrTransformData, int i, Object obj) {
            if ((i & 1) != 0) {
                cameraRearConfig = rearBlurParam.cameraRearConfig;
            }
            if ((i & 2) != 0) {
                hdrTransformData = rearBlurParam.hdrTransformData;
            }
            return rearBlurParam.copy(cameraRearConfig, hdrTransformData);
        }

        public final CameraRearConfig component1() {
            return this.cameraRearConfig;
        }

        public final HdrTransformData component2() {
            return this.hdrTransformData;
        }

        public final RearBlurParam copy(CameraRearConfig cameraRearConfig, HdrTransformData hdrTransformData) {
            Intrinsics.checkNotNullParameter(cameraRearConfig, "cameraRearConfig");
            return new RearBlurParam(cameraRearConfig, hdrTransformData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RearBlurParam)) {
                return false;
            }
            RearBlurParam rearBlurParam = (RearBlurParam) obj;
            if (Intrinsics.areEqual(this.cameraRearConfig, rearBlurParam.cameraRearConfig) && Intrinsics.areEqual(this.hdrTransformData, rearBlurParam.hdrTransformData)) {
                return true;
            }
            return false;
        }

        public final CameraRearConfig getCameraRearConfig() {
            return this.cameraRearConfig;
        }

        public final HdrTransformData getHdrTransformData() {
            return this.hdrTransformData;
        }

        public int hashCode() {
            int i;
            int hashCode = this.cameraRearConfig.hashCode() * 31;
            HdrTransformData hdrTransformData = this.hdrTransformData;
            if (hdrTransformData == null) {
                i = 0;
            } else {
                i = hdrTransformData.hashCode();
            }
            return hashCode + i;
        }

        public String toString() {
            return "RearBlurParam(cameraRearConfig=" + this.cameraRearConfig + ", hdrTransformData=" + this.hdrTransformData + ')';
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public RearBlurParam(CameraRearConfig cameraRearConfig, HdrTransformData hdrTransformData) {
            super(null);
            Intrinsics.checkNotNullParameter(cameraRearConfig, "cameraRearConfig");
            this.cameraRearConfig = cameraRearConfig;
            this.hdrTransformData = hdrTransformData;
        }
    }

    public /* synthetic */ BlurParam(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final int getConfigRotation() {
        return this.configRotation;
    }

    public final boolean getShouldMirror() {
        return this.shouldMirror;
    }

    public final int getSrcHeight() {
        return this.srcHeight;
    }

    public final int getSrcWidth() {
        return this.srcWidth;
    }

    public final void setConfigRotation(int i) {
        this.configRotation = i;
    }

    public final void setShouldMirror(boolean z) {
        this.shouldMirror = z;
    }

    public final void setSrcHeight(int i) {
        this.srcHeight = i;
    }

    public final void setSrcWidth(int i) {
        this.srcWidth = i;
    }

    private BlurParam() {
    }
}
