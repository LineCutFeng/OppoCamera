package com.oplus.gallery.albumsetpage.shortcutedit.bean;

import com.oplus.aiunit.vision.uln;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: EditTitleAlbumViewData.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0002\u001a\u00020\u0000H\u0016J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/albumsetpage/shortcutedit/bean/EditTitleAlbumViewData;", "Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "copy", "Lcom/oplus/aiunit/vision/uln;", "other", "", "needUpdateUI", "showArrow", "Z", "getShowArrow", "()Z", "viewData", "<init>", "(ZLcom/oplus/gallery/basebiz/uikit/AlbumViewData;)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class EditTitleAlbumViewData extends AlbumViewData {
    private final boolean showArrow;

    public /* synthetic */ EditTitleAlbumViewData(boolean z, AlbumViewData albumViewData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : albumViewData);
    }

    public final boolean getShowArrow() {
        return this.showArrow;
    }

    @Override // com.oplus.gallery.basebiz.uikit.AlbumViewData, com.oplus.aiunit.vision.uln
    public boolean needUpdateUI(uln uln) {
        if ((uln instanceof EditTitleAlbumViewData) && this.showArrow == ((EditTitleAlbumViewData) uln).showArrow && !super.needUpdateUI(uln)) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public EditTitleAlbumViewData(boolean r18, com.oplus.gallery.basebiz.uikit.AlbumViewData r19) {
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
            r0.showArrow = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.shortcutedit.bean.EditTitleAlbumViewData.<init>(boolean, com.oplus.gallery.basebiz.uikit.AlbumViewData):void");
    }

    @Override // com.oplus.gallery.basebiz.uikit.AlbumViewData
    public EditTitleAlbumViewData copy() {
        return new EditTitleAlbumViewData(this.showArrow, this);
    }
}
