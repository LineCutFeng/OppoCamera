package com.oplus.gallery.albumsetpage.shortcutedit.bean;

import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.x76;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.CoverLoadState;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: EditShortcutAlbumViewData.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u001f\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0002\u001a\u00020\u0000H\u0016J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u0010\u0007\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/oplus/gallery/albumsetpage/shortcutedit/bean/EditShortcutAlbumViewData;", "Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "copy", "Lcom/oplus/aiunit/vision/uln;", "other", "", "isContentEquals", "needUpdateUI", "Lcom/oplus/aiunit/vision/qlc;", "coverMediaItem", "Lcom/oplus/aiunit/vision/qlc;", "getCoverMediaItem", "()Lcom/oplus/aiunit/vision/qlc;", "setCoverMediaItem", "(Lcom/oplus/aiunit/vision/qlc;)V", "viewData", "<init>", "(Lcom/oplus/aiunit/vision/qlc;Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class EditShortcutAlbumViewData extends AlbumViewData {
    public static final a Companion = new a();
    private static final String TAG = "EditShortcutAlbumViewData";
    private qlc coverMediaItem;

    /* compiled from: EditShortcutAlbumViewData.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    public EditShortcutAlbumViewData() {
        this(null, null, 3, null);
    }

    public final qlc getCoverMediaItem() {
        return this.coverMediaItem;
    }

    @Override // com.oplus.gallery.basebiz.uikit.AlbumViewData, com.oplus.aiunit.vision.uln
    public boolean isContentEquals(uln uln) {
        boolean z;
        if (!(uln instanceof EditShortcutAlbumViewData)) {
            return false;
        }
        boolean isContentEquals = super.isContentEquals(uln);
        if (x76.e(this) == x76.e((AlbumViewData) uln)) {
            z = true;
        } else {
            z = false;
        }
        if (!isContentEquals || !z) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.basebiz.uikit.AlbumViewData, com.oplus.aiunit.vision.uln
    public boolean needUpdateUI(uln uln) {
        boolean z;
        boolean needUpdateUI = super.needUpdateUI(uln);
        if (x76.e(this) == CoverLoadState.Success) {
            z = true;
        } else {
            z = false;
        }
        if (needUpdateUI || z) {
            return true;
        }
        return false;
    }

    public final void setCoverMediaItem(qlc qlc) {
        this.coverMediaItem = qlc;
    }

    public /* synthetic */ EditShortcutAlbumViewData(qlc qlc, AlbumViewData albumViewData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : qlc, (i & 2) != 0 ? null : albumViewData);
    }

    @Override // com.oplus.gallery.basebiz.uikit.AlbumViewData
    public EditShortcutAlbumViewData copy() {
        return new EditShortcutAlbumViewData(this.coverMediaItem, this);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public EditShortcutAlbumViewData(com.oplus.aiunit.vision.qlc r18, com.oplus.gallery.basebiz.uikit.AlbumViewData r19) {
        /*
            r17 = this;
            java.lang.String r0 = ""
            if (r19 == 0) goto L_0x000d
            java.lang.String r1 = r19.getId()
            if (r1 != 0) goto L_0x000b
            goto L_0x000d
        L_0x000b:
            r3 = r1
            goto L_0x000e
        L_0x000d:
            r3 = r0
        L_0x000e:
            r1 = 0
            if (r19 == 0) goto L_0x0017
            int r2 = r19.getPosition()
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r1
        L_0x0018:
            if (r19 == 0) goto L_0x0023
            java.lang.String r2 = r19.getModelType()
            if (r2 != 0) goto L_0x0021
            goto L_0x0023
        L_0x0021:
            r5 = r2
            goto L_0x0024
        L_0x0023:
            r5 = r0
        L_0x0024:
            if (r19 == 0) goto L_0x002c
            boolean r0 = r19.isMediaAlbum()
            r6 = r0
            goto L_0x002d
        L_0x002c:
            r6 = r1
        L_0x002d:
            if (r19 == 0) goto L_0x0034
            long r7 = r19.getVersion()
            goto L_0x0036
        L_0x0034:
            r7 = 0
        L_0x0036:
            if (r19 == 0) goto L_0x003e
            int r0 = r19.getTotalCount()
            r9 = r0
            goto L_0x003f
        L_0x003e:
            r9 = r1
        L_0x003f:
            r0 = 0
            if (r19 == 0) goto L_0x0048
            java.lang.String r1 = r19.getTitle()
            r10 = r1
            goto L_0x0049
        L_0x0048:
            r10 = r0
        L_0x0049:
            if (r19 == 0) goto L_0x0051
            java.lang.String r1 = r19.getSubTitle()
            r11 = r1
            goto L_0x0052
        L_0x0051:
            r11 = r0
        L_0x0052:
            if (r19 == 0) goto L_0x005a
            java.lang.String r1 = r19.getDescription()
            r12 = r1
            goto L_0x005b
        L_0x005a:
            r12 = r0
        L_0x005b:
            if (r19 == 0) goto L_0x0063
            com.oplus.aiunit.vision.ax1 r1 = r19.getThumbnail()
            r13 = r1
            goto L_0x0064
        L_0x0063:
            r13 = r0
        L_0x0064:
            if (r19 == 0) goto L_0x006c
            android.os.Bundle r1 = r19.getSpecifiedCount()
            r14 = r1
            goto L_0x006d
        L_0x006c:
            r14 = r0
        L_0x006d:
            if (r19 == 0) goto L_0x0073
            android.os.Bundle r0 = r19.getSupportedAbilities()
        L_0x0073:
            r15 = r0
            if (r19 == 0) goto L_0x007b
            int r0 = r19.getAlbumId()
            goto L_0x007c
        L_0x007b:
            r0 = -1
        L_0x007c:
            r16 = r0
            r2 = r17
            r2.<init>(r3, r4, r5, r6, r7, r9, r10, r11, r12, r13, r14, r15, r16)
            r0 = r17
            r1 = r18
            r0.coverMediaItem = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.shortcutedit.bean.EditShortcutAlbumViewData.<init>(com.oplus.aiunit.vision.qlc, com.oplus.gallery.basebiz.uikit.AlbumViewData):void");
    }
}
