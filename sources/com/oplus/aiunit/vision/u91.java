package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ContentFactory.kt */
/* loaded from: classes8.dex */
public final class u91 extends Lambda implements Function0<qlc> {
    final /* synthetic */ String $id;
    final /* synthetic */ String $itemPath;
    final /* synthetic */ PhotoItemViewData $itemViewData;

    /* compiled from: ContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $id;
        final /* synthetic */ String $itemPath;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2) {
            super(0);
            this.$id = str;
            this.$itemPath = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[getContentMediaData] viewData(");
            sb.append(this.$id);
            sb.append(") != mediaItem(");
            return q15.a(sb, this.$itemPath, ')');
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u91(PhotoItemViewData photoItemViewData, String str, String str2) {
        super(0);
        this.$itemViewData = photoItemViewData;
        this.$id = str;
        this.$itemPath = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final qlc invoke() {
        kg8.P("AsyncContentFactory", null, new a(this.$id, this.$itemPath), 2);
        return fwb.i(fue.b(this.$itemViewData.c), true, false);
    }
}
