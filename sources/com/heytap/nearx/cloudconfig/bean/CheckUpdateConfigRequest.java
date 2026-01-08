package com.heytap.nearx.cloudconfig.bean;

import com.heytap.nearx.protobuff.wire.FieldEncoding;
import com.heytap.nearx.protobuff.wire.Message;
import com.heytap.nearx.protobuff.wire.ProtoAdapter;
import com.heytap.nearx.protobuff.wire.WireField;
import com.oplus.aiunit.vision.qa3;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* compiled from: CheckUpdateConfigRequest.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000  2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 BK\u0012\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJN\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000b2\b\b\u0002\u0010\f\u001a\u00020\rJ\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0002H\u0017J\b\u0010\u001f\u001a\u00020\u0007H\u0016R\"\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000b8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006!"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigRequest;", "Lcom/heytap/nearx/protobuff/wire/Message;", "", "item_list", "", "Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigItem;", "product_id", "", "system_condition", "Lcom/heytap/nearx/cloudconfig/bean/SystemCondition;", "custom_params", "", "unknownFields", "Lokio/ByteString;", "(Ljava/util/List;Ljava/lang/String;Lcom/heytap/nearx/cloudconfig/bean/SystemCondition;Ljava/util/Map;Lokio/ByteString;)V", "getCustom_params", "()Ljava/util/Map;", "getItem_list", "()Ljava/util/List;", "getProduct_id", "()Ljava/lang/String;", "getSystem_condition", "()Lcom/heytap/nearx/cloudconfig/bean/SystemCondition;", "copy", "equals", "", "other", "", "hashCode", "", "newBuilder", "toString", "Companion", "cloudconfig-proto"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class CheckUpdateConfigRequest extends Message {
    @JvmField
    public static final ProtoAdapter<CheckUpdateConfigRequest> ADAPTER;
    public static final Companion Companion;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", keyAdapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", tag = 4)
    private final Map<String, String> custom_params;
    @WireField(adapter = "com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigItem#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    private final List<CheckUpdateConfigItem> item_list;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", tag = 2)
    private final String product_id;
    @WireField(adapter = "com.heytap.nearx.cloudconfig.bean.SystemCondition#ADAPTER", tag = 3)
    private final SystemCondition system_condition;

    /* compiled from: CheckUpdateConfigRequest.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigRequest$Companion;", "", "()V", "ADAPTER", "Lcom/heytap/nearx/protobuff/wire/ProtoAdapter;", "Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigRequest;", "cloudconfig-proto"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Companion companion = new Companion(null);
        Companion = companion;
        ADAPTER = new CheckUpdateConfigRequest$Companion$ADAPTER$1(FieldEncoding.LENGTH_DELIMITED, companion.getClass());
    }

    public /* synthetic */ CheckUpdateConfigRequest(List list, String str, SystemCondition systemCondition, Map map, ByteString byteString, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : systemCondition, map, (i & 16) != 0 ? ByteString.EMPTY : byteString);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigRequest */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckUpdateConfigRequest copy$default(CheckUpdateConfigRequest checkUpdateConfigRequest, List list, String str, SystemCondition systemCondition, Map map, ByteString byteString, int i, Object obj) {
        if ((i & 1) != 0) {
            list = checkUpdateConfigRequest.item_list;
        }
        if ((i & 2) != 0) {
            str = checkUpdateConfigRequest.product_id;
        }
        if ((i & 4) != 0) {
            systemCondition = checkUpdateConfigRequest.system_condition;
        }
        if ((i & 8) != 0) {
            map = checkUpdateConfigRequest.custom_params;
        }
        if ((i & 16) != 0) {
            byteString = checkUpdateConfigRequest.unknownFields();
            Intrinsics.checkExpressionValueIsNotNull(byteString, "this.unknownFields()");
        }
        return checkUpdateConfigRequest.copy(list, str, systemCondition, map, byteString);
    }

    public final CheckUpdateConfigRequest copy(List<CheckUpdateConfigItem> list, String str, SystemCondition systemCondition, Map<String, String> map, ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(list, "item_list");
        Intrinsics.checkParameterIsNotNull(map, "custom_params");
        Intrinsics.checkParameterIsNotNull(byteString, "unknownFields");
        return new CheckUpdateConfigRequest(list, str, systemCondition, map, byteString);
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CheckUpdateConfigRequest)) {
            return false;
        }
        CheckUpdateConfigRequest checkUpdateConfigRequest = (CheckUpdateConfigRequest) obj;
        if (!Intrinsics.areEqual(unknownFields(), checkUpdateConfigRequest.unknownFields()) || !Intrinsics.areEqual(this.item_list, checkUpdateConfigRequest.item_list) || !Intrinsics.areEqual(this.product_id, checkUpdateConfigRequest.product_id) || !Intrinsics.areEqual(this.system_condition, checkUpdateConfigRequest.system_condition) || !Intrinsics.areEqual(this.custom_params, checkUpdateConfigRequest.custom_params)) {
            return false;
        }
        return true;
    }

    public final Map<String, String> getCustom_params() {
        return this.custom_params;
    }

    public final List<CheckUpdateConfigItem> getItem_list() {
        return this.item_list;
    }

    public final String getProduct_id() {
        return this.product_id;
    }

    public final SystemCondition getSystem_condition() {
        return this.system_condition;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int hashCode = this.item_list.hashCode() * 37;
        String str = this.product_id;
        int i3 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i4 = (hashCode + i) * 37;
        SystemCondition systemCondition = this.system_condition;
        if (systemCondition != null) {
            i3 = systemCondition.hashCode();
        }
        int hashCode2 = ((i4 + i3) * 37) + this.custom_params.hashCode();
        this.hashCode = hashCode2;
        return hashCode2;
    }

    @Override // com.heytap.nearx.protobuff.wire.Message, java.lang.Object
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.item_list.isEmpty()) {
            arrayList.add("item_list=" + this.item_list);
        }
        if (this.product_id != null) {
            qa3.a(new StringBuilder("product_id="), this.product_id, arrayList);
        }
        if (this.system_condition != null) {
            arrayList.add("system_condition=" + this.system_condition);
        }
        if (!this.custom_params.isEmpty()) {
            arrayList.add("custom_params=" + this.custom_params);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, ", ", "CheckUpdateConfigRequest{", "}", 0, null, null, 56, null);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CheckUpdateConfigRequest(List<CheckUpdateConfigItem> list, String str, SystemCondition systemCondition, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        Intrinsics.checkParameterIsNotNull(list, "item_list");
        Intrinsics.checkParameterIsNotNull(map, "custom_params");
        Intrinsics.checkParameterIsNotNull(byteString, "unknownFields");
        this.item_list = list;
        this.product_id = str;
        this.system_condition = systemCondition;
        this.custom_params = map;
    }
}
