package com.oplus.gallery.framework.abilities.watermark.conifg;

import com.oplus.aiunit.vision.wr3;
import java.io.Serializable;
import kotlin.Metadata;

/* compiled from: WatermarkCompositeUserConfig.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/conifg/WatermarkCompositeUserConfig;", "Ljava/io/Serializable;", "", "toString", "", "textPosition", "Ljava/lang/Integer;", "getTextPosition", "()Ljava/lang/Integer;", "setTextPosition", "(Ljava/lang/Integer;)V", "textSize", "getTextSize", "setTextSize", "<init>", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class WatermarkCompositeUserConfig implements Serializable {
    public static final a Companion = new a();
    private static final long serialVersionUID = 1;
    private Integer textPosition = 0;
    private Integer textSize = 0;

    /* compiled from: WatermarkCompositeUserConfig.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    public final Integer getTextPosition() {
        return this.textPosition;
    }

    public final Integer getTextSize() {
        return this.textSize;
    }

    public final void setTextPosition(Integer num) {
        this.textPosition = num;
    }

    public final void setTextSize(Integer num) {
        this.textSize = num;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("WatermarkCompositeUserConfig(textPosition=");
        sb.append(this.textPosition);
        sb.append(", textSize=");
        return wr3.b(sb, this.textSize, ')');
    }
}
