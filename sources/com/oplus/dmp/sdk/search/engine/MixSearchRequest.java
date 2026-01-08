package com.oplus.dmp.sdk.search.engine;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.cx7;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.dmp.sdk.search.bean.DefaultRecallStrategy;
import com.oplus.dmp.sdk.search.bean.RecallStrategy;
import com.oplus.dmp.sdk.search.bean.SubstringMatchRecallStrategy;
import com.oplus.dmp.sdk.search.bean.VectorRecallStrategy;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class MixSearchRequest {
    @SerializedName("version")
    private int apiVersion;
    @SerializedName("index")
    public String index;
    @SerializedName("passthroughCount")
    private int passthroughCount;
    @SerializedName("originQuery")
    public String query;
    @SerializedName("searchStrategies")
    private final List<MixSearchParam> searchStrategies;
    @SerializedName("topK")
    private int topK;
    @SerializedName("type")
    private String type;
    @SerializedName("vectorQuery")
    public String vectorQuery;

    /* loaded from: classes5.dex */
    public final class MixSearchParam {
        @SerializedName(IndexProtocol.CONFIG_FIELDS)
        private final List<String> fields;
        @SerializedName("strategy")
        private final String strategy;
        public final /* synthetic */ MixSearchRequest this$0;

        public MixSearchParam(MixSearchRequest mixSearchRequest, String str, List<String> list) {
            Intrinsics.checkNotNullParameter(str, "strategy");
            Intrinsics.checkNotNullParameter(list, IndexProtocol.CONFIG_FIELDS);
            this.this$0 = mixSearchRequest;
            this.strategy = str;
            this.fields = list;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public MixSearchRequest(String str, String str2, String str3) {
        this();
        cx7.a(str, "index", str2, AIAskManager.KEY_QUERY, str3, "type");
        setIndex(str);
        setQuery(str2);
        this.type = str3;
    }

    public final void addStrategy(RecallStrategy recallStrategy) {
        List<String> list;
        Intrinsics.checkNotNullParameter(recallStrategy, "strategy");
        if (recallStrategy instanceof SubstringMatchRecallStrategy) {
            list = ((SubstringMatchRecallStrategy) recallStrategy).getParamEntity().getFieldNames();
        } else if (recallStrategy instanceof VectorRecallStrategy) {
            list = ((VectorRecallStrategy) recallStrategy).getParamEntity().getFieldNames();
        } else if (recallStrategy instanceof DefaultRecallStrategy) {
            list = CollectionsKt.emptyList();
        } else {
            throw new IllegalArgumentException("no such Strategy");
        }
        if (list != null) {
            List<MixSearchParam> list2 = this.searchStrategies;
            String simpleName = recallStrategy.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            list2.add(new MixSearchParam(this, simpleName, list));
        }
    }

    public final int getApiVersion() {
        return this.apiVersion;
    }

    public final String getIndex() {
        String str = this.index;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("index");
        return null;
    }

    public final int getPassthroughCount() {
        return this.passthroughCount;
    }

    public final String getQuery() {
        String str = this.query;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException(AIAskManager.KEY_QUERY);
        return null;
    }

    public final int getTopK() {
        return this.topK;
    }

    public final String getType() {
        return this.type;
    }

    public final String getVectorQuery() {
        String str = this.vectorQuery;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vectorQuery");
        return null;
    }

    public final void setApiVersion(int i) {
        this.apiVersion = i;
    }

    public final void setIndex(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.index = str;
    }

    public final void setPassthroughCount(int i) {
        this.passthroughCount = i;
    }

    public final void setQuery(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.query = str;
    }

    public final void setTopK(int i) {
        this.topK = i;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    public final void setVectorQuery(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vectorQuery = str;
    }

    public MixSearchRequest() {
        this.topK = 100;
        this.apiVersion = 5;
        this.searchStrategies = new ArrayList();
        this.type = "";
    }
}
