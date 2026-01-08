package com.oplus.gallery.business_lib.http.cloudparameter.base;

import com.google.gson.annotations.SerializedName;
import com.meicam.sdk.NvsFxDescription;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: GroupResponseBean.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0004\u0013\u0014\u0015\u0016B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bJ\u001e\u0010\u000f\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bJ \u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bR*\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00068\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/oplus/gallery/business_lib/http/cloudparameter/base/GroupResponseBean;", "", "()V", "groups", "Ljava/util/ArrayList;", "Lcom/oplus/gallery/business_lib/http/cloudparameter/base/GroupResponseBean$Group;", "Lkotlin/collections/ArrayList;", "getGroups", "()Ljava/util/ArrayList;", "getGroup", "groupName", "", "getModule", "Lcom/oplus/gallery/business_lib/http/cloudparameter/base/GroupResponseBean$Module;", "moduleName", "getValue", "variableName", "getVariable", "Lcom/oplus/gallery/business_lib/http/cloudparameter/base/GroupResponseBean$Variable;", "Companion", "Group", "Module", "Variable", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class GroupResponseBean {
    public static final String ARRAY_SPLIT = ",";
    public static final String BOOLEAN = "boolean";
    public static final String CONNECT = "_";
    public static final Companion Companion = new Companion(null);
    public static final String FALSE = "0";
    public static final String FLOAT = "float";
    public static final String INT = "int";
    public static final String SP_KEY_PRE = "pre_";
    public static final int STATE_FORBIDDEN = 0;
    public static final int STATE_PUBLISH = 1;
    public static final String STRING = "string";
    public static final String TRUE = "1";
    private static final int VARIABLE_TYPE_ANY = 4;
    private static final int VARIABLE_TYPE_NUMBER = 3;
    private static final int VARIABLE_TYPE_NUMBER_RANGE = 1;
    private static final int VARIABLE_TYPE_STRING = 2;
    private static final int VARIABLE_TYPE_SWITCHER = 0;
    @SerializedName("groups")
    private final ArrayList<Group> groups;

    /* compiled from: GroupResponseBean.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fXT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fXT¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fXT¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fXT¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fXT¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\fXT¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/oplus/gallery/business_lib/http/cloudparameter/base/GroupResponseBean$Companion;", "", "()V", "ARRAY_SPLIT", "", "BOOLEAN", "CONNECT", "FALSE", NvsFxDescription.ParamInfoObject.PARAM_TYPE_FLOAT, NvsFxDescription.ParamInfoObject.PARAM_TYPE_INT, "SP_KEY_PRE", "STATE_FORBIDDEN", "", "STATE_PUBLISH", NvsFxDescription.ParamInfoObject.PARAM_TYPE_STRING, "TRUE", "VARIABLE_TYPE_ANY", "VARIABLE_TYPE_NUMBER", "VARIABLE_TYPE_NUMBER_RANGE", "VARIABLE_TYPE_STRING", "VARIABLE_TYPE_SWITCHER", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: GroupResponseBean.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR2\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\f8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/gallery/business_lib/http/cloudparameter/base/GroupResponseBean$Group;", "", "()V", "groupName", "", "getGroupName", "()Ljava/lang/String;", "setGroupName", "(Ljava/lang/String;)V", "modules", "Ljava/util/ArrayList;", "Lcom/oplus/gallery/business_lib/http/cloudparameter/base/GroupResponseBean$Module;", "Lkotlin/collections/ArrayList;", "getModules", "()Ljava/util/ArrayList;", "setModules", "(Ljava/util/ArrayList;)V", "status", "", "getStatus", "()I", "setStatus", "(I)V", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class Group {
        @SerializedName("groupName")
        private String groupName = "";
        @SerializedName("modules")
        private ArrayList<Module> modules;
        @SerializedName("status")
        private int status;

        public final String getGroupName() {
            return this.groupName;
        }

        public final ArrayList<Module> getModules() {
            return this.modules;
        }

        public final int getStatus() {
            return this.status;
        }

        public final void setGroupName(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.groupName = str;
        }

        public final void setModules(ArrayList<Module> arrayList) {
            this.modules = arrayList;
        }

        public final void setStatus(int i) {
            this.status = i;
        }
    }

    /* compiled from: GroupResponseBean.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR2\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u00128\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/gallery/business_lib/http/cloudparameter/base/GroupResponseBean$Module;", "", "()V", "moduleName", "", "getModuleName", "()Ljava/lang/String;", "setModuleName", "(Ljava/lang/String;)V", "status", "", "getStatus", "()I", "setStatus", "(I)V", "vars", "Ljava/util/ArrayList;", "Lcom/oplus/gallery/business_lib/http/cloudparameter/base/GroupResponseBean$Variable;", "Lkotlin/collections/ArrayList;", "getVars", "()Ljava/util/ArrayList;", "setVars", "(Ljava/util/ArrayList;)V", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class Module {
        @SerializedName("moduleName")
        private String moduleName = "";
        @SerializedName("status")
        private int status;
        @SerializedName("vars")
        private ArrayList<Variable> vars;

        public final String getModuleName() {
            return this.moduleName;
        }

        public final int getStatus() {
            return this.status;
        }

        public final ArrayList<Variable> getVars() {
            return this.vars;
        }

        public final void setModuleName(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.moduleName = str;
        }

        public final void setStatus(int i) {
            this.status = i;
        }

        public final void setVars(ArrayList<Variable> arrayList) {
            this.vars = arrayList;
        }
    }

    /* compiled from: GroupResponseBean.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u001e\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/oplus/gallery/business_lib/http/cloudparameter/base/GroupResponseBean$Variable;", "", "()V", "desc", "", "getDesc", "()Ljava/lang/String;", "setDesc", "(Ljava/lang/String;)V", "id", "", "getId", "()J", "setId", "(J)V", "status", "", "getStatus", "()I", "setStatus", "(I)V", "type", "getType", "setType", "value", "getValue", "setValue", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class Variable {
        @SerializedName("id")
        private long id;
        @SerializedName("status")
        private int status;
        @SerializedName("desc")
        private String desc = "";
        @SerializedName("type")
        private int type = 2;
        @SerializedName("value")
        private String value = "";

        public final String getDesc() {
            return this.desc;
        }

        public final long getId() {
            return this.id;
        }

        public final int getStatus() {
            return this.status;
        }

        public final int getType() {
            return this.type;
        }

        public final String getValue() {
            return this.value;
        }

        public final void setDesc(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.desc = str;
        }

        public final void setId(long j) {
            this.id = j;
        }

        public final void setStatus(int i) {
            this.status = i;
        }

        public final void setType(int i) {
            this.type = i;
        }

        public final void setValue(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.value = str;
        }
    }

    public final Group getGroup(String str) {
        Intrinsics.checkNotNullParameter(str, "groupName");
        ArrayList<Group> arrayList = this.groups;
        if (arrayList == null) {
            return null;
        }
        Iterator<Group> it = arrayList.iterator();
        while (it.hasNext()) {
            Group next = it.next();
            if (Intrinsics.areEqual(next.getGroupName(), str)) {
                return next;
            }
        }
        return null;
    }

    public final ArrayList<Group> getGroups() {
        return this.groups;
    }

    public final Module getModule(String str, String str2) {
        ArrayList<Module> modules;
        Intrinsics.checkNotNullParameter(str, "groupName");
        Intrinsics.checkNotNullParameter(str2, "moduleName");
        Group group = getGroup(str);
        if (!(group == null || (modules = group.getModules()) == null)) {
            Iterator<Module> it = modules.iterator();
            while (it.hasNext()) {
                Module next = it.next();
                if (Intrinsics.areEqual(next.getModuleName(), str2)) {
                    return next;
                }
            }
        }
        return null;
    }

    public final Object getValue(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "groupName");
        Intrinsics.checkNotNullParameter(str2, "moduleName");
        Intrinsics.checkNotNullParameter(str3, "variableName");
        Variable variable = getVariable(str, str2, str3);
        if (variable == null) {
            return "";
        }
        int type = variable.getType();
        if (type == 0) {
            return Integer.valueOf(Integer.parseInt(variable.getValue()));
        }
        if (type == 1) {
            List list = StringsKt__StringsKt.split$default(variable.getValue(), new String[]{"-"}, false, 0, 6, (Object) null);
            return new float[]{Float.parseFloat((String) list.get(0)), Float.parseFloat((String) list.get(1))};
        } else if (type != 3) {
            return variable.getValue();
        } else {
            return Float.valueOf(Float.parseFloat(variable.getValue()));
        }
    }

    public final Variable getVariable(String str, String str2, String str3) {
        ArrayList<Variable> vars;
        Intrinsics.checkNotNullParameter(str, "groupName");
        Intrinsics.checkNotNullParameter(str2, "moduleName");
        Intrinsics.checkNotNullParameter(str3, "variableName");
        Module module = getModule(str, str2);
        if (!(module == null || (vars = module.getVars()) == null)) {
            Iterator<Variable> it = vars.iterator();
            while (it.hasNext()) {
                Variable next = it.next();
                if (Intrinsics.areEqual(next.getDesc(), str3)) {
                    return next;
                }
            }
        }
        return null;
    }
}
