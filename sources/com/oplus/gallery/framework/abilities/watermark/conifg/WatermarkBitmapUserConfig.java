package com.oplus.gallery.framework.abilities.watermark.conifg;

import com.oplus.aiunit.vision.irl;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;

/* compiled from: WatermarkBitmapUserConfig.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R*\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/conifg/WatermarkBitmapUserConfig;", "Ljava/io/Serializable;", "", "toString", "", MasterWatermarkJsonReader.BitmapChild.DIRECTION, "I", "getDirection", "()I", "setDirection", "(I)V", "Lcom/oplus/gallery/framework/abilities/watermark/conifg/WatermarkCompositeUserConfig;", "overlayCompositeUserConfig", "Lcom/oplus/gallery/framework/abilities/watermark/conifg/WatermarkCompositeUserConfig;", "getOverlayCompositeUserConfig", "()Lcom/oplus/gallery/framework/abilities/watermark/conifg/WatermarkCompositeUserConfig;", "setOverlayCompositeUserConfig", "(Lcom/oplus/gallery/framework/abilities/watermark/conifg/WatermarkCompositeUserConfig;)V", "", "Lcom/oplus/gallery/framework/abilities/watermark/conifg/WatermarkElementUserConfig;", "elements", "Ljava/util/List;", "getElements", "()Ljava/util/List;", "setElements", "(Ljava/util/List;)V", "<init>", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class WatermarkBitmapUserConfig implements Serializable {
    public static final a Companion = new a();
    private static final long serialVersionUID = 1;
    private int direction;
    private List<WatermarkElementUserConfig> elements;
    private WatermarkCompositeUserConfig overlayCompositeUserConfig;

    /* compiled from: WatermarkBitmapUserConfig.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    public final int getDirection() {
        return this.direction;
    }

    public final List<WatermarkElementUserConfig> getElements() {
        return this.elements;
    }

    public final WatermarkCompositeUserConfig getOverlayCompositeUserConfig() {
        return this.overlayCompositeUserConfig;
    }

    public final void setDirection(int i) {
        this.direction = i;
    }

    public final void setElements(List<WatermarkElementUserConfig> list) {
        this.elements = list;
    }

    public final void setOverlayCompositeUserConfig(WatermarkCompositeUserConfig watermarkCompositeUserConfig) {
        this.overlayCompositeUserConfig = watermarkCompositeUserConfig;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("WatermarkBitmapUserConfig(direction=");
        sb.append(this.direction);
        sb.append(", overlayCompositeUserConfig=");
        sb.append(this.overlayCompositeUserConfig);
        sb.append(", elements=");
        return irl.a(sb, this.elements, ')');
    }
}
