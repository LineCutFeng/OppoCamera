package com.heytap.cloudkit.libpay.upgrade.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.cloudkit.libpay.R$dimen;
import com.heytap.cloudkit.libpay.R$id;
import com.heytap.cloudkit.libpay.R$layout;
import com.heytap.cloudkit.libpay.R$string;
import com.heytap.cloudkit.libpay.R$style;
import com.heytap.cloudkit.libpay.coui.dialog.CloudAlertDialogBuilder;
import com.heytap.cloudkit.libpay.coui.panel.CloudPayPanelFragment;
import com.heytap.cloudkit.libpay.upgrade.http.response.CloudSpaceProductResponse;
import com.heytap.cloudkit.libpay.upgrade.http.response.SpaceProductBaseInfo;
import com.heytap.cloudkit.libpay.upgrade.viewmodel.BizContentViewModel;
import com.heytap.cloudkit.libpay.upgrade.viewmodel.CloudPayRecommendedViewModel;
import com.heytap.cloudkit.libpay.upgrade.viewmodel.CloudPayViewModel;
import com.heytap.cloudkit.libpay.widget.CloudPayButtonLayout;
import com.heytap.cloudkit.libpay.widget.CloudPayCategoryGroupLayout;
import com.heytap.cloudkit.libpay.widget.CloudPayChannelGroupLayout;
import com.heytap.cloudkit.libpay.widget.CloudPayPackageBenefitsGroupLayout;
import com.heytap.cloudkit.libpay.widget.CloudPayTitleLayout;
import com.oplus.aiunit.vision.ap3;
import com.oplus.aiunit.vision.bp3;
import com.oplus.aiunit.vision.bq3;
import com.oplus.aiunit.vision.cf3;
import com.oplus.aiunit.vision.dv3;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.gl3;
import com.oplus.aiunit.vision.hl3;
import com.oplus.aiunit.vision.hp3;
import com.oplus.aiunit.vision.kv3;
import com.oplus.aiunit.vision.occ;
import com.oplus.aiunit.vision.pv3;
import com.oplus.aiunit.vision.pw3;
import com.oplus.aiunit.vision.uo3;
import com.oplus.aiunit.vision.vo3;
import com.oplus.aiunit.vision.wo3;
import com.oplus.aiunit.vision.xo3;
import com.oplus.aiunit.vision.zo3;
import com.oplus.anim.EffectiveAnimationView;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes6.dex */
public class CloudPayRecommendedPanelFragment extends CloudPayPanelFragment implements CloudPayCategoryGroupLayout.c, CloudPayButtonLayout.a {
    public static final /* synthetic */ int q = 0;
    public CloudPayTitleLayout g;
    public CloudPayCategoryGroupLayout h;
    public CloudPayChannelGroupLayout i;
    public CloudPayPackageBenefitsGroupLayout j;
    public CloudPayButtonLayout k;
    public CloudPayRecommendedViewModel l;
    public BizContentViewModel m;
    public CloudPayViewModel n;
    public String o;
    public SpaceProductBaseInfo.ProductInfo p;

    /* loaded from: classes6.dex */
    public class a extends bq3 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bq3
        public final void a(View view) {
            String str;
            int i = CloudMorePayPanelFragment.s;
            Bundle bundle = new Bundle();
            bundle.putBoolean("key_from_third_app", false);
            CloudMorePayPanelFragment cloudMorePayPanelFragment = new CloudMorePayPanelFragment();
            cloudMorePayPanelFragment.setArguments(bundle);
            CloudPayRecommendedPanelFragment cloudPayRecommendedPanelFragment = CloudPayRecommendedPanelFragment.this;
            cloudPayRecommendedPanelFragment.N1(cloudMorePayPanelFragment);
            String str2 = cloudPayRecommendedPanelFragment.m.b;
            SpaceProductBaseInfo.ProductInfo productInfo = cloudPayRecommendedPanelFragment.p;
            if (productInfo == null || productInfo.getProductActivityInfo() == null) {
                str = "";
            } else {
                str = productInfo.getProductActivityInfo().getActivityId();
            }
            kv3.a aVar = new kv3.a("cloudkit_purchase", "more_menu_btn");
            HashMap hashMap = aVar.f6481a;
            hashMap.put("type", "click");
            hashMap.put("event_result", "page");
            hashMap.put("from_enter", str2);
            hashMap.put(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID, str);
            aVar.b(pw3.a());
            pv3.a.f8700a.a(new kv3(aVar));
        }
    }

    /* loaded from: classes6.dex */
    public class b extends bq3 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.bq3
        public final void a(View view) {
            Object obj;
            String str;
            long j;
            String str2;
            int i;
            String str3;
            String str4;
            String str5;
            long j2;
            String str6;
            int i2;
            CloudPayRecommendedPanelFragment cloudPayRecommendedPanelFragment = CloudPayRecommendedPanelFragment.this;
            if (!cloudPayRecommendedPanelFragment.k.b) {
                String string = cloudPayRecommendedPanelFragment.getString(R$string.cloudkit_cloud_service_upgrade_package_service_agreement);
                String string2 = cloudPayRecommendedPanelFragment.getString(R$string.cloudkit_automatic_renewal_agreement);
                String string3 = cloudPayRecommendedPanelFragment.getString(R$string.cloudkit_confirm_agreement_message, string, string2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string3);
                int indexOf = string3.indexOf(string);
                spannableStringBuilder.setSpan(new gl3(cloudPayRecommendedPanelFragment.requireContext(), new ap3(cloudPayRecommendedPanelFragment)), indexOf, string.length() + indexOf, 33);
                int indexOf2 = string3.indexOf(string2);
                spannableStringBuilder.setSpan(new gl3(cloudPayRecommendedPanelFragment.requireContext(), new bp3(cloudPayRecommendedPanelFragment)), indexOf2, string2.length() + indexOf2, 33);
                CloudAlertDialogBuilder cloudAlertDialogBuilder = new CloudAlertDialogBuilder(cloudPayRecommendedPanelFragment.requireContext());
                cloudAlertDialogBuilder.d(cloudPayRecommendedPanelFragment.getString(R$string.cloudkit_confirm_agreement_title));
                cloudAlertDialogBuilder.a(spannableStringBuilder);
                cloudAlertDialogBuilder.b(cloudPayRecommendedPanelFragment.getString(R$string.cloudkit_cancel), null);
                cloudAlertDialogBuilder.c(cloudPayRecommendedPanelFragment.getString(R$string.cloudkit_upgrade_pay_order), new xo3(cloudPayRecommendedPanelFragment, 0));
                TextView textView = (TextView) cloudAlertDialogBuilder.show().findViewById(16908299);
                if (textView != null) {
                    textView.setHighlightColor(0);
                    textView.setMovementMethod(new hl3());
                    return;
                }
                return;
            }
            view.setEnabled(false);
            Context requireContext = cloudPayRecommendedPanelFragment.requireContext();
            String string4 = cloudPayRecommendedPanelFragment.getResources().getString(R$string.cloudkit_processing_order);
            CloudAlertDialogBuilder cloudAlertDialogBuilder2 = new CloudAlertDialogBuilder(requireContext, R$style.CloudAlertDialogCenterLoading);
            cloudAlertDialogBuilder2.e = false;
            AlertDialog show = cloudAlertDialogBuilder2.show();
            EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) show.findViewById(R$id.progress);
            if (effectiveAnimationView != null) {
                if (cf3.a(show.getContext())) {
                    effectiveAnimationView.setAnimation("cloudkit_loading_night.json");
                } else {
                    effectiveAnimationView.setAnimation("cloudkit_loading.json");
                }
                effectiveAnimationView.playAnimation();
            }
            TextView textView2 = (TextView) show.findViewById(R$id.progress_tips);
            if (textView2 != null) {
                textView2.setText(string4);
                if (TextUtils.isEmpty(string4)) {
                    i2 = 8;
                } else {
                    i2 = 0;
                }
                textView2.setVisibility(i2);
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (cloudPayRecommendedPanelFragment.i.getWxpayView().isChecked()) {
                cloudPayRecommendedPanelFragment.n.c = "WXPAY";
            } else if (cloudPayRecommendedPanelFragment.i.getAlipayView().isChecked()) {
                cloudPayRecommendedPanelFragment.n.c = "ALIPAY";
            }
            CloudPayViewModel cloudPayViewModel = cloudPayRecommendedPanelFragment.n;
            Context requireContext2 = cloudPayRecommendedPanelFragment.requireContext();
            String str7 = cloudPayRecommendedPanelFragment.m.b;
            cloudPayViewModel.getClass();
            el3.d("CloudPayViewModel", "on pay click");
            MutableLiveData mutableLiveData = new MutableLiveData();
            dv3.e(new hp3(cloudPayViewModel, requireContext2, str7, mutableLiveData));
            mutableLiveData.observe(cloudPayRecommendedPanelFragment.getViewLifecycleOwner(), new zo3(cloudPayRecommendedPanelFragment, view, show, currentTimeMillis));
            String str8 = "";
            if (!(cloudPayRecommendedPanelFragment instanceof CloudMorePayPanelFragment)) {
                uo3.d dVar = (uo3.d) cloudPayRecommendedPanelFragment.l.f1522a.getValue();
                String str9 = cloudPayRecommendedPanelFragment.m.b;
                if (dVar == null || !dVar.b) {
                    i = 0;
                } else {
                    i = 1;
                }
                String str10 = cloudPayRecommendedPanelFragment.n.c;
                SpaceProductBaseInfo.ProductInfo productInfo = cloudPayRecommendedPanelFragment.p;
                if (productInfo == null || productInfo.getProductActivityInfo() == null) {
                    str4 = str10;
                    str3 = "0";
                    str5 = str8;
                } else {
                    str3 = "0";
                    str5 = productInfo.getProductActivityInfo().getActivityId();
                    str4 = str10;
                }
                kv3.a aVar = new kv3.a("cloudkit_purchase", "first_buy_btn");
                HashMap hashMap = aVar.f6481a;
                hashMap.put("type", "click");
                hashMap.put("event_result", "page");
                hashMap.put(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID, str5);
                hashMap.put("from_enter", str9);
                hashMap.put("is_more", Integer.valueOf(i));
                if (productInfo == null) {
                    j2 = 0;
                } else {
                    j2 = productInfo.getQuota().longValue();
                }
                hashMap.put("space", Long.valueOf(j2));
                if (productInfo == null) {
                    str6 = str3;
                } else {
                    str6 = productInfo.getPayPrice().toString();
                }
                hashMap.put("price", str6);
                if (productInfo != null) {
                    str8 = productInfo.getProductId();
                }
                hashMap.put("package_id", str8);
                hashMap.put("pay_type", str4);
                aVar.b(pw3.a());
                pv3.a.f8700a.a(new kv3(aVar));
                return;
            }
            String str11 = cloudPayRecommendedPanelFragment.m.b;
            String str12 = cloudPayRecommendedPanelFragment.n.c;
            SpaceProductBaseInfo.ProductInfo productInfo2 = cloudPayRecommendedPanelFragment.p;
            if (productInfo2 == null || productInfo2.getProductActivityInfo() == null) {
                obj = "pay_type";
                str = str8;
            } else {
                str = productInfo2.getProductActivityInfo().getActivityId();
                obj = "pay_type";
            }
            kv3.a aVar2 = new kv3.a("cloudkit_purchase", "choose_menu_buy_btn");
            HashMap hashMap2 = aVar2.f6481a;
            hashMap2.put("type", "click");
            hashMap2.put("event_result", "page");
            hashMap2.put(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID, str);
            hashMap2.put("from_enter", str11);
            hashMap2.put("is_more", 0);
            if (productInfo2 == null) {
                j = 0;
            } else {
                j = productInfo2.getQuota().longValue();
            }
            hashMap2.put("space", Long.valueOf(j));
            if (productInfo2 == null) {
                str2 = "0";
            } else {
                str2 = productInfo2.getPayPrice().toString();
            }
            hashMap2.put("price", str2);
            if (productInfo2 != null) {
                str8 = productInfo2.getProductId();
            }
            hashMap2.put("package_id", str8);
            hashMap2.put(obj, str12);
            aVar2.b(pw3.a());
            pv3.a.f8700a.a(new kv3(aVar2));
        }
    }

    public CloudPayRecommendedViewModel P1() {
        return (CloudPayRecommendedViewModel) new ViewModelProvider(requireParentFragment()).get(CloudPayRecommendedViewModel.class);
    }

    public final void Q1(String str) {
        if (TextUtils.isEmpty(str)) {
            el3.b("CloudPayRecommendedPanelFragment", "jumpToDeeplink web is empty");
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse("htcloud://cloud.heytap.com/route?pageType=1&pageId=1&pageUrl=" + str));
            startActivity(intent);
        } catch (Exception e) {
            el3.b("CloudPayRecommendedPanelFragment", "jumpToDeeplink " + e);
        }
    }

    public final void R1(SpaceProductBaseInfo.ProductVO productVO) {
        CloudPayPackageBenefitsGroupLayout cloudPayPackageBenefitsGroupLayout = this.j;
        String name = productVO.getName();
        cloudPayPackageBenefitsGroupLayout.j = name;
        RecyclerView.Adapter adapter = cloudPayPackageBenefitsGroupLayout.i.getAdapter();
        if (adapter instanceof CloudPayPackageBenefitsGroupLayout.a) {
            CloudPayPackageBenefitsGroupLayout.a aVar = (CloudPayPackageBenefitsGroupLayout.a) adapter;
            aVar.z(name);
            int i = 0;
            int i2 = 0;
            while (true) {
                List<CloudSpaceProductResponse.IdentityDescVO> list = aVar.f1527a;
                if (i2 >= list.size()) {
                    break;
                } else if (list.get(i2).isSelected()) {
                    i = i2;
                    break;
                } else {
                    i2++;
                }
            }
            if (!TextUtils.isEmpty(cloudPayPackageBenefitsGroupLayout.j) && i != 0) {
                cloudPayPackageBenefitsGroupLayout.k.scrollToPositionWithOffset(i, cloudPayPackageBenefitsGroupLayout.getResources().getDimensionPixelSize(R$dimen.cloudkit_pay_package_benefits_min_width));
            }
        }
    }

    public final void S1(SpaceProductBaseInfo.ProductInfo productInfo) {
        this.h.setPackageCancelMessage(productInfo);
        this.h.setPackageConvertMessage(productInfo);
        CloudPayChannelGroupLayout cloudPayChannelGroupLayout = this.i;
        List<String> supportChannel = productInfo.getSupportChannel();
        cloudPayChannelGroupLayout.f1526a.setVisibility(8);
        cloudPayChannelGroupLayout.b.setVisibility(8);
        String str = cloudPayChannelGroupLayout.c;
        if (TextUtils.isEmpty(str) || !supportChannel.contains(cloudPayChannelGroupLayout.c)) {
            str = supportChannel.get(0);
        }
        for (int i = 0; i < supportChannel.size(); i++) {
            String str2 = supportChannel.get(i);
            if ("WXPAY".equals(str2)) {
                cloudPayChannelGroupLayout.f1526a.setVisibility(0);
                if (TextUtils.equals(str2, str)) {
                    cloudPayChannelGroupLayout.f1526a.callOnClick();
                }
            }
            if ("ALIPAY".equals(str2)) {
                cloudPayChannelGroupLayout.b.setVisibility(0);
                if (TextUtils.equals(str2, str)) {
                    cloudPayChannelGroupLayout.b.callOnClick();
                }
            }
        }
        this.k.setPayAmount(productInfo.getDisplayPayPrice(requireContext()));
        this.n.b = productInfo;
        this.p = productInfo;
    }

    public final void T1() {
        uo3 value = this.l.f1522a.getValue();
        if (value instanceof uo3.d) {
            Q1(((uo3.d) value).f10907a.getRenewUrl());
        } else {
            el3.b("CloudPayRecommendedPanelFragment", "onRenewServiceClick CloudPayPackageUIState is not correct");
        }
    }

    public final void U1() {
        uo3 value = this.l.f1522a.getValue();
        if (value instanceof uo3.d) {
            Q1(((uo3.d) value).f10907a.getUpgradeUrl());
        } else {
            el3.b("CloudPayRecommendedPanelFragment", "onUpgradeServiceClick CloudPayPackageUIState is not correct");
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Button payButton = this.k.getPayButton();
        ViewGroup.LayoutParams layoutParams = payButton.getLayoutParams();
        layoutParams.width = getResources().getDimensionPixelOffset(R$dimen.cloudkit_larger_btn_width);
        payButton.setLayoutParams(layoutParams);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.m = (BizContentViewModel) new ViewModelProvider(requireActivity()).get(BizContentViewModel.class);
        this.n = (CloudPayViewModel) new ViewModelProvider(requireActivity()).get(CloudPayViewModel.class);
        CloudPayRecommendedViewModel P1 = P1();
        this.l = P1;
        if (!(P1.f1522a.getValue() instanceof uo3.d) || bundle != null) {
            this.l.y();
        }
    }

    @Override // com.heytap.cloudkit.libpay.coui.panel.CloudPayPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.d.setCancelMessage(getString(R$string.cloudkit_close));
        this.d.setOnCancelClickListener(new occ(this, 1));
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.cloudkit_fragment_recommended_pay_panel, this.e);
        this.g = (CloudPayTitleLayout) inflate.findViewById(R$id.title_layout);
        CloudPayCategoryGroupLayout cloudPayCategoryGroupLayout = (CloudPayCategoryGroupLayout) inflate.findViewById(R$id.category_layout);
        this.h = cloudPayCategoryGroupLayout;
        cloudPayCategoryGroupLayout.setMorePackageClickListener(new a());
        this.h.setProductSelectChangedListener(this);
        this.i = (CloudPayChannelGroupLayout) inflate.findViewById(R$id.channel_layout);
        this.j = (CloudPayPackageBenefitsGroupLayout) inflate.findViewById(R$id.benefits_layout);
        CloudPayButtonLayout cloudPayButtonLayout = (CloudPayButtonLayout) inflate.findViewById(R$id.pay_layout);
        this.k = cloudPayButtonLayout;
        cloudPayButtonLayout.setOnPayClickListener(new b());
        this.k.setLinkClickListener(this);
        this.l.f1522a.observe(getViewLifecycleOwner(), new vo3(this, 0));
        this.n.f1524a.observe(getViewLifecycleOwner(), new wo3(this, 0));
        this.g.setSummary(this.m.f1521a);
    }
}
