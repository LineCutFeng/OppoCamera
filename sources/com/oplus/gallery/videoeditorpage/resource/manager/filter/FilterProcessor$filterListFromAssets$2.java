package com.oplus.gallery.videoeditorpage.resource.manager.filter;

import android.content.Context;
import com.oplus.aiunit.vision.k71;
import com.oplus.aiunit.vision.ydb;
import com.oplus.aiunit.vision.zt4;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FilterProcessor.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/oplus/gallery/videoeditorpage/resource/manager/filter/FilterItemAssets;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class FilterProcessor$filterListFromAssets$2 extends Lambda implements Function0<List<? extends FilterItemAssets>> {
    public static final FilterProcessor$filterListFromAssets$2 INSTANCE = new FilterProcessor$filterListFromAssets$2();

    public FilterProcessor$filterListFromAssets$2() {
        super(0);
    }

    /* Return type fixed from 'java.util.List<com.oplus.gallery.videoeditorpage.resource.manager.filter.FilterItemAssets>' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final List<? extends FilterItemAssets> invoke() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        return ((FilterItemAssetsInformation) ydb.c(k71.d(context, "tbluniformeditor/filter/tbl_uniform_editor_filter_information.json"), FilterItemAssetsInformation.class)).getFilterList();
    }
}
