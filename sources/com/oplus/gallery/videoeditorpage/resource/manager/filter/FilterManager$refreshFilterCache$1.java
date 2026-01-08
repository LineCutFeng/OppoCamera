package com.oplus.gallery.videoeditorpage.resource.manager.filter;

import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.videoeditorpage.resource.room.entity.FilterEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FilterManager.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "Lcom/oplus/gallery/videoeditorpage/resource/room/entity/FilterEntity;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class FilterManager$refreshFilterCache$1 extends Lambda implements Function1<List<? extends FilterEntity>, Unit> {
    public static final FilterManager$refreshFilterCache$1 INSTANCE = new FilterManager$refreshFilterCache$1();

    public FilterManager$refreshFilterCache$1() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends FilterEntity> list) {
        invoke(list);
        return Unit.INSTANCE;
    }

    public final void invoke(List<? extends FilterEntity> list) {
        Intrinsics.checkNotNullParameter(list, "it");
        kg8.b("FilterManager", 3, "[getResourceLists] refresh filter " + list);
    }
}
