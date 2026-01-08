package com.coloros.gallery3d.app.sidepane.ui;

import android.os.Bundle;
import com.oplus.aiunit.vision.uln;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SidePaneViewData.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/coloros/gallery3d/app/sidepane/ui/SidePaneViewData;", "Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "Lcom/oplus/aiunit/vision/uln;", "other", "", "needUpdateUI", "albumViewData", "<init>", "(Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;)V", "OppoGallery2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes5.dex */
public final class SidePaneViewData extends AlbumViewData {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SidePaneViewData(AlbumViewData albumViewData) {
        super(albumViewData.getId(), albumViewData.getPosition(), albumViewData.getModelType(), albumViewData.isMediaAlbum(), albumViewData.getVersion(), albumViewData.getTotalCount(), albumViewData.getTitle(), albumViewData.getSubTitle(), albumViewData.getDescription(), albumViewData.getThumbnail(), albumViewData.getSpecifiedCount(), albumViewData.getSupportedAbilities(), albumViewData.getAlbumId());
        Intrinsics.checkNotNullParameter(albumViewData, "albumViewData");
    }

    @Override // com.oplus.gallery.basebiz.uikit.AlbumViewData, com.oplus.aiunit.vision.uln
    public boolean needUpdateUI(uln uln) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        if (!(uln instanceof SidePaneViewData)) {
            return true;
        }
        SidePaneViewData sidePaneViewData = (SidePaneViewData) uln;
        if (!Intrinsics.areEqual(getId(), sidePaneViewData.getId()) || getTotalCount() != sidePaneViewData.getTotalCount() || !Intrinsics.areEqual(getTitle(), sidePaneViewData.getTitle()) || getPosition() != sidePaneViewData.getPosition()) {
            return true;
        }
        Bundle supportedAbilities = getSupportedAbilities();
        Object obj12 = null;
        if (supportedAbilities != null) {
            obj = supportedAbilities.get(AlbumViewData.SUPPORT_COVER_ROTATION);
        } else {
            obj = null;
        }
        Bundle supportedAbilities2 = sidePaneViewData.getSupportedAbilities();
        if (supportedAbilities2 != null) {
            obj2 = supportedAbilities2.get(AlbumViewData.SUPPORT_COVER_ROTATION);
        } else {
            obj2 = null;
        }
        if (!Intrinsics.areEqual(obj, obj2)) {
            return true;
        }
        Bundle supportedAbilities3 = getSupportedAbilities();
        if (supportedAbilities3 != null) {
            obj3 = supportedAbilities3.get(AlbumViewData.SUPPORT_COVER_CROP_RECT);
        } else {
            obj3 = null;
        }
        Bundle supportedAbilities4 = sidePaneViewData.getSupportedAbilities();
        if (supportedAbilities4 != null) {
            obj4 = supportedAbilities4.get(AlbumViewData.SUPPORT_COVER_CROP_RECT);
        } else {
            obj4 = null;
        }
        if (!Intrinsics.areEqual(obj3, obj4)) {
            return true;
        }
        Bundle supportedAbilities5 = getSupportedAbilities();
        if (supportedAbilities5 != null) {
            obj5 = supportedAbilities5.get(AlbumViewData.SUPPORT_COVER_ID);
        } else {
            obj5 = null;
        }
        Bundle supportedAbilities6 = sidePaneViewData.getSupportedAbilities();
        if (supportedAbilities6 != null) {
            obj6 = supportedAbilities6.get(AlbumViewData.SUPPORT_COVER_ID);
        } else {
            obj6 = null;
        }
        if (!Intrinsics.areEqual(obj5, obj6)) {
            return true;
        }
        Bundle supportedAbilities7 = getSupportedAbilities();
        if (supportedAbilities7 != null) {
            obj7 = supportedAbilities7.get(AlbumViewData.SUPPORT_COVER_DATE_MODIFIED_IN_SEC);
        } else {
            obj7 = null;
        }
        Bundle supportedAbilities8 = sidePaneViewData.getSupportedAbilities();
        if (supportedAbilities8 != null) {
            obj8 = supportedAbilities8.get(AlbumViewData.SUPPORT_COVER_DATE_MODIFIED_IN_SEC);
        } else {
            obj8 = null;
        }
        if (!Intrinsics.areEqual(obj7, obj8)) {
            return true;
        }
        Bundle supportedAbilities9 = getSupportedAbilities();
        if (supportedAbilities9 != null) {
            obj9 = supportedAbilities9.get(AlbumViewData.SUPPORT_COVER_FILE_SIZE);
        } else {
            obj9 = null;
        }
        Bundle supportedAbilities10 = sidePaneViewData.getSupportedAbilities();
        if (supportedAbilities10 != null) {
            obj10 = supportedAbilities10.get(AlbumViewData.SUPPORT_COVER_FILE_SIZE);
        } else {
            obj10 = null;
        }
        if (!Intrinsics.areEqual(obj9, obj10)) {
            return true;
        }
        Bundle supportedAbilities11 = getSupportedAbilities();
        if (supportedAbilities11 != null) {
            obj11 = supportedAbilities11.get(AlbumViewData.SUPPORT_SHOW_RED_DOT);
        } else {
            obj11 = null;
        }
        Bundle supportedAbilities12 = sidePaneViewData.getSupportedAbilities();
        if (supportedAbilities12 != null) {
            obj12 = supportedAbilities12.get(AlbumViewData.SUPPORT_SHOW_RED_DOT);
        }
        if (!Intrinsics.areEqual(obj11, obj12)) {
            return true;
        }
        return false;
    }
}
