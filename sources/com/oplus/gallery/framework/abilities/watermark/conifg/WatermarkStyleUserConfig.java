package com.oplus.gallery.framework.abilities.watermark.conifg;

import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkStyleUserConfig.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 $2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\"\u0010#J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016R$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\t\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR$\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\t\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\rR*\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006&"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/conifg/WatermarkStyleUserConfig;", "Ljava/io/Serializable;", "", "elementId", "Lcom/oplus/gallery/framework/abilities/watermark/conifg/WatermarkElementUserConfig;", "getElementUserConfigById", "", "toString", "styleId", "Ljava/lang/String;", "getStyleId", "()Ljava/lang/String;", "setStyleId", "(Ljava/lang/String;)V", MasterWatermarkJsonReader.Background.BACKGROUND_TYPE, "I", "getBackgroundType", "()I", "setBackgroundType", "(I)V", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "getBackgroundColor", "setBackgroundColor", MasterWatermarkJsonReader.Background.BACKGROUND_PATH, "getBackgroundPath", "setBackgroundPath", "", "Lcom/oplus/gallery/framework/abilities/watermark/conifg/WatermarkBitmapUserConfig;", "bitmapUserConfigs", "Ljava/util/List;", "getBitmapUserConfigs", "()Ljava/util/List;", "setBitmapUserConfigs", "(Ljava/util/List;)V", "<init>", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWatermarkStyleUserConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkStyleUserConfig.kt\ncom/oplus/gallery/framework/abilities/watermark/conifg/WatermarkStyleUserConfig\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n1855#2:71\n1855#2,2:72\n1856#2:74\n*S KotlinDebug\n*F\n+ 1 WatermarkStyleUserConfig.kt\ncom/oplus/gallery/framework/abilities/watermark/conifg/WatermarkStyleUserConfig\n*L\n52#1:71\n53#1:72,2\n52#1:74\n*E\n"})
/* loaded from: classes9.dex */
public final class WatermarkStyleUserConfig implements Serializable {
    public static final a Companion = new a();
    private static final long serialVersionUID = 1;
    private String backgroundColor;
    private String backgroundPath;
    private int backgroundType;
    private List<WatermarkBitmapUserConfig> bitmapUserConfigs;
    private String styleId;

    /* compiled from: WatermarkStyleUserConfig.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getBackgroundPath() {
        return this.backgroundPath;
    }

    public final int getBackgroundType() {
        return this.backgroundType;
    }

    public final List<WatermarkBitmapUserConfig> getBitmapUserConfigs() {
        return this.bitmapUserConfigs;
    }

    public final WatermarkElementUserConfig getElementUserConfigById(int i) {
        List<WatermarkBitmapUserConfig> list = this.bitmapUserConfigs;
        if (list == null) {
            return null;
        }
        for (WatermarkBitmapUserConfig watermarkBitmapUserConfig : list) {
            List<WatermarkElementUserConfig> elements = watermarkBitmapUserConfig.getElements();
            if (elements != null) {
                for (WatermarkElementUserConfig watermarkElementUserConfig : elements) {
                    if (watermarkElementUserConfig.getId() == i) {
                        return watermarkElementUserConfig;
                    }
                }
                continue;
            }
        }
        return null;
    }

    public final String getStyleId() {
        return this.styleId;
    }

    public final void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public final void setBackgroundPath(String str) {
        this.backgroundPath = str;
    }

    public final void setBackgroundType(int i) {
        this.backgroundType = i;
    }

    public final void setBitmapUserConfigs(List<WatermarkBitmapUserConfig> list) {
        this.bitmapUserConfigs = list;
    }

    public final void setStyleId(String str) {
        this.styleId = str;
    }

    @Override // java.lang.Object
    public String toString() {
        return "WatermarkStyleUserConfig(styleId=" + this.styleId + ", backgroundType=" + this.backgroundType + ", backgroundColor=" + this.backgroundColor + ", bitmapUserConfigs=" + this.bitmapUserConfigs + ")backgroundPath=" + this.backgroundPath;
    }
}
