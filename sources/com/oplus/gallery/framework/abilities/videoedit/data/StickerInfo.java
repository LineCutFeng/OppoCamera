package com.oplus.gallery.framework.abilities.videoedit.data;

import com.oplus.aiunit.vision.kj1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: StickerInfo.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0016\u0018\u0000 (2\u00020\u0001:\u0001(B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010'\u001a\u00020\nH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001a\u0010\u001e\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u001a\u0010!\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR\u001a\u0010$\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\b¨\u0006)"}, d2 = {"Lcom/oplus/gallery/framework/abilities/videoedit/data/StickerInfo;", "", "()V", "extraFlags", "", "getExtraFlags", "()I", "setExtraFlags", "(I)V", "filePath", "", "getFilePath", "()Ljava/lang/String;", "setFilePath", "(Ljava/lang/String;)V", "height", "getHeight", "setHeight", "inTime", "", "getInTime", "()J", "setInTime", "(J)V", "outTime", "getOutTime", "setOutTime", "repeatType", "getRepeatType", "setRepeatType", "stickerType", "getStickerType", "setStickerType", "width", "getWidth", "setWidth", "withClip", "getWithClip", "setWithClip", "toString", "Companion", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class StickerInfo {
    public static final Companion Companion = new Companion(null);
    public static final int REPEAT_TYPE_LAST_FRAME = 2;
    public static final int REPEAT_TYPE_NONE = 0;
    public static final int REPEAT_TYPE_REPEAT = 1;
    public static final int TYPE_ANIMATED_STICKER = 2;
    public static final int TYPE_DYNAMIC_STICKER = 1;
    public static final int TYPE_STATIC_STICKER = 0;
    private int extraFlags;
    private String filePath;
    private int height;
    private long inTime;
    private long outTime;
    private int repeatType;
    private int stickerType;
    private int width;
    private int withClip = -1;

    /* compiled from: StickerInfo.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/framework/abilities/videoedit/data/StickerInfo$Companion;", "", "()V", "REPEAT_TYPE_LAST_FRAME", "", "REPEAT_TYPE_NONE", "REPEAT_TYPE_REPEAT", "TYPE_ANIMATED_STICKER", "TYPE_DYNAMIC_STICKER", "TYPE_STATIC_STICKER", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final int getExtraFlags() {
        return this.extraFlags;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final int getHeight() {
        return this.height;
    }

    public final long getInTime() {
        return this.inTime;
    }

    public final long getOutTime() {
        return this.outTime;
    }

    public final int getRepeatType() {
        return this.repeatType;
    }

    public final int getStickerType() {
        return this.stickerType;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getWithClip() {
        return this.withClip;
    }

    public final void setExtraFlags(int i) {
        this.extraFlags = i;
    }

    public final void setFilePath(String str) {
        this.filePath = str;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setInTime(long j) {
        this.inTime = j;
    }

    public final void setOutTime(long j) {
        this.outTime = j;
    }

    public final void setRepeatType(int i) {
        this.repeatType = i;
    }

    public final void setStickerType(int i) {
        this.stickerType = i;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setWithClip(int i) {
        this.withClip = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StickerInfo(inTime=");
        sb.append(this.inTime);
        sb.append(", outTime=");
        sb.append(this.outTime);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", stickerType=");
        sb.append(this.stickerType);
        sb.append(", withClip=");
        sb.append(this.withClip);
        sb.append(", extraFlags=");
        sb.append(this.extraFlags);
        sb.append(", repeatType=");
        return kj1.a(sb, this.repeatType, ')');
    }
}
