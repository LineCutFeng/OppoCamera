package com.heytap.cloudkit.libpay.upgrade.http.response;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.vdo;

@Keep
/* loaded from: classes6.dex */
public class PayResultResponse {
    private Long convertDays;
    private String currencySymbol;
    private Integer duration;
    private String headTitle;
    private String orderId;
    private Integer originPrice;
    private Integer payPrice;
    private String paymentId;
    private String productName;
    private Long quota;
    private Boolean refund = Boolean.FALSE;
    private Boolean renew;
    private String renewDesc;
    private Integer renewPrice;
    private Long renewTime;
    private String serviceName;
    private Integer status;
    private String upgradeDesc;
    private String userId;

    public Long getConvertDays() {
        return this.convertDays;
    }

    public String getCurrencySymbol() {
        return this.currencySymbol;
    }

    public Integer getDuration() {
        return this.duration;
    }

    public String getHeadTitle() {
        return this.headTitle;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public Integer getOriginPrice() {
        return this.originPrice;
    }

    public Integer getPayPrice() {
        return this.payPrice;
    }

    public String getPaymentId() {
        return this.paymentId;
    }

    public String getProductName() {
        return this.productName;
    }

    public Long getQuota() {
        return this.quota;
    }

    public Boolean getRefund() {
        return this.refund;
    }

    public Boolean getRenew() {
        return this.renew;
    }

    public String getRenewDesc() {
        return this.renewDesc;
    }

    public Integer getRenewPrice() {
        return this.renewPrice;
    }

    public Long getRenewTime() {
        return this.renewTime;
    }

    public String getServiceName() {
        return this.serviceName;
    }

    public Integer getStatus() {
        return this.status;
    }

    public String getUpgradeDesc() {
        return this.upgradeDesc;
    }

    public String getUserId() {
        return this.userId;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PayResultResponse{userId='");
        sb.append(this.userId);
        sb.append("', orderId='");
        sb.append(this.orderId);
        sb.append("', paymentId='");
        sb.append(this.paymentId);
        sb.append("', status=");
        sb.append(this.status);
        sb.append(", quota=");
        sb.append(this.quota);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", headTitle='");
        sb.append(this.headTitle);
        sb.append("', serviceName='");
        sb.append(this.serviceName);
        sb.append("', productName='");
        sb.append(this.productName);
        sb.append("', renewDesc='");
        sb.append(this.renewDesc);
        sb.append("', renewTime=");
        sb.append(this.renewTime);
        sb.append(", renewPrice=");
        sb.append(this.renewPrice);
        sb.append(", currencySymbol='");
        sb.append(this.currencySymbol);
        sb.append("', convertDays=");
        sb.append(this.convertDays);
        sb.append(", payPrice=");
        sb.append(this.payPrice);
        sb.append(", originPrice=");
        sb.append(this.originPrice);
        sb.append(", renew=");
        sb.append(this.renew);
        sb.append(", refund=");
        sb.append(this.refund);
        sb.append(", upgradeDesc='");
        return vdo.a(sb, this.upgradeDesc, "'}");
    }
}
