package com.heytap.cloudkit.libpay.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.cloudkit.libpay.R$id;
import com.heytap.cloudkit.libpay.R$layout;
import com.heytap.cloudkit.libpay.coui.core.CloudCardListSelectedItemLinearLayout;
import com.heytap.cloudkit.libpay.upgrade.http.response.CloudSpaceProductResponse;
import java.util.List;

/* loaded from: classes6.dex */
public class CloudPayPackageBenefitsGroupLayout extends CloudCardListSelectedItemLinearLayout {
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final RecyclerView i;
    public String j;
    public final LinearLayoutManager k;

    /* loaded from: classes6.dex */
    public static class a extends RecyclerView.Adapter<b> {

        /* renamed from: a  reason: collision with root package name */
        public final List<CloudSpaceProductResponse.IdentityDescVO> f1527a;

        public a(List<CloudSpaceProductResponse.IdentityDescVO> list) {
            this.f1527a = list;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.f1527a.size();
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(@NonNull b bVar, int i) {
            b bVar2 = bVar;
            CloudSpaceProductResponse.IdentityDescVO identityDescVO = this.f1527a.get(i);
            bVar2.itemView.setTag(identityDescVO.getSpace());
            bVar2.f1528a.setText(identityDescVO.getIdentity());
            bVar2.b.setText(identityDescVO.getSpace());
            bVar2.c.setText(identityDescVO.getShare());
            bVar2.d.setText(identityDescVO.getRecovery());
            bVar2.e.setText(identityDescVO.getPrice());
            bVar2.itemView.setSelected(identityDescVO.isSelected());
        }

        /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public final b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.cloudkit_view_pay_package_benefits, viewGroup, false));
        }

        public final void z(String str) {
            List<CloudSpaceProductResponse.IdentityDescVO> list = this.f1527a;
            for (CloudSpaceProductResponse.IdentityDescVO identityDescVO : list) {
                identityDescVO.setSelected(TextUtils.equals(identityDescVO.getSpace(), str));
            }
            notifyItemRangeChanged(0, list.size());
        }
    }

    /* loaded from: classes6.dex */
    public static class b extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public final TextView f1528a;
        public final TextView b;
        public final TextView c;
        public final TextView d;
        public final TextView e;

        public b(@NonNull View view) {
            super(view);
            this.f1528a = (TextView) view.findViewById(R$id.tv_identity);
            this.b = (TextView) view.findViewById(R$id.tv_space);
            this.c = (TextView) view.findViewById(R$id.tv_share);
            this.d = (TextView) view.findViewById(R$id.tv_recovery);
            this.e = (TextView) view.findViewById(R$id.tv_price);
        }
    }

    public CloudPayPackageBenefitsGroupLayout(@NonNull Context context) {
        this(context, null);
    }

    public CloudPayPackageBenefitsGroupLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CloudPayPackageBenefitsGroupLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setOrientation(1);
        View.inflate(context, R$layout.cloudkit_layout_pay_package_benefits_group, this);
        this.c = (TextView) findViewById(16908310);
        this.d = (TextView) findViewById(R$id.tv_identity);
        this.e = (TextView) findViewById(R$id.tv_space);
        this.f = (TextView) findViewById(R$id.tv_share);
        this.g = (TextView) findViewById(R$id.tv_recovery);
        this.h = (TextView) findViewById(R$id.tv_price);
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.rv_list);
        this.i = recyclerView;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 0, false);
        this.k = linearLayoutManager;
        recyclerView.setLayoutManager(linearLayoutManager);
    }
}
