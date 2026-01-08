package com.oplus.support.dmp.aiask.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.support.dmp.aiask.R$id;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ViewHolderFactory.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/support/dmp/aiask/adapter/PanelMoreViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "aiaskui_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nViewHolderFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewHolderFactory.kt\ncom/oplus/support/dmp/aiask/adapter/PanelMoreViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,471:1\n1#2:472\n1864#3,3:473\n766#3:476\n857#3,2:477\n1559#3:479\n1590#3,4:480\n1864#3,3:486\n37#4,2:484\n*S KotlinDebug\n*F\n+ 1 ViewHolderFactory.kt\ncom/oplus/support/dmp/aiask/adapter/PanelMoreViewHolder\n*L\n420#1:473,3\n451#1:476\n451#1:477,2\n451#1:479\n451#1:480,4\n456#1:486,3\n454#1:484,2\n*E\n"})
/* loaded from: classes8.dex */
public final class PanelMoreViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public final View f16044a;
    public final TextView b;
    public final ImageView c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PanelMoreViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.f16044a = view;
        View findViewById = view.findViewById(R$id.ai_ask_item_more_result_title);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.b = (TextView) findViewById;
        View findViewById2 = view.findViewById(R$id.iv_icons);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.c = (ImageView) findViewById2;
    }
}
