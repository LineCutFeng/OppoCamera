package com.heytap.cloudkit.libpay.upgrade.http.request;

/* loaded from: classes6.dex */
public class CloudSaveOrderRequest {
    private long activityId;
    private int count;
    private int identityRightsId;
    private long packageId;
    private String payChannel;
    private String productDesc;
    private String productName;
    private String serialNo;
    private String sourceId;

    public CloudSaveOrderRequest(long j, long j2, int i, String str, String str2, String str3, String str4, int i2) {
        this.packageId = j;
        this.activityId = j2;
        this.identityRightsId = i;
        this.productName = str;
        this.productDesc = str2;
        this.payChannel = str3;
        this.serialNo = str4;
        this.count = i2;
    }

    public long getActivityId() {
        return this.activityId;
    }

    public int getCount() {
        return this.count;
    }

    public int getIdentityRightsId() {
        return this.identityRightsId;
    }

    public long getPackageId() {
        return this.packageId;
    }

    public String getPayChannel() {
        return this.payChannel;
    }

    public String getProductDesc() {
        return this.productDesc;
    }

    public String getProductName() {
        return this.productName;
    }

    public String getSerialNo() {
        return this.serialNo;
    }

    public String getSourceId() {
        return this.sourceId;
    }

    public void setActivityId(long j) {
        this.activityId = j;
    }

    public void setCount(int i) {
        this.count = i;
    }

    public void setIdentityRightsId(int i) {
        this.identityRightsId = i;
    }

    public void setPackageId(long j) {
        this.packageId = j;
    }

    public void setPayChannel(String str) {
        this.payChannel = str;
    }

    public void setProductDesc(String str) {
        this.productDesc = str;
    }

    public void setProductName(String str) {
        this.productName = str;
    }

    public void setSerialNo(String str) {
        this.serialNo = str;
    }

    public void setSourceId(String str) {
        this.sourceId = str;
    }
}
