package com.heytap.cloudkit.libpay.widget;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.text.HtmlCompat;
import com.google.android.material.tabs.TabLayout;
import com.heytap.cloudkit.libpay.R$dimen;
import com.heytap.cloudkit.libpay.R$drawable;
import com.heytap.cloudkit.libpay.R$id;
import com.heytap.cloudkit.libpay.R$layout;
import com.heytap.cloudkit.libpay.R$string;
import com.heytap.cloudkit.libpay.coui.core.CloudCardListSelectedItemLinearLayout;
import com.heytap.cloudkit.libpay.coui.dialog.CloudAlertDialogBuilder;
import com.heytap.cloudkit.libpay.upgrade.http.response.SpaceProductBaseInfo;
import com.heytap.cloudkit.libpay.upgrade.ui.CloudPayRecommendedPanelFragment;
import com.oplus.aiunit.vision.bq3;
import com.oplus.aiunit.vision.gl3;
import com.oplus.aiunit.vision.hl3;
import com.oplus.aiunit.vision.ts7;
import com.oplus.aiunit.vision.us7;
import java.util.List;

/* loaded from: classes6.dex */
public class CloudPayCategoryGroupLayout extends CloudCardListSelectedItemLinearLayout implements TabLayout.OnTabSelectedListener {
    public final ViewGroup c;
    public final TextView d;
    public final TextView e;
    public final LinearLayoutCompat f;
    public final ViewGroup g;
    public final CloudPayTabLayout h;
    public final CloudPayPackageView i;
    public final CloudPayPackageView j;
    public final TextView k;
    public final TextView l;
    public c m;
    public SpaceProductBaseInfo.TipsVO n;
    public SpaceProductBaseInfo.TipsVO o;
    public long p;

    /* loaded from: classes6.dex */
    public class a extends bq3 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bq3
        public final void a(View view) {
            CloudPayCategoryGroupLayout cloudPayCategoryGroupLayout = CloudPayCategoryGroupLayout.this;
            if (cloudPayCategoryGroupLayout.n != null) {
                CloudAlertDialogBuilder cloudAlertDialogBuilder = new CloudAlertDialogBuilder(cloudPayCategoryGroupLayout.getContext());
                cloudAlertDialogBuilder.d(cloudPayCategoryGroupLayout.n.getTitle());
                cloudAlertDialogBuilder.a(cloudPayCategoryGroupLayout.n.getContent());
                cloudAlertDialogBuilder.c(cloudAlertDialogBuilder.getContext().getString(R$string.cloudkit_knew), null);
                cloudAlertDialogBuilder.show();
            }
        }
    }

    /* loaded from: classes6.dex */
    public class b extends bq3 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.bq3
        public final void a(View view) {
            CloudPayCategoryGroupLayout cloudPayCategoryGroupLayout = CloudPayCategoryGroupLayout.this;
            if (cloudPayCategoryGroupLayout.o != null) {
                CloudAlertDialogBuilder cloudAlertDialogBuilder = new CloudAlertDialogBuilder(cloudPayCategoryGroupLayout.getContext());
                cloudAlertDialogBuilder.d(cloudPayCategoryGroupLayout.o.getTitle());
                cloudAlertDialogBuilder.a(HtmlCompat.fromHtml(cloudPayCategoryGroupLayout.o.getContent(), 63));
                cloudAlertDialogBuilder.c(cloudAlertDialogBuilder.getContext().getString(R$string.cloudkit_knew), null);
                cloudAlertDialogBuilder.show();
            }
        }
    }

    /* loaded from: classes6.dex */
    public interface c {
    }

    public CloudPayCategoryGroupLayout(@NonNull Context context) {
        this(context, null);
    }

    public static void a(CloudPayCategoryGroupLayout cloudPayCategoryGroupLayout, View view) {
        boolean z;
        CloudPayPackageView cloudPayPackageView = cloudPayCategoryGroupLayout.i;
        boolean z2 = true;
        if (view == cloudPayPackageView) {
            z = true;
        } else {
            z = false;
        }
        cloudPayPackageView.setChecked(z);
        CloudPayPackageView cloudPayPackageView2 = cloudPayCategoryGroupLayout.j;
        if (view != cloudPayPackageView2) {
            z2 = false;
        }
        cloudPayPackageView2.setChecked(z2);
        SpaceProductBaseInfo.ProductInfo productInfo = (SpaceProductBaseInfo.ProductInfo) view.getTag();
        cloudPayPackageView.setQuota(productInfo.getQuota().longValue());
        cloudPayPackageView2.setQuota(productInfo.getQuota().longValue());
        c cVar = cloudPayCategoryGroupLayout.m;
        if (cVar != null) {
            ((CloudPayRecommendedPanelFragment) cVar).S1(productInfo);
        }
    }

    public final void b(CloudPayPackageView cloudPayPackageView, SpaceProductBaseInfo.ProductInfo productInfo, boolean z) {
        if (productInfo == null) {
            cloudPayPackageView.setVisibility(8);
            return;
        }
        cloudPayPackageView.setTag(productInfo);
        cloudPayPackageView.setTitle(productInfo.getProductDescribe().getHead());
        cloudPayPackageView.setSummary(productInfo.getProductDescribe().getBottom());
        cloudPayPackageView.setAssignment(productInfo.getProductDescribe().getExtraBottom());
        cloudPayPackageView.setPrice(productInfo.getDisplayPayPrice(getContext()));
        if (!productInfo.getHasDiscount().booleanValue() || productInfo.getProductActivityInfo().getCornerMarkInfo() == null || !productInfo.getProductActivityInfo().getCornerMarkInfo().getShowCornerMark().booleanValue()) {
            cloudPayPackageView.setLabel(null);
        } else {
            cloudPayPackageView.setLabel(productInfo.getProductActivityInfo().getCornerMarkInfo().getCornerMarkName());
        }
        cloudPayPackageView.setChecked(z);
        cloudPayPackageView.setQuota(productInfo.getQuota().longValue());
        cloudPayPackageView.setVisibility(0);
    }

    public final void c(List<SpaceProductBaseInfo.ProductInfo> list) {
        boolean isEmpty = list.isEmpty();
        CloudPayPackageView cloudPayPackageView = this.j;
        CloudPayPackageView cloudPayPackageView2 = this.i;
        if (isEmpty) {
            b(cloudPayPackageView2, null, false);
            b(cloudPayPackageView, null, false);
            return;
        }
        c cVar = this.m;
        if (cVar != null) {
            ((CloudPayRecommendedPanelFragment) cVar).S1(list.get(0));
        }
        b(cloudPayPackageView2, list.get(0), true);
        if (list.size() == 1) {
            ViewGroup.LayoutParams layoutParams = cloudPayPackageView2.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = getContext().getResources().getDimensionPixelSize(R$dimen.cloudkit_pay_package_max_width);
                cloudPayPackageView2.setLayoutParams(layoutParams);
            }
            b(cloudPayPackageView, null, false);
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = cloudPayPackageView2.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = -2;
            cloudPayPackageView2.setLayoutParams(layoutParams2);
        }
        b(cloudPayPackageView, list.get(1), false);
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabSelected(TabLayout.Tab tab) {
        SpaceProductBaseInfo.ProductVO productVO = (SpaceProductBaseInfo.ProductVO) tab.getTag();
        if (productVO != null) {
            c(productVO.getProductInfoList());
            c cVar = this.m;
            if (cVar != null) {
                ((CloudPayRecommendedPanelFragment) cVar).R1(productVO);
            }
        }
    }

    public void setMorePackageClickListener(View.OnClickListener onClickListener) {
        this.e.setOnClickListener(onClickListener);
    }

    public void setMorePackageVisibility(int i) {
        this.e.setVisibility(i);
    }

    public void setPackageCancelMessage(SpaceProductBaseInfo.ProductInfo productInfo) {
        int i;
        String subTitle = productInfo.getProductDescribe().getSubTitle();
        boolean isEmpty = TextUtils.isEmpty(subTitle);
        TextView textView = this.k;
        if (isEmpty || !subTitle.contains("<a class=\"cancelautopay\">")) {
            textView.setText(subTitle);
        } else {
            String replace = subTitle.replace("<a class=\"cancelautopay\">", "<").replace("</a>", ">");
            String substring = replace.substring(replace.indexOf("<") + 1, replace.indexOf(">"));
            subTitle = replace.replace("<", "").replace(">", "");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(subTitle);
            int indexOf = subTitle.indexOf(substring);
            spannableStringBuilder.setSpan(new gl3(getContext(), new a()), indexOf, substring.length() + indexOf, 33);
            textView.setText(spannableStringBuilder);
        }
        if (TextUtils.isEmpty(subTitle)) {
            i = 8;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
    }

    public void setPackageConvertMessage(SpaceProductBaseInfo.ProductInfo productInfo) {
        String convertTitle = productInfo.getProductDescribe().getConvertTitle();
        boolean isEmpty = TextUtils.isEmpty(convertTitle);
        TextView textView = this.l;
        if (isEmpty) {
            textView.setVisibility(8);
            return;
        }
        SpannableStringBuilder append = new SpannableStringBuilder(convertTitle).append((CharSequence) "  ");
        int length = convertTitle.length() + 1;
        int length2 = append.length();
        append.setSpan(new ImageSpan(getContext(), R$drawable.cloudkit_ic_info), length, length2, 33);
        append.setSpan(new gl3(getContext(), new b()), length, length2, 33);
        textView.setText(append);
        textView.setVisibility(0);
    }

    public void setPackageDescription(List<String> list) {
        LinearLayoutCompat linearLayoutCompat = this.f;
        if (list == null || list.isEmpty()) {
            linearLayoutCompat.setVisibility(8);
            return;
        }
        linearLayoutCompat.removeAllViews();
        for (int i = 0; i < list.size(); i++) {
            TextView textView = (TextView) View.inflate(getContext(), R$layout.cloudkit_view_pay_package_description, null);
            textView.setText(list.get(i));
            linearLayoutCompat.addView(textView);
        }
        linearLayoutCompat.setVisibility(0);
    }

    public void setProductSelectChangedListener(c cVar) {
        this.m = cVar;
    }

    public void setShowQuota(long j) {
        this.p = j;
    }

    public CloudPayCategoryGroupLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CloudPayCategoryGroupLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setOrientation(1);
        View.inflate(context, R$layout.cloudkit_layout_pay_category_group, this);
        this.c = (ViewGroup) findViewById(R$id.single_package_layout);
        this.d = (TextView) findViewById(R$id.tv_package_name);
        this.e = (TextView) findViewById(R$id.tv_package_more);
        this.f = (LinearLayoutCompat) findViewById(R$id.ll_package_description);
        this.g = (ViewGroup) findViewById(R$id.more_package_layout);
        CloudPayTabLayout cloudPayTabLayout = (CloudPayTabLayout) findViewById(R$id.tab_layout);
        this.h = cloudPayTabLayout;
        cloudPayTabLayout.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) this);
        CloudPayPackageView cloudPayPackageView = (CloudPayPackageView) findViewById(R$id.month);
        this.i = cloudPayPackageView;
        cloudPayPackageView.setOnClickListener(new ts7(this, 1));
        CloudPayPackageView cloudPayPackageView2 = (CloudPayPackageView) findViewById(R$id.year);
        this.j = cloudPayPackageView2;
        cloudPayPackageView2.setOnClickListener(new us7(this, 1));
        TextView textView = (TextView) findViewById(R$id.tv_package_cancel);
        this.k = textView;
        textView.setMovementMethod(new hl3());
        textView.setHighlightColor(0);
        TextView textView2 = (TextView) findViewById(R$id.tv_package_convert);
        this.l = textView2;
        textView2.setHighlightColor(0);
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabReselected(TabLayout.Tab tab) {
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabUnselected(TabLayout.Tab tab) {
    }
}
