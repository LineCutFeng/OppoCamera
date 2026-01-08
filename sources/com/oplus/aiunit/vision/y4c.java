package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.MainTabAlbumSetViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.BaseDiffUpdateEventCallback;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MainTabAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class y4c extends Lambda implements Function0<String> {
    final /* synthetic */ po1<BaseDiffUpdateEventCallback> $differ;
    final /* synthetic */ bu1<tf0<?>, pg0> $result;
    final /* synthetic */ MainTabAlbumSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y4c(MainTabAlbumSetViewModel mainTabAlbumSetViewModel, bu1<tf0<?>, pg0> bu1, po1<BaseDiffUpdateEventCallback> po1) {
        super(0);
        this.this$0 = mainTabAlbumSetViewModel;
        this.$result = bu1;
        this.$differ = po1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("onReloadFinish, totalSize=");
        sb.append(this.this$0.j);
        sb.append("->");
        bu1<tf0<?>, pg0> bu1 = this.$result;
        sb.append(bu1 != null ? Integer.valueOf(bu1.d) : null);
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        sb.append(this.$differ);
        sb.append(' ');
        sb.append(this.this$0.d);
        return sb.toString();
    }
}
