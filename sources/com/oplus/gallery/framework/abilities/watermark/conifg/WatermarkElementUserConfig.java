package com.oplus.gallery.framework.abilities.watermark.conifg;

import com.oplus.aiunit.vision.lg2;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkElementUserConfig.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000 &2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b$\u0010%J\b\u0010\u0003\u001a\u00020\u0002H\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R$\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R$\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u000f\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0013R\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006("}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/conifg/WatermarkElementUserConfig;", "Ljava/io/Serializable;", "", "toString", "", "id", "I", "getId", "()I", "setId", "(I)V", MasterWatermarkJsonReader.ElementContentChild.TEXT_SOURCE, "getTextSource", "setTextSource", "content", "Ljava/lang/String;", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", MasterWatermarkJsonReader.ElementContentChild.AI_CONTENT, "getAiContent", "setAiContent", "bitmap", "getBitmap", "setBitmap", MasterWatermarkJsonReader.ElementContentChild.BITMAP_RES_NAME, "getBitmapResName", "setBitmapResName", "", "visible", "Z", "getVisible", "()Z", "setVisible", "(Z)V", "<init>", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class WatermarkElementUserConfig implements Serializable {
    public static final a Companion = new a();
    private static final long serialVersionUID = 1;
    private String bitmap;
    private String bitmapResName;
    private int id;
    private int textSource = -1;
    private String content = "";
    private String aiContent = "";
    private boolean visible = true;

    /* compiled from: WatermarkElementUserConfig.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    public final String getAiContent() {
        return this.aiContent;
    }

    public final String getBitmap() {
        return this.bitmap;
    }

    public final String getBitmapResName() {
        return this.bitmapResName;
    }

    public final String getContent() {
        return this.content;
    }

    public final int getId() {
        return this.id;
    }

    public final int getTextSource() {
        return this.textSource;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final void setAiContent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.aiContent = str;
    }

    public final void setBitmap(String str) {
        this.bitmap = str;
    }

    public final void setBitmapResName(String str) {
        this.bitmapResName = str;
    }

    public final void setContent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.content = str;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setTextSource(int i) {
        this.textSource = i;
    }

    public final void setVisible(boolean z) {
        this.visible = z;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("WatermarkElementUserConfig(id=");
        sb.append(this.id);
        sb.append(", textSource=");
        sb.append(this.textSource);
        sb.append(", content='");
        sb.append(this.content);
        sb.append("', aiContent='");
        sb.append(this.aiContent);
        sb.append("', bitmap=");
        sb.append(this.bitmap);
        sb.append(", bitmapResName=");
        sb.append(this.bitmapResName);
        sb.append(", visible=");
        return lg2.c(sb, this.visible, ')');
    }
}
