package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.view.MenuItem;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.albumsetpage.allalbum.ui.RecycleAlbumFragment;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseAlbumFragment.kt */
@SourceDebugExtension({"SMAP\nBaseAlbumFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseAlbumFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseAlbumFragment$addSpecifiedCountObserve$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2964:1\n1#2:2965\n*E\n"})
/* loaded from: classes8.dex */
public final class al1 extends Lambda implements Function1<AlbumViewData, Unit> {
    final /* synthetic */ BaseAlbumFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public al1(BaseAlbumFragment baseAlbumFragment) {
        super(1);
        this.this$0 = baseAlbumFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AlbumViewData albumViewData) {
        invoke(albumViewData);
        return Unit.INSTANCE;
    }

    public final void invoke(AlbumViewData albumViewData) {
        BaseAlbumFragment baseAlbumFragment;
        TemplateFragment.a aVar;
        Bundle specifiedCount;
        boolean z = false;
        boolean z2 = ((albumViewData == null || (specifiedCount = albumViewData.getSpecifiedCount()) == null) ? 0 : specifiedCount.getInt("key_create_memories_count")) > 30 && this.this$0.O0;
        BaseAlbumFragment baseAlbumFragment2 = this.this$0;
        boolean z3 = baseAlbumFragment2.P0;
        if (z2 != z3) {
            baseAlbumFragment2.P0 = !z3;
            MenuItem menuItem = baseAlbumFragment2.H1;
            if (menuItem != null) {
                if (!(baseAlbumFragment2.R3() && !baseAlbumFragment2.n0)) {
                    menuItem = null;
                }
                if (menuItem != null) {
                    this.this$0.X4();
                }
            }
        }
        BaseAlbumFragment baseAlbumFragment3 = this.this$0;
        baseAlbumFragment3.M0 = albumViewData;
        if (baseAlbumFragment3 instanceof RecycleAlbumFragment) {
            ewk ewk = baseAlbumFragment3.N0;
            if (ewk != null) {
                ewk.f = albumViewData;
            }
            if (baseAlbumFragment3.z3()) {
                BaseAlbumFragment baseAlbumFragment4 = this.this$0;
                TemplateFragment.a aVar2 = baseAlbumFragment4.T;
                if (aVar2 != null) {
                    aVar2.setSubtitle(BaseAlbumFragment.z4(baseAlbumFragment4));
                }
                ewk ewk2 = this.this$0.N0;
                if (ewk2 != null) {
                    ewk2.h = false;
                }
            }
            RecyclerView recyclerView = this.this$0.j0;
            if (recyclerView != null && (!recyclerView.isComputingLayout())) {
                z = true;
            }
            if (z) {
                this.this$0.O3().notifyItemChanged(this.this$0.O3().getItemCount() - 1);
            }
        } else if (baseAlbumFragment3.z3() && (aVar = (baseAlbumFragment = this.this$0).T) != null) {
            aVar.setSubtitle(BaseAlbumFragment.z4(baseAlbumFragment));
        }
    }
}
