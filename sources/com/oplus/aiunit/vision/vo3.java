package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.collection.LruCache;
import androidx.lifecycle.Observer;
import com.heytap.cloudkit.libpay.R$dimen;
import com.heytap.cloudkit.libpay.R$layout;
import com.heytap.cloudkit.libpay.R$string;
import com.heytap.cloudkit.libpay.coui.core.CloudEmptyStateView;
import com.heytap.cloudkit.libpay.upgrade.http.response.CloudSpaceProductResponse;
import com.heytap.cloudkit.libpay.upgrade.http.response.SpaceProductBaseInfo;
import com.heytap.cloudkit.libpay.upgrade.ui.CloudMorePayPanelFragment;
import com.heytap.cloudkit.libpay.upgrade.ui.CloudPayRecommendedPanelFragment;
import com.heytap.cloudkit.libpay.widget.CloudPayCategoryGroupLayout;
import com.heytap.cloudkit.libpay.widget.CloudPayPackageBenefitsGroupLayout;
import com.heytap.cloudkit.libpay.widget.CloudPayTabLayout;
import com.oplus.aiunit.vision.kv3;
import com.oplus.aiunit.vision.pv3;
import com.oplus.aiunit.vision.uo3;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.explorepage.view.ExplorerCardLayout;
import com.oplus.gallery.explorepage.view.SingleLineLayout;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class vo3 implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11355a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vo3(Object obj, int i) {
        this.f11355a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Integer num;
        long j;
        int i;
        long j2;
        boolean z;
        int i2;
        int i3 = 0;
        int i4 = this.f11355a;
        Object obj2 = this.b;
        switch (i4) {
            case 0:
                CloudPayRecommendedPanelFragment cloudPayRecommendedPanelFragment = (CloudPayRecommendedPanelFragment) obj2;
                uo3 uo3 = (uo3) obj;
                int i5 = CloudPayRecommendedPanelFragment.q;
                cloudPayRecommendedPanelFragment.getClass();
                if (uo3 instanceof uo3.c) {
                    cloudPayRecommendedPanelFragment.O1();
                    return;
                } else if (uo3 instanceof uo3.b) {
                    yo3 yo3 = new yo3(cloudPayRecommendedPanelFragment, 0);
                    cloudPayRecommendedPanelFragment.e.setVisibility(4);
                    cloudPayRecommendedPanelFragment.f.setVisibility(0);
                    CloudEmptyStateView cloudEmptyStateView = cloudPayRecommendedPanelFragment.f;
                    cloudEmptyStateView.f1513a.setVisibility(8);
                    boolean a2 = cf3.a(cloudEmptyStateView.getContext());
                    EffectiveAnimationView effectiveAnimationView = cloudEmptyStateView.c;
                    if (a2) {
                        effectiveAnimationView.setAnimation("cloudkit_no_content_night.json");
                    } else {
                        effectiveAnimationView.setAnimation("cloudkit_no_content.json");
                    }
                    effectiveAnimationView.setVisibility(0);
                    cloudEmptyStateView.setTitle(cloudEmptyStateView.getContext().getString(R$string.cloudkit_package_info_not_obtained_please_try_again_later));
                    cloudEmptyStateView.setSubtitle(null);
                    cloudEmptyStateView.a(cloudEmptyStateView.getContext().getString(R$string.cloudkit_click_refash), yo3);
                    return;
                } else if (uo3 instanceof uo3.a) {
                    uo3.a aVar = (uo3.a) uo3;
                    String str = aVar.f10906a;
                    cloudPayRecommendedPanelFragment.e.setVisibility(4);
                    cloudPayRecommendedPanelFragment.f.setVisibility(0);
                    CloudEmptyStateView cloudEmptyStateView2 = cloudPayRecommendedPanelFragment.f;
                    cloudEmptyStateView2.f1513a.setVisibility(8);
                    boolean a3 = cf3.a(cloudEmptyStateView2.getContext());
                    EffectiveAnimationView effectiveAnimationView2 = cloudEmptyStateView2.c;
                    if (a3) {
                        effectiveAnimationView2.setAnimation("cloudkit_no_content_night.json");
                    } else {
                        effectiveAnimationView2.setAnimation("cloudkit_no_content.json");
                    }
                    effectiveAnimationView2.setVisibility(0);
                    cloudEmptyStateView2.setTitle(str);
                    cloudEmptyStateView2.setSubtitle(aVar.b);
                    cloudEmptyStateView2.a(null, null);
                    return;
                } else if (uo3 instanceof uo3.d) {
                    uo3.d dVar = (uo3.d) uo3;
                    SpaceProductBaseInfo spaceProductBaseInfo = dVar.f10907a;
                    long j3 = dVar.c;
                    cloudPayRecommendedPanelFragment.e.setVisibility(0);
                    cloudPayRecommendedPanelFragment.f.setVisibility(8);
                    cloudPayRecommendedPanelFragment.i.setPayInfo(spaceProductBaseInfo.getPayInfo());
                    cloudPayRecommendedPanelFragment.h.setShowQuota(j3);
                    CloudPayCategoryGroupLayout cloudPayCategoryGroupLayout = cloudPayRecommendedPanelFragment.h;
                    cloudPayCategoryGroupLayout.getClass();
                    cloudPayCategoryGroupLayout.n = spaceProductBaseInfo.getCancelTips();
                    cloudPayCategoryGroupLayout.o = spaceProductBaseInfo.getConvertTips();
                    List<SpaceProductBaseInfo.ProductVO> productList = spaceProductBaseInfo.getProductList();
                    int size = productList.size();
                    boolean z2 = dVar.b;
                    ViewGroup viewGroup = cloudPayCategoryGroupLayout.g;
                    ViewGroup viewGroup2 = cloudPayCategoryGroupLayout.c;
                    if (size == 1) {
                        SpaceProductBaseInfo.ProductVO productVO = productList.get(0);
                        cloudPayCategoryGroupLayout.d.setText(cloudPayCategoryGroupLayout.getContext().getString(R$string.cloudkit_two_placeholder, productVO.getName(), productVO.getProductPrivilege()));
                        if (z2) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        cloudPayCategoryGroupLayout.setMorePackageVisibility(i2);
                        cloudPayCategoryGroupLayout.setPackageDescription(productVO.getDesc());
                        cloudPayCategoryGroupLayout.c(productVO.getProductInfoList());
                        viewGroup2.setVisibility(0);
                        viewGroup.setVisibility(8);
                        num = 0;
                        j = j3;
                        i = 0;
                    } else {
                        SpaceProductBaseInfo.ProductVO selectedProductVO = spaceProductBaseInfo.getSelectedProductVO(cloudPayCategoryGroupLayout.p);
                        CloudPayTabLayout cloudPayTabLayout = cloudPayCategoryGroupLayout.h;
                        cloudPayTabLayout.removeAllTabs();
                        int i6 = 0;
                        while (i6 < productList.size()) {
                            SpaceProductBaseInfo.ProductVO productVO2 = productList.get(i6);
                            if (selectedProductVO != null) {
                                j2 = j3;
                                z = productVO2.getQuota().equals(selectedProductVO.getQuota());
                            } else {
                                j2 = j3;
                                if (i6 == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            }
                            View inflate = LayoutInflater.from(cloudPayTabLayout.getContext()).inflate(R$layout.cloudkit_view_pay_tab, (ViewGroup) null);
                            ((TextView) inflate.findViewById(16908310)).setText(productVO2.getProductPrivilege());
                            ((TextView) inflate.findViewById(16908304)).setText(productVO2.getName());
                            cloudPayTabLayout.addTab(cloudPayTabLayout.newTab().setCustomView(inflate).setTag(productVO2), z);
                            i6++;
                            j3 = j2;
                            i3 = i3;
                        }
                        num = i3;
                        j = j3;
                        if (selectedProductVO != null) {
                            cloudPayCategoryGroupLayout.c(selectedProductVO.getProductInfoList());
                        }
                        viewGroup2.setVisibility(8);
                        i = 0;
                        viewGroup.setVisibility(0);
                    }
                    if (cloudPayCategoryGroupLayout.m != null && !productList.isEmpty()) {
                        ((CloudPayRecommendedPanelFragment) cloudPayCategoryGroupLayout.m).R1(productList.get(i));
                    }
                    CloudPayPackageBenefitsGroupLayout cloudPayPackageBenefitsGroupLayout = cloudPayRecommendedPanelFragment.j;
                    CloudSpaceProductResponse.IdentityDesc identityDesc = dVar.d;
                    if (identityDesc == null) {
                        cloudPayPackageBenefitsGroupLayout.setVisibility(8);
                    } else {
                        cloudPayPackageBenefitsGroupLayout.getClass();
                        cloudPayPackageBenefitsGroupLayout.c.setText(identityDesc.getTitle());
                        cloudPayPackageBenefitsGroupLayout.d.setText(identityDesc.getDescTitle().getIdentity());
                        cloudPayPackageBenefitsGroupLayout.e.setText(identityDesc.getDescTitle().getSpace());
                        cloudPayPackageBenefitsGroupLayout.f.setText(identityDesc.getDescTitle().getShare());
                        cloudPayPackageBenefitsGroupLayout.g.setText(identityDesc.getDescTitle().getRecovery());
                        cloudPayPackageBenefitsGroupLayout.h.setText(identityDesc.getDescTitle().getPrice());
                        CloudPayPackageBenefitsGroupLayout.a aVar2 = new CloudPayPackageBenefitsGroupLayout.a(identityDesc.getDescContent());
                        aVar2.z(cloudPayPackageBenefitsGroupLayout.j);
                        cloudPayPackageBenefitsGroupLayout.i.setAdapter(aVar2);
                        int i7 = 0;
                        while (true) {
                            List<CloudSpaceProductResponse.IdentityDescVO> list = aVar2.f1527a;
                            if (i7 >= list.size()) {
                                i7 = 0;
                            } else if (!list.get(i7).isSelected()) {
                                i7++;
                            }
                        }
                        if (!TextUtils.isEmpty(cloudPayPackageBenefitsGroupLayout.j) && i7 != 0) {
                            cloudPayPackageBenefitsGroupLayout.k.scrollToPositionWithOffset(i7, cloudPayPackageBenefitsGroupLayout.getResources().getDimensionPixelSize(R$dimen.cloudkit_pay_package_benefits_min_width));
                        }
                        cloudPayPackageBenefitsGroupLayout.setVisibility(0);
                    }
                    if (!(cloudPayRecommendedPanelFragment instanceof CloudMorePayPanelFragment)) {
                        String str2 = cloudPayRecommendedPanelFragment.m.b;
                        List<SpaceProductBaseInfo.ProductInfo> productInfoList = spaceProductBaseInfo.getProductList().get(0).getProductInfoList();
                        kv3.a aVar3 = new kv3.a("cloudkit_purchase", "purchase_page");
                        HashMap hashMap = aVar3.f6481a;
                        hashMap.put("type", "view");
                        hashMap.put("event_result", "empty");
                        hashMap.put("is_more", Integer.valueOf(z2 ? 1 : 0));
                        hashMap.put("from_enter", str2);
                        hashMap.put("package_list", pw3.b(productInfoList));
                        hashMap.put("is_free", num);
                        aVar3.b(pw3.a());
                        pv3.a.f8700a.a(new kv3(aVar3));
                        return;
                    }
                    SpaceProductBaseInfo.ProductVO selectedProductVO2 = spaceProductBaseInfo.getSelectedProductVO(j);
                    if (selectedProductVO2 != null) {
                        String str3 = cloudPayRecommendedPanelFragment.m.b;
                        List<SpaceProductBaseInfo.ProductInfo> productInfoList2 = selectedProductVO2.getProductInfoList();
                        kv3.a aVar4 = new kv3.a("cloudkit_purchase", "choose_menu_page");
                        HashMap hashMap2 = aVar4.f6481a;
                        hashMap2.put("type", "view");
                        hashMap2.put("event_result", "empty");
                        hashMap2.put("is_more", num);
                        hashMap2.put("from_enter", str3);
                        hashMap2.put("package_list", pw3.b(productInfoList2));
                        aVar4.b(pw3.a());
                        pv3.a.f8700a.a(new kv3(aVar4));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            default:
                mf7 mf7 = (mf7) obj2;
                List list2 = (List) obj;
                Intrinsics.checkNotNullParameter(mf7, "this$0");
                qi8.d("ExplorerCardLiveBinding." + ((Object) mf7.f7159a.getTvLeftTitle().getText()));
                ExplorerCardLayout explorerCardLayout = mf7.f7159a;
                SingleLineLayout slSingleLine = explorerCardLayout.getSlSingleLine();
                if (list2.size() < slSingleLine.getChildCount() || slSingleLine.getChildCount() > slSingleLine.getMaxCount()) {
                    int min = Math.min(slSingleLine.getMaxCount(), list2.size());
                    slSingleLine.removeViews(min, slSingleLine.getChildCount() - min);
                } else {
                    int min2 = Math.min(list2.size(), slSingleLine.getMaxCount());
                    for (int min3 = Math.min(slSingleLine.getChildCount(), slSingleLine.getMaxCount()); min3 < min2; min3++) {
                        slSingleLine.addView(mf7.c.invoke(slSingleLine));
                    }
                }
                int min4 = Math.min(slSingleLine.getChildCount(), slSingleLine.getMaxCount());
                for (int i8 = 0; i8 < min4; i8++) {
                    LruCache<Class<? extends b8a<?, ?>>, b8a<?, ?>> lruCache = w22.f11528a;
                    Class<? extends b8a<View, ac0>> cls = mf7.b;
                    Intrinsics.checkNotNullParameter(cls, "clazz");
                    LruCache<Class<? extends b8a<?, ?>>, b8a<?, ?>> lruCache2 = w22.f11528a;
                    b8a<?, ?> b8a = lruCache2.get(cls);
                    if (b8a == null) {
                        b8a = (b8a) cls.newInstance();
                        lruCache2.put(cls, b8a);
                    }
                    Intrinsics.checkNotNull(b8a, "null cannot be cast to non-null type T of com.oplus.gallery.foundation.uikit.binding.BindTools.getDataBinding");
                    View childAt = slSingleLine.getChildAt(i8);
                    Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                    b8a.a(childAt, list2.get(i8));
                }
                if (explorerCardLayout.getSlSingleLine().getMaxCount() <= list2.size()) {
                    bgi.a("ExplorerTabFragment");
                }
                qi8.g();
                return;
        }
    }
}
