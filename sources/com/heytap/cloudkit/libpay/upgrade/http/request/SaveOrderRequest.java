package com.heytap.cloudkit.libpay.upgrade.http.request;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.vdo;
import java.util.List;
import java.util.Map;

@Keep
/* loaded from: classes6.dex */
public class SaveOrderRequest {
    public static final String CN_CURRENCY = "CNY";
    private String currency;
    private String payChannel;
    private List<ProductItem> products;
    private String trackId;

    @Keep
    /* loaded from: classes6.dex */
    public static class ProductItem {
        private List<String> activities;
        private String productId;
        private String productType = "SPACE";
        private Map<String, String> properties;

        public List<String> getActivities() {
            return this.activities;
        }

        public String getProductId() {
            return this.productId;
        }

        public String getProductType() {
            return this.productType;
        }

        public Map<String, String> getProperties() {
            return this.properties;
        }

        public void setActivities(List<String> list) {
            this.activities = list;
        }

        public void setProductId(String str) {
            this.productId = str;
        }

        public void setProductType(String str) {
            this.productType = str;
        }

        public void setProperties(Map<String, String> map) {
            this.properties = map;
        }

        public String toString() {
            return "ProductItem(productId=" + getProductId() + ", productType=" + getProductType() + ", activities=" + getActivities() + ", properties=" + getProperties() + ")";
        }
    }

    public void setCurrency(String str) {
        this.currency = str;
    }

    public void setPayChannel(String str) {
        this.payChannel = str;
    }

    public void setProducts(List<ProductItem> list) {
        this.products = list;
    }

    public void setTrackId(String str) {
        this.trackId = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SaveOrderRequest{payChannel='");
        sb.append(this.payChannel);
        sb.append("', currency='");
        sb.append(this.currency);
        sb.append("', products=");
        sb.append(this.products);
        sb.append(", trackId='");
        return vdo.a(sb, this.trackId, "'}");
    }
}
