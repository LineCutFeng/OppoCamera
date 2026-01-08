package com.heytap.nearx.cloudconfig.bean;

import com.heytap.nearx.protobuff.wire.FieldEncoding;
import com.heytap.nearx.protobuff.wire.ProtoAdapter;
import com.oplus.aiunit.vision.p7i;
import com.oplus.aiunit.vision.q7i;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import okio.ByteString;

/* compiled from: CheckUpdateConfigRequest.kt */
@Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\r\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R&\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e0\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"com/heytap/nearx/cloudconfig/bean/CheckUpdateConfigRequest$Companion$ADAPTER$1", "Lcom/heytap/nearx/protobuff/wire/ProtoAdapter;", "Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigRequest;", "value", "", "encodedSize", "Lcom/oplus/aiunit/vision/q7i;", "writer", "", "encode", "Lcom/oplus/aiunit/vision/p7i;", "reader", "decode", "redact", "", "", "custom_paramsAdapter", "Lcom/heytap/nearx/protobuff/wire/ProtoAdapter;", "cloudconfig-proto"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class CheckUpdateConfigRequest$Companion$ADAPTER$1 extends ProtoAdapter<CheckUpdateConfigRequest> {
    private final ProtoAdapter<Map<String, String>> custom_paramsAdapter;

    public CheckUpdateConfigRequest$Companion$ADAPTER$1(FieldEncoding fieldEncoding, Class cls) {
        super(fieldEncoding, cls);
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        ProtoAdapter<Map<String, String>> newMapAdapter = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        Intrinsics.checkExpressionValueIsNotNull(newMapAdapter, "ProtoAdapter.newMapAdapt…ING, ProtoAdapter.STRING)");
        this.custom_paramsAdapter = newMapAdapter;
    }

    @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
    public CheckUpdateConfigRequest decode(p7i p7i) {
        Intrinsics.checkParameterIsNotNull(p7i, "reader");
        ArrayList arrayList = new ArrayList();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        return new CheckUpdateConfigRequest(arrayList, (String) objectRef.element, (SystemCondition) objectRef2.element, linkedHashMap, WireUtilKt.forEachTag(p7i, new Function1<Integer, Object>(this, arrayList, p7i, objectRef, objectRef2, linkedHashMap) { // from class: com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigRequest$Companion$ADAPTER$1$decode$unknownFields$1
            final /* synthetic */ Map $custom_params;
            final /* synthetic */ List $item_list;
            final /* synthetic */ Ref.ObjectRef $product_id;
            final /* synthetic */ p7i $reader;
            final /* synthetic */ Ref.ObjectRef $system_condition;
            final /* synthetic */ CheckUpdateConfigRequest$Companion$ADAPTER$1 this$0;

            {
                this.this$0 = r1;
                this.$item_list = r2;
                this.$reader = r3;
                this.$product_id = r4;
                this.$system_condition = r5;
                this.$custom_params = r6;
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            /* JADX WARN: Type inference failed for: r1v7, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r1v11, types: [com.heytap.nearx.cloudconfig.bean.SystemCondition, T] */
            public final Object invoke(int i) {
                if (i == 1) {
                    List list = this.$item_list;
                    CheckUpdateConfigItem decode = CheckUpdateConfigItem.ADAPTER.decode(this.$reader);
                    Intrinsics.checkExpressionValueIsNotNull(decode, "CheckUpdateConfigItem.ADAPTER.decode(reader)");
                    return Boolean.valueOf(list.add(decode));
                } else if (i == 2) {
                    this.$product_id.element = ProtoAdapter.STRING.decode(this.$reader);
                    return Unit.INSTANCE;
                } else if (i == 3) {
                    this.$system_condition.element = SystemCondition.ADAPTER.decode(this.$reader);
                    return Unit.INSTANCE;
                } else if (i != 4) {
                    WireUtilKt.readUnknownField(this.$reader, i);
                    return Unit.INSTANCE;
                } else {
                    Map map = this.$custom_params;
                    Object decode2 = this.this$0.custom_paramsAdapter.decode(this.$reader);
                    Intrinsics.checkExpressionValueIsNotNull(decode2, "custom_paramsAdapter.decode(reader)");
                    map.putAll((Map) decode2);
                    return Unit.INSTANCE;
                }
            }
        }));
    }

    public void encode(q7i q7i, CheckUpdateConfigRequest checkUpdateConfigRequest) {
        Intrinsics.checkParameterIsNotNull(q7i, "writer");
        Intrinsics.checkParameterIsNotNull(checkUpdateConfigRequest, "value");
        CheckUpdateConfigItem.ADAPTER.asRepeated().encodeWithTag(q7i, 1, checkUpdateConfigRequest.getItem_list());
        ProtoAdapter.STRING.encodeWithTag(q7i, 2, checkUpdateConfigRequest.getProduct_id());
        SystemCondition.ADAPTER.encodeWithTag(q7i, 3, checkUpdateConfigRequest.getSystem_condition());
        this.custom_paramsAdapter.encodeWithTag(q7i, 4, checkUpdateConfigRequest.getCustom_params());
        q7i.c(checkUpdateConfigRequest.unknownFields());
    }

    public int encodedSize(CheckUpdateConfigRequest checkUpdateConfigRequest) {
        Intrinsics.checkParameterIsNotNull(checkUpdateConfigRequest, "value");
        int encodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(2, checkUpdateConfigRequest.getProduct_id()) + CheckUpdateConfigItem.ADAPTER.asRepeated().encodedSizeWithTag(1, checkUpdateConfigRequest.getItem_list());
        int encodedSizeWithTag2 = this.custom_paramsAdapter.encodedSizeWithTag(4, checkUpdateConfigRequest.getCustom_params());
        ByteString unknownFields = checkUpdateConfigRequest.unknownFields();
        Intrinsics.checkExpressionValueIsNotNull(unknownFields, "value.unknownFields()");
        return Okio_api_250Kt.sizes(unknownFields) + encodedSizeWithTag2 + SystemCondition.ADAPTER.encodedSizeWithTag(3, checkUpdateConfigRequest.getSystem_condition()) + encodedSizeWithTag;
    }

    public CheckUpdateConfigRequest redact(CheckUpdateConfigRequest checkUpdateConfigRequest) {
        Intrinsics.checkParameterIsNotNull(checkUpdateConfigRequest, "value");
        List redactElements = WireUtilKt.redactElements(checkUpdateConfigRequest.getItem_list(), CheckUpdateConfigItem.ADAPTER);
        SystemCondition system_condition = checkUpdateConfigRequest.getSystem_condition();
        return CheckUpdateConfigRequest.copy$default(checkUpdateConfigRequest, redactElements, null, system_condition != null ? SystemCondition.ADAPTER.redact(system_condition) : null, null, ByteString.EMPTY, 10, null);
    }
}
