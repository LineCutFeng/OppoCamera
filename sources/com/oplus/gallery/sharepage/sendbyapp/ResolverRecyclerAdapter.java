package com.oplus.gallery.sharepage.sendbyapp;

import android.app.Dialog;
import android.content.Intent;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lsj;
import com.oplus.aiunit.vision.rs;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.sharepage.sendbyapp.BaseResolverRecyclerAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ResolverRecyclerAdapter.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/sharepage/sendbyapp/ResolverRecyclerAdapter;", "Lcom/oplus/gallery/sharepage/sendbyapp/BaseResolverRecyclerAdapter;", "Lcom/oplus/gallery/sharepage/sendbyapp/BaseResolverRecyclerAdapter$a;", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nResolverRecyclerAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResolverRecyclerAdapter.kt\ncom/oplus/gallery/sharepage/sendbyapp/ResolverRecyclerAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,169:1\n1#2:170\n*E\n"})
/* loaded from: classes10.dex */
public final class ResolverRecyclerAdapter extends BaseResolverRecyclerAdapter implements BaseResolverRecyclerAdapter.a {
    public final Dialog h;
    public final boolean i;
    public final lsj<fue> j;
    public TrackCallerEntry k;
    public rs l;
    public final BaseActivity m;
    public int n;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ResolverRecyclerAdapter(BaseActivity baseActivity, Dialog dialog, boolean z, lsj<fue> lsj, Intent intent) {
        super(baseActivity, intent);
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        this.h = dialog;
        this.i = z;
        this.j = lsj;
        this.m = baseActivity;
    }

    @Override // com.oplus.gallery.sharepage.sendbyapp.BaseResolverRecyclerAdapter.a
    public final void e(int i) {
        kg8.e("ResolverRecyclerAdapter", "OnItemClick", null);
        if (e8k.g()) {
            kg8.K("ResolverRecyclerAdapter", "onItemClick() isFastDoubleClick", null);
            return;
        }
        this.n = i;
        rs rsVar = this.l;
        if (rsVar != null) {
            rsVar.b(i, null);
        }
    }
}
