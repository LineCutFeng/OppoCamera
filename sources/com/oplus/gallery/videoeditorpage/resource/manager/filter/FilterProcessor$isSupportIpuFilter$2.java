package com.oplus.gallery.videoeditorpage.resource.manager.filter;

import com.oplus.aiunit.vision.bq4;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FilterProcessor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class FilterProcessor$isSupportIpuFilter$2 extends Lambda implements Function0<Boolean> {
    public static final FilterProcessor$isSupportIpuFilter$2 INSTANCE = new FilterProcessor$isSupportIpuFilter$2();

    public FilterProcessor$isSupportIpuFilter$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("feature_is_support_ipu_filter", false, 4));
    }
}
