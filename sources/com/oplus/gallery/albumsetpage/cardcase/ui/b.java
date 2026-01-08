package com.oplus.gallery.albumsetpage.cardcase.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.res.ResourcesCompat;
import com.coui.appcompat.tips.def.COUIDefaultTopTips;
import com.oplus.aiunit.vision.bob;
import com.oplus.aiunit.vision.fl2;
import com.oplus.aiunit.vision.gy1;
import com.oplus.aiunit.vision.i63;
import com.oplus.aiunit.vision.uln;
import com.oplus.gallery.albumsetpage.R$drawable;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.cardcase.ui.b;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CardCaseHeaderTipsViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nCardCaseHeaderTipsViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardCaseHeaderTipsViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/cardcase/ui/CardCaseHeaderTipsViewDataBinding\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,136:1\n260#2:137\n*S KotlinDebug\n*F\n+ 1 CardCaseHeaderTipsViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/cardcase/ui/CardCaseHeaderTipsViewDataBinding\n*L\n126#1:137\n*E\n"})
/* loaded from: classes8.dex */
public final class b extends bob<uln> {
    public static final /* synthetic */ int m = 0;
    public final String f;
    public final a g;
    public final i63 h = new i63(this);
    public int i;
    public Function0<Unit> j;
    public Function0<Unit> k;
    public LinearLayout l;

    /* compiled from: CardCaseHeaderTipsViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a();

        void b();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, String str, a aVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "tipsText");
        Intrinsics.checkNotNullParameter(aVar, "listener");
        this.f = str;
        this.g = aVar;
        View inflate = LayoutInflater.from(context).inflate(R$layout.album_card_case_header_tips_view, (ViewGroup) null, false);
        this.l = (LinearLayout) inflate.findViewById(R$id.card_case_header_content);
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        Intrinsics.checkNotNullParameter(inflate, "<set-?>");
        this.c = inflate;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final void e(BaseViewHolder baseViewHolder, int i, uln uln) {
        BaseListViewHolder baseListViewHolder = (BaseListViewHolder) baseViewHolder;
        Intrinsics.checkNotNullParameter(baseListViewHolder, "itemViewHolder");
        COUIDefaultTopTips cOUIDefaultTopTips = (COUIDefaultTopTips) baseListViewHolder.f15517a.findViewById(R$id.card_case_header_tips);
        cOUIDefaultTopTips.setStartIcon(ResourcesCompat.getDrawable(cOUIDefaultTopTips.getResources(), R$drawable.album_selection_card, cOUIDefaultTopTips.getContext().getTheme()));
        cOUIDefaultTopTips.setTipsText(this.f);
        cOUIDefaultTopTips.setPositiveButton(cOUIDefaultTopTips.getContext().getResources().getString(R$string.main_move_in_card_case));
        cOUIDefaultTopTips.setPositiveButtonListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.h63
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b bVar = b.this;
                Intrinsics.checkNotNullParameter(bVar, "this$0");
                bVar.g.b();
            }
        });
        cOUIDefaultTopTips.setNegativeButton(cOUIDefaultTopTips.getContext().getResources().getString(R$string.main_network_tip_ignore));
        cOUIDefaultTopTips.setNegativeButtonListener(new fl2(this, 2));
        i63 i63 = this.h;
        cOUIDefaultTopTips.removeOnLayoutChangeListener(i63);
        cOUIDefaultTopTips.addOnLayoutChangeListener(i63);
        this.i = cOUIDefaultTopTips.getResources().getConfiguration().orientation;
    }

    @Override // com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        int i2 = this.f4837a.getResources().getConfiguration().orientation;
        this.i = i2;
        if (i2 == 2 && (function0 = this.k) != null) {
            function0.invoke();
        }
        return i();
    }
}
