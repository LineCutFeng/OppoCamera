package com.heytap.cloudkit.libcommon.netrequest.bean;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.irl;
import java.util.ArrayList;
import java.util.List;

@Keep
/* loaded from: classes6.dex */
public class CloudIORoute {
    private List<String> address = new ArrayList();
    private String payloadData = "";
    private String payloadDek = "";

    public List<String> getAddress() {
        return this.address;
    }

    public String getPayloadData() {
        return this.payloadData;
    }

    public String getPayloadDek() {
        return this.payloadDek;
    }

    public void setAddress(List<String> list) {
        this.address = list;
    }

    public void setPayloadData(String str) {
        this.payloadData = str;
    }

    public void setPayloadDek(String str) {
        this.payloadDek = str;
    }

    public String toString() {
        return irl.a(new StringBuilder("CloudUserRoute{address="), this.address, '}');
    }
}
