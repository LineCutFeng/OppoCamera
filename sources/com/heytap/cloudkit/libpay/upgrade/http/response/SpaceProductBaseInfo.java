package com.heytap.cloudkit.libpay.upgrade.http.response;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;

@Keep
/* loaded from: classes6.dex */
public class SpaceProductBaseInfo {
    private TipsVO cancelTips;
    private TipsVO convertTips;
    private Boolean hasProduct;
    private PayInfo payInfo;
    private List<ProductVO> productList;
    private String renewUrl;
    private TipsVO tips;
    private String upgradeUrl;

    @Keep
    /* loaded from: classes6.dex */
    public static class CornerMark {
        private String cornerMarkName;
        private Boolean showCornerMark = Boolean.FALSE;

        public String getCornerMarkName() {
            return this.cornerMarkName;
        }

        public Boolean getShowCornerMark() {
            return this.showCornerMark;
        }
    }

    @Keep
    /* loaded from: classes6.dex */
    public static class DetailsMark {
        private String detailsMarkName;
        private Boolean showDetailsMark = Boolean.FALSE;

        public String getDetailsMarkName() {
            return this.detailsMarkName;
        }

        public Boolean getShowDetailsMark() {
            return this.showDetailsMark;
        }
    }

    @Keep
    /* loaded from: classes6.dex */
    public static class ExtendInfo {
        private Integer fragmentNumber;

        public Integer getFragmentNumber() {
            return this.fragmentNumber;
        }
    }

    @Keep
    /* loaded from: classes6.dex */
    public static class PayInfo {
        private String payChannel;

        public String getPayChannel() {
            return this.payChannel;
        }

        public void setPayChannel(String str) {
            this.payChannel = str;
        }
    }

    @Keep
    /* loaded from: classes6.dex */
    public static class ProductActivityInfo {
        private String activityId;
        private CornerMark cornerMarkInfo;
        private DetailsMark detailsMarkInfo;
        private Boolean discountForCoupon = Boolean.FALSE;
        private Integer discountPrice;
        private String discountType;
        private ExtendInfo extendInfo;
        private Integer rate;
        private Boolean saleActivity;

        public String getActivityId() {
            return this.activityId;
        }

        public CornerMark getCornerMarkInfo() {
            return this.cornerMarkInfo;
        }

        public DetailsMark getDetailsMarkInfo() {
            return this.detailsMarkInfo;
        }

        public Boolean getDiscountForCoupon() {
            return this.discountForCoupon;
        }

        public Integer getDiscountPrice() {
            return this.discountPrice;
        }

        public String getDiscountType() {
            return this.discountType;
        }

        public ExtendInfo getExtendInfo() {
            return this.extendInfo;
        }

        public Integer getRate() {
            return this.rate;
        }

        public Boolean getSaleActivity() {
            return this.saleActivity;
        }
    }

    @Keep
    /* loaded from: classes6.dex */
    public static class ProductConvertInfo {
        private Long convertDays;
        private Boolean refund = Boolean.FALSE;

        public Long getConvertDays() {
            return this.convertDays;
        }

        public Boolean getRefund() {
            return this.refund;
        }
    }

    @Keep
    /* loaded from: classes6.dex */
    public static class ProductDescribe {
        private String bottom;
        private String convertTitle;
        private String desc;
        private String extraBottom;
        private String head;
        private String payTitle;
        private String remark;
        private String subTitle;

        public String getBottom() {
            return this.bottom;
        }

        public String getConvertTitle() {
            return this.convertTitle;
        }

        public String getDesc() {
            return this.desc;
        }

        public String getExtraBottom() {
            return this.extraBottom;
        }

        public String getHead() {
            return this.head;
        }

        public String getPayTitle() {
            return this.payTitle;
        }

        public String getRemark() {
            return this.remark;
        }

        public String getSubTitle() {
            return this.subTitle;
        }
    }

    @Keep
    /* loaded from: classes6.dex */
    public static class ProductInfo {
        private String country;
        private String currency;
        private String currencySymbol;
        private Integer duration;
        private Boolean hasDiscount = Boolean.FALSE;
        private Integer price;
        private ProductActivityInfo productActivityInfo;
        private ProductConvertInfo productConvertInfo;
        private ProductDescribe productDescribe;
        private String productId;
        private Long quota;
        private Boolean renew;
        private Integer renewType;
        private List<String> supportChannel;

        private String formatLocaleNumber(Context context, double d, String str) {
            return new DecimalFormat(str, new DecimalFormatSymbols(context.getResources().getConfiguration().locale)).format(d);
        }

        public String getCountry() {
            return this.country;
        }

        public String getCurrency() {
            return this.currency;
        }

        public String getCurrencySymbol() {
            return this.currencySymbol;
        }

        public String getDisplayPayPrice(Context context) {
            String str;
            String replaceAll = String.valueOf((((float) getPayPrice().intValue()) * 1.0f) / 100.0f).replaceAll("\\.?0+$", "");
            try {
                if (!replaceAll.contains(".")) {
                    str = "0";
                } else if ((replaceAll.length() - replaceAll.indexOf(".")) - 1 == 1) {
                    str = "0.0";
                } else {
                    str = "0.00";
                }
                return formatLocaleNumber(context, Double.parseDouble(replaceAll), str);
            } catch (NumberFormatException unused) {
                return replaceAll;
            }
        }

        public Integer getDuration() {
            return this.duration;
        }

        public Boolean getHasDiscount() {
            return this.hasDiscount;
        }

        public Integer getPayPrice() {
            if (!this.hasDiscount.booleanValue() || getProductActivityInfo() == null) {
                return this.price;
            }
            return getProductActivityInfo().discountPrice;
        }

        public Integer getPrice() {
            return this.price;
        }

        public ProductActivityInfo getProductActivityInfo() {
            return this.productActivityInfo;
        }

        public ProductConvertInfo getProductConvertInfo() {
            return this.productConvertInfo;
        }

        public ProductDescribe getProductDescribe() {
            return this.productDescribe;
        }

        public String getProductId() {
            return this.productId;
        }

        public Long getQuota() {
            return this.quota;
        }

        public Boolean getRenew() {
            return this.renew;
        }

        public Integer getRenewType() {
            return this.renewType;
        }

        public List<String> getSupportChannel() {
            return this.supportChannel;
        }
    }

    @Keep
    /* loaded from: classes6.dex */
    public static class ProductVO {
        private List<String> desc;
        private String name;
        private List<ProductInfo> productInfoList;
        private String productPrivilege;
        private Long quota;

        public List<String> getDesc() {
            return this.desc;
        }

        public String getName() {
            return this.name;
        }

        public List<ProductInfo> getProductInfoList() {
            return this.productInfoList;
        }

        public String getProductPrivilege() {
            return this.productPrivilege;
        }

        public Long getQuota() {
            return this.quota;
        }
    }

    @Keep
    /* loaded from: classes6.dex */
    public static class TipsVO {
        private String content;
        private String title;

        public String getContent() {
            return this.content;
        }

        public String getTitle() {
            return this.title;
        }
    }

    public TipsVO getCancelTips() {
        return this.cancelTips;
    }

    public TipsVO getConvertTips() {
        return this.convertTips;
    }

    public Boolean getHasProduct() {
        return this.hasProduct;
    }

    public PayInfo getPayInfo() {
        return this.payInfo;
    }

    public List<ProductVO> getProductList() {
        List<ProductVO> list = this.productList;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public String getRenewUrl() {
        return this.renewUrl;
    }

    @Nullable
    public ProductVO getSelectedProductVO(long j) {
        if (getProductList().isEmpty()) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= getProductList().size()) {
                break;
            } else if (getProductList().get(i2).getQuota().longValue() == j) {
                i = i2;
                break;
            } else {
                i2++;
            }
        }
        return getProductList().get(i);
    }

    public TipsVO getTips() {
        return this.tips;
    }

    public String getUpgradeUrl() {
        return this.upgradeUrl;
    }

    public void setRenewUrl(String str) {
        this.renewUrl = str;
    }

    public void setUpgradeUrl(String str) {
        this.upgradeUrl = str;
    }
}
