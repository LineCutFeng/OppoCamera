package com.oplus.gallery.videoeditorpage.resource.manager.filter;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* compiled from: FilterProcessor.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/manager/filter/FilterItemAssetsInformation;", "", "()V", "filterList", "", "Lcom/oplus/gallery/videoeditorpage/resource/manager/filter/FilterItemAssets;", "getFilterList", "()Ljava/util/List;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class FilterItemAssetsInformation {
    @SerializedName("mFxAssetList")
    private final List<FilterItemAssets> filterList = new ArrayList();

    public final List<FilterItemAssets> getFilterList() {
        return this.filterList;
    }
}
