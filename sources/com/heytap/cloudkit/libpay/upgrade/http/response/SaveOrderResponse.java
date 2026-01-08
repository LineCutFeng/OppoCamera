package com.heytap.cloudkit.libpay.upgrade.http.response;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.vdo;

@Keep
/* loaded from: classes6.dex */
public class SaveOrderResponse {
    private String countryCode;
    private String currency;
    private String orderId;
    private String payChannel;
    private Integer payType;
    private String paymentId;
    private String prePayToken;

    public String getCountryCode() {
        return this.countryCode;
    }

    public String getCurrency() {
        return this.currency;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getPayChannel() {
        return this.payChannel;
    }

    public Integer getPayType() {
        return this.payType;
    }

    public String getPaymentId() {
        return this.paymentId;
    }

    public String getPrePayToken() {
        return this.prePayToken;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("SaveOrderResponse{orderId='");
        sb.append(this.orderId);
        sb.append("', payType=");
        sb.append(this.payType);
        sb.append(", paymentId='");
        sb.append(this.paymentId);
        sb.append("', prePayToken='");
        if (this.prePayToken != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append("', payChannel='");
        sb.append(this.payChannel);
        sb.append("', countryCode='");
        sb.append(this.countryCode);
        sb.append("', currency='");
        return vdo.a(sb, this.currency, "'}");
    }
}
