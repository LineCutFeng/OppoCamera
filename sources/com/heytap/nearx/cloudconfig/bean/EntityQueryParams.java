package com.heytap.nearx.cloudconfig.bean;

import com.oplus.dmp.sdk.index.IndexProtocol;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EntityQueryParams.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\u0010\fJ\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003J\u0016\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u0015\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0015\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003Jq\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0006\u0010\t\u001a\u00020\u000bJ\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0016\u0010(\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0001J\t\u0010)\u001a\u00020*HÖ\u0001J\u0006\u0010+\u001a\u00020\u000bJ\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0001X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016¨\u0006-"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/EntityQueryParams;", "", "configCode", "", "queryMap", "", "queryLike", IndexProtocol.CONFIG_DFT_VAL, "extInfo", "entityType", "", "Ljava/lang/reflect/Type;", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Object;Ljava/util/Map;Ljava/util/List;)V", "getConfigCode", "()Ljava/lang/String;", "getDefaultValue", "()Ljava/lang/Object;", "setDefaultValue", "(Ljava/lang/Object;)V", "getEntityType", "()Ljava/util/List;", "getExtInfo", "()Ljava/util/Map;", "getQueryLike", "getQueryMap", "appendLikeParam", "", "key", "value", "appendParam", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "extParam", "hashCode", "", "resultType", "toString", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class EntityQueryParams {
    private final String configCode;
    private Object defaultValue;
    private final List<Type> entityType;
    private final Map<String, Object> extInfo;
    private final Map<String, String> queryLike;
    private final Map<String, String> queryMap;

    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: java.util.List<? extends java.lang.reflect.Type> */
    /* JADX WARN: Multi-variable type inference failed */
    public EntityQueryParams(String str, Map<String, String> map, Map<String, String> map2, Object obj, Map<String, Object> map3, List<? extends Type> list) {
        Intrinsics.checkParameterIsNotNull(str, "configCode");
        Intrinsics.checkParameterIsNotNull(map, "queryMap");
        Intrinsics.checkParameterIsNotNull(map2, "queryLike");
        Intrinsics.checkParameterIsNotNull(map3, "extInfo");
        Intrinsics.checkParameterIsNotNull(list, "entityType");
        this.configCode = str;
        this.queryMap = map;
        this.queryLike = map2;
        this.defaultValue = obj;
        this.extInfo = map3;
        this.entityType = list;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.heytap.nearx.cloudconfig.bean.EntityQueryParams */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EntityQueryParams copy$default(EntityQueryParams entityQueryParams, String str, Map map, Map map2, Object obj, Map map3, List list, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = entityQueryParams.configCode;
        }
        if ((i & 2) != 0) {
            map = entityQueryParams.queryMap;
        }
        if ((i & 4) != 0) {
            map2 = entityQueryParams.queryLike;
        }
        if ((i & 8) != 0) {
            obj = entityQueryParams.defaultValue;
        }
        if ((i & 16) != 0) {
            map3 = entityQueryParams.extInfo;
        }
        if ((i & 32) != 0) {
            list = entityQueryParams.entityType;
        }
        return entityQueryParams.copy(str, map, map2, obj, map3, list);
    }

    public final void appendLikeParam(String str, String str2) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        Intrinsics.checkParameterIsNotNull(str2, "value");
        this.queryLike.put(str, str2);
    }

    public final void appendParam(String str, String str2) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        Intrinsics.checkParameterIsNotNull(str2, "value");
        this.queryMap.put(str, str2);
    }

    public final String component1() {
        return this.configCode;
    }

    public final Map<String, String> component2() {
        return this.queryMap;
    }

    public final Map<String, String> component3() {
        return this.queryLike;
    }

    public final Object component4() {
        return this.defaultValue;
    }

    public final Map<String, Object> component5() {
        return this.extInfo;
    }

    public final List<Type> component6() {
        return this.entityType;
    }

    public final EntityQueryParams copy(String str, Map<String, String> map, Map<String, String> map2, Object obj, Map<String, Object> map3, List<? extends Type> list) {
        Intrinsics.checkParameterIsNotNull(str, "configCode");
        Intrinsics.checkParameterIsNotNull(map, "queryMap");
        Intrinsics.checkParameterIsNotNull(map2, "queryLike");
        Intrinsics.checkParameterIsNotNull(map3, "extInfo");
        Intrinsics.checkParameterIsNotNull(list, "entityType");
        return new EntityQueryParams(str, map, map2, obj, map3, list);
    }

    public final Type entityType() {
        return (Type) CollectionsKt.last((List<? extends Object>) this.entityType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntityQueryParams)) {
            return false;
        }
        EntityQueryParams entityQueryParams = (EntityQueryParams) obj;
        if (!Intrinsics.areEqual(this.configCode, entityQueryParams.configCode) || !Intrinsics.areEqual(this.queryMap, entityQueryParams.queryMap) || !Intrinsics.areEqual(this.queryLike, entityQueryParams.queryLike) || !Intrinsics.areEqual(this.defaultValue, entityQueryParams.defaultValue) || !Intrinsics.areEqual(this.extInfo, entityQueryParams.extInfo) || !Intrinsics.areEqual(this.entityType, entityQueryParams.entityType)) {
            return false;
        }
        return true;
    }

    public final void extParam(String str, Object obj) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        Intrinsics.checkParameterIsNotNull(obj, "value");
        this.extInfo.put(str, obj);
    }

    public final String getConfigCode() {
        return this.configCode;
    }

    public final Object getDefaultValue() {
        return this.defaultValue;
    }

    public final List<Type> getEntityType() {
        return this.entityType;
    }

    public final Map<String, Object> getExtInfo() {
        return this.extInfo;
    }

    public final Map<String, String> getQueryLike() {
        return this.queryLike;
    }

    public final Map<String, String> getQueryMap() {
        return this.queryMap;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str = this.configCode;
        int i6 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i7 = i * 31;
        Map<String, String> map = this.queryMap;
        if (map != null) {
            i2 = map.hashCode();
        } else {
            i2 = 0;
        }
        int i8 = (i7 + i2) * 31;
        Map<String, String> map2 = this.queryLike;
        if (map2 != null) {
            i3 = map2.hashCode();
        } else {
            i3 = 0;
        }
        int i9 = (i8 + i3) * 31;
        Object obj = this.defaultValue;
        if (obj != null) {
            i4 = obj.hashCode();
        } else {
            i4 = 0;
        }
        int i10 = (i9 + i4) * 31;
        Map<String, Object> map3 = this.extInfo;
        if (map3 != null) {
            i5 = map3.hashCode();
        } else {
            i5 = 0;
        }
        int i11 = (i10 + i5) * 31;
        List<Type> list = this.entityType;
        if (list != null) {
            i6 = list.hashCode();
        }
        return i11 + i6;
    }

    public final Type resultType() {
        return this.entityType.get(1);
    }

    public final void setDefaultValue(Object obj) {
        this.defaultValue = obj;
    }

    public String toString() {
        return "EntityQueryParams(configCode=" + this.configCode + ", queryMap=" + this.queryMap + ", queryLike=" + this.queryLike + ", defaultValue=" + this.defaultValue + ", extInfo=" + this.extInfo + ", entityType=" + this.entityType + ")";
    }

    public /* synthetic */ EntityQueryParams(String str, Map map, Map map2, Object obj, Map map3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? new ConcurrentHashMap() : map, (i & 4) != 0 ? new ConcurrentHashMap() : map2, (i & 8) != 0 ? null : obj, (i & 16) != 0 ? new ConcurrentHashMap() : map3, (i & 32) != 0 ? CollectionsKt.emptyList() : list);
    }
}
