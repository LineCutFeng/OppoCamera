package com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ColorItem.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/ColorItem;", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/BaseItem;", "color", "", "(Ljava/lang/String;)V", "getColor", "()Ljava/lang/String;", "Companion", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ColorItem extends BaseItem {
    public static final String BACKGROUND_COLOR_HEX_STRING = "#FF000000";
    public static final String CLEAR_COLOR_HEX_STRING = "#00000000";
    public static final Companion Companion = new Companion(null);
    private final String color;

    /* compiled from: ColorItem.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/ColorItem$Companion;", "", "()V", "BACKGROUND_COLOR_HEX_STRING", "", "CLEAR_COLOR_HEX_STRING", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ColorItem(String str) {
        Intrinsics.checkNotNullParameter(str, "color");
        this.color = str;
    }

    public final String getColor() {
        return this.color;
    }
}
