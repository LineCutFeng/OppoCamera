package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.irl;
import com.oplus.aiunit.vision.q15;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FetchDocResponse.kt */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001:\u0002\"#B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0015\u001a\u00020\u00168FX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u0017¨\u0006$"}, d2 = {"Lcom/oplus/sharealbum/bean/FetchDocResponse;", "", "code", "", "errmsg", "", "data", "Lcom/oplus/sharealbum/bean/FetchDocResponse$DataBean;", "(ILjava/lang/String;Lcom/oplus/sharealbum/bean/FetchDocResponse$DataBean;)V", "getCode", "()I", "setCode", "(I)V", "getData", "()Lcom/oplus/sharealbum/bean/FetchDocResponse$DataBean;", "setData", "(Lcom/oplus/sharealbum/bean/FetchDocResponse$DataBean;)V", "getErrmsg", "()Ljava/lang/String;", "setErrmsg", "(Ljava/lang/String;)V", "isSuccess", "", "()Z", "isSuccess$delegate", "Lkotlin/Lazy;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "ChildrenBean", "DataBean", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class FetchDocResponse {
    @SerializedName("code")
    private int code;
    @SerializedName("data")
    private DataBean data;
    @SerializedName("errmsg")
    private String errmsg;
    private final Lazy isSuccess$delegate;

    /* compiled from: FetchDocResponse.kt */
    @Keep
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/oplus/sharealbum/bean/FetchDocResponse$ChildrenBean;", "", "content", "", MapBundleKey.MapObjKey.OBJ_URL, "(Ljava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "getUrl", "setUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class ChildrenBean {
        private String content;
        private String url;

        public ChildrenBean() {
            this(null, null, 3, null);
        }

        public static /* synthetic */ ChildrenBean copy$default(ChildrenBean childrenBean, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = childrenBean.content;
            }
            if ((i & 2) != 0) {
                str2 = childrenBean.url;
            }
            return childrenBean.copy(str, str2);
        }

        public final String component1() {
            return this.content;
        }

        public final String component2() {
            return this.url;
        }

        public final ChildrenBean copy(String str, String str2) {
            return new ChildrenBean(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ChildrenBean)) {
                return false;
            }
            ChildrenBean childrenBean = (ChildrenBean) obj;
            if (Intrinsics.areEqual(this.content, childrenBean.content) && Intrinsics.areEqual(this.url, childrenBean.url)) {
                return true;
            }
            return false;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int i;
            String str = this.content;
            int i2 = 0;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            int i3 = i * 31;
            String str2 = this.url;
            if (str2 != null) {
                i2 = str2.hashCode();
            }
            return i3 + i2;
        }

        public final void setContent(String str) {
            this.content = str;
        }

        public final void setUrl(String str) {
            this.url = str;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ChildrenBean(content=");
            sb.append(this.content);
            sb.append(", url=");
            return q15.a(sb, this.url, ')');
        }

        public ChildrenBean(String str, String str2) {
            this.content = str;
            this.url = str2;
        }

        public /* synthetic */ ChildrenBean(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
        }
    }

    /* compiled from: FetchDocResponse.kt */
    @Keep
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/oplus/sharealbum/bean/FetchDocResponse$DataBean;", "", "content", "", MapBundleKey.MapObjKey.OBJ_URL, "children", "", "Lcom/oplus/sharealbum/bean/FetchDocResponse$ChildrenBean;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getChildren", "()Ljava/util/List;", "setChildren", "(Ljava/util/List;)V", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "getUrl", "setUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class DataBean {
        private List<ChildrenBean> children;
        private String content;
        private String url;

        public DataBean() {
            this(null, null, null, 7, null);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.sharealbum.bean.FetchDocResponse$DataBean */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DataBean copy$default(DataBean dataBean, String str, String str2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dataBean.content;
            }
            if ((i & 2) != 0) {
                str2 = dataBean.url;
            }
            if ((i & 4) != 0) {
                list = dataBean.children;
            }
            return dataBean.copy(str, str2, list);
        }

        public final String component1() {
            return this.content;
        }

        public final String component2() {
            return this.url;
        }

        public final List<ChildrenBean> component3() {
            return this.children;
        }

        public final DataBean copy(String str, String str2, List<ChildrenBean> list) {
            return new DataBean(str, str2, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DataBean)) {
                return false;
            }
            DataBean dataBean = (DataBean) obj;
            if (Intrinsics.areEqual(this.content, dataBean.content) && Intrinsics.areEqual(this.url, dataBean.url) && Intrinsics.areEqual(this.children, dataBean.children)) {
                return true;
            }
            return false;
        }

        public final List<ChildrenBean> getChildren() {
            return this.children;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int i;
            int i2;
            String str = this.content;
            int i3 = 0;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            int i4 = i * 31;
            String str2 = this.url;
            if (str2 == null) {
                i2 = 0;
            } else {
                i2 = str2.hashCode();
            }
            int i5 = (i4 + i2) * 31;
            List<ChildrenBean> list = this.children;
            if (list != null) {
                i3 = list.hashCode();
            }
            return i5 + i3;
        }

        public final void setChildren(List<ChildrenBean> list) {
            this.children = list;
        }

        public final void setContent(String str) {
            this.content = str;
        }

        public final void setUrl(String str) {
            this.url = str;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("DataBean(content=");
            sb.append(this.content);
            sb.append(", url=");
            sb.append(this.url);
            sb.append(", children=");
            return irl.a(sb, this.children, ')');
        }

        public DataBean(String str, String str2, List<ChildrenBean> list) {
            this.content = str;
            this.url = str2;
            this.children = list;
        }

        public /* synthetic */ DataBean(String str, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : list);
        }
    }

    /* compiled from: FetchDocResponse.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ FetchDocResponse this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(FetchDocResponse fetchDocResponse) {
            super(0);
            this.this$0 = fetchDocResponse;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.getCode() == 200);
        }
    }

    public FetchDocResponse() {
        this(0, null, null, 7, null);
    }

    public static /* synthetic */ FetchDocResponse copy$default(FetchDocResponse fetchDocResponse, int i, String str, DataBean dataBean, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = fetchDocResponse.code;
        }
        if ((i2 & 2) != 0) {
            str = fetchDocResponse.errmsg;
        }
        if ((i2 & 4) != 0) {
            dataBean = fetchDocResponse.data;
        }
        return fetchDocResponse.copy(i, str, dataBean);
    }

    public final int component1() {
        return this.code;
    }

    public final String component2() {
        return this.errmsg;
    }

    public final DataBean component3() {
        return this.data;
    }

    public final FetchDocResponse copy(int i, String str, DataBean dataBean) {
        return new FetchDocResponse(i, str, dataBean);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FetchDocResponse)) {
            return false;
        }
        FetchDocResponse fetchDocResponse = (FetchDocResponse) obj;
        if (this.code == fetchDocResponse.code && Intrinsics.areEqual(this.errmsg, fetchDocResponse.errmsg) && Intrinsics.areEqual(this.data, fetchDocResponse.data)) {
            return true;
        }
        return false;
    }

    public final int getCode() {
        return this.code;
    }

    public final DataBean getData() {
        return this.data;
    }

    public final String getErrmsg() {
        return this.errmsg;
    }

    public int hashCode() {
        int i;
        int hashCode = Integer.hashCode(this.code) * 31;
        String str = this.errmsg;
        int i2 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = (hashCode + i) * 31;
        DataBean dataBean = this.data;
        if (dataBean != null) {
            i2 = dataBean.hashCode();
        }
        return i3 + i2;
    }

    public final boolean isSuccess() {
        return ((Boolean) this.isSuccess$delegate.getValue()).booleanValue();
    }

    public final void setCode(int i) {
        this.code = i;
    }

    public final void setData(DataBean dataBean) {
        this.data = dataBean;
    }

    public final void setErrmsg(String str) {
        this.errmsg = str;
    }

    public String toString() {
        return "FetchDocResponse(code=" + this.code + ", errmsg=" + this.errmsg + ", data=" + this.data + ')';
    }

    public FetchDocResponse(int i, String str, DataBean dataBean) {
        this.code = i;
        this.errmsg = str;
        this.data = dataBean;
        this.isSuccess$delegate = LazyKt.lazy(new a(this));
    }

    public /* synthetic */ FetchDocResponse(int i, String str, DataBean dataBean, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1 : i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : dataBean);
    }
}
