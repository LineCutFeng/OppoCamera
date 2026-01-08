package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.statement.COUIUserStatementDialog;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class pm2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ COUIUserStatementDialog.OnItemClickListener f8563a;
    public final /* synthetic */ COUIUserStatementDialog.ListItemViewHolder b;

    public /* synthetic */ pm2(COUIUserStatementDialog.OnItemClickListener onItemClickListener, COUIUserStatementDialog.ListItemViewHolder listItemViewHolder) {
        this.f8563a = onItemClickListener;
        this.b = listItemViewHolder;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        COUIUserStatementDialog.ListItemViewHolder.bindListener$lambda$0(this.f8563a, this.b, view);
    }
}
