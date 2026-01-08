package com.oplus.tbluniformeditor.plugins.pool.meta.profile;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.vmi;
import com.oplus.tbluniformeditor.common.env.ContextHolder;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import com.oplus.tbluniformeditor.plugins.pool.meta.bean.PluginMeta;
import com.oplus.tbluniformeditor.plugins.pool.meta.loader.DefaultLoader;
import com.oplus.tbluniformeditor.plugins.pool.meta.loader.ILoader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.StringTokenizer;

/* loaded from: classes3.dex */
public class PluginConfig {
    private static final String DISCRETE_VALUE_SPLIT = ",";
    private static final String TAG = e93.a("plugins:pool", "PluginConfig");
    public static final String XML_ATTR_COPYRIGHT = "copyright";
    public static final String XML_ATTR_CREATOR = "creator";
    public static final String XML_ATTR_DEFAULT = "default";
    public static final String XML_ATTR_DESCRIPTION = "description";
    public static final String XML_ATTR_DISCRETE = "discrete";
    public static final String XML_ATTR_DISCRETE_ARRAY = "discrete_array";
    public static final String XML_ATTR_DYNAMIC = "dynamic";
    public static final String XML_ATTR_DYNAMIC_IDENTIFIER = "dynamic_identifier";
    public static final String XML_ATTR_EXTRAS = "extras";
    public static final String XML_ATTR_HDR_EDIT_SCHEME = "hdr_edit_scheme";
    public static final String XML_ATTR_HDR_SCHEME = "hdr_scheme";
    public static final String XML_ATTR_HDR_SUPPORT = "hdr_support";
    public static final String XML_ATTR_IDENTIFIER = "identifier";
    public static final String XML_ATTR_MAX = "max";
    public static final String XML_ATTR_MIN = "min";
    public static final String XML_ATTR_NAME = "name";
    public static final String XML_ATTR_TYPE = "type";
    public static final String XML_ATTR_VERSION = "version";
    public static final String XML_TAG_BOOLEAN = "boolean";
    public static final String XML_TAG_DOUBLE = "double";
    public static final String XML_TAG_FLOAT = "float";
    public static final String XML_TAG_INT = "int";
    public static final String XML_TAG_LONG = "long";
    public static final String XML_TAG_PARAMETER = "parameter";
    public static final String XML_TAG_STRING = "string";
    private final String mConfigFilePath;
    private final Object mLock = new Object();
    @GuardedBy("mLock")
    private final PluginMeta mMeta = new PluginMeta();
    private final ILoader mDefaultLoader = new DefaultLoader();
    @GuardedBy("mLock")
    private boolean mHasLoad = false;

    public PluginConfig(@NonNull String str) {
        this.mConfigFilePath = str;
    }

    private boolean checkMeta(@NonNull PluginMeta pluginMeta) {
        if (TextUtils.isEmpty(pluginMeta.getIdentifier())) {
            cj0.m(TAG, "meta identifier invalid", null);
            return false;
        } else if (TextUtils.isEmpty(pluginMeta.getName())) {
            cj0.m(TAG, "meta name invalid", null);
            return false;
        } else if (!pluginMeta.getDynamic() || !TextUtils.isEmpty(pluginMeta.getDynamicIdentifier())) {
            return true;
        } else {
            cj0.m(TAG, "meta dynamic info invalid", null);
            return false;
        }
    }

    private boolean checkParam(IPluginMetaDelegate.Parameter<?> parameter) {
        if (parameter == null) {
            cj0.m(TAG, "parameter null", null);
            return false;
        } else if (!TextUtils.isEmpty(parameter.getIdentifier())) {
            return true;
        } else {
            cj0.m(TAG, "parameter identifier invalid.", null);
            return false;
        }
    }

    private List<IPluginMetaDelegate.Parameter<?>> loadDynamicParameter(PluginMeta pluginMeta) {
        String identifier = pluginMeta.getIdentifier();
        String dynamicIdentifier = pluginMeta.getDynamicIdentifier();
        Context context = ContextHolder.INSTANCE.getContext();
        String str = vmi.f11330a;
        Objects.requireNonNull(identifier, "Class name is null!");
        Objects.requireNonNull(dynamicIdentifier, "Method name is null!");
        Object obj = null;
        try {
            Method declaredMethod = Class.forName(identifier).getDeclaredMethod(dynamicIdentifier, Context.class);
            declaredMethod.setAccessible(true);
            obj = declaredMethod.invoke(null, context);
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException e) {
            cj0.m(vmi.f11330a, "Call method failed.", e);
        }
        return (List) obj;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 7, insn: 0x00d3: MOVE  (r11 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]), block:B:44:0x00d3
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    @androidx.annotation.WorkerThread
    private boolean loadLocked(
/*
[219] Method generation error in method: com.oplus.tbluniformeditor.plugins.pool.meta.profile.PluginConfig.loadLocked(boolean):boolean, file: classes3.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r11v0 ??
    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:228)
    	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:195)
    	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:151)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:344)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
    
*/

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x005b, code lost:
        if (r13.equals(com.oplus.tbluniformeditor.plugins.pool.meta.profile.PluginConfig.XML_TAG_LONG) == false) goto L_0x0034;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean parseConfig(@androidx.annotation.NonNull java.io.InputStream r13, com.oplus.tbluniformeditor.plugins.pool.meta.bean.PluginMeta r14) {
        /*
            r12 = this;
            org.xmlpull.v1.XmlPullParser r0 = android.util.Xml.newPullParser()
            java.lang.String r1 = "utf-8"
            r0.setInput(r13, r1)
            r0.nextTag()
            int r13 = r0.getEventType()
            r1 = 0
            r2 = 0
            r4 = r1
            r3 = r2
        L_0x0014:
            r5 = 1
            if (r13 == r5) goto L_0x00d9
            java.lang.String r6 = r0.getName()
            java.lang.String r7 = "parameter"
            r8 = 3
            r9 = 2
            if (r9 != r13) goto L_0x00b8
            java.lang.String r13 = r6.trim()
            java.lang.String r13 = r13.toLowerCase()
            r13.getClass()
            int r10 = r13.hashCode()
            r11 = -1
            switch(r10) {
                case -1325958191: goto L_0x0074;
                case -891985903: goto L_0x0069;
                case 104431: goto L_0x005e;
                case 3327612: goto L_0x0055;
                case 64711720: goto L_0x004a;
                case 97526364: goto L_0x003f;
                case 1954460585: goto L_0x0036;
                default: goto L_0x0034;
            }
        L_0x0034:
            r8 = r11
            goto L_0x007e
        L_0x0036:
            boolean r13 = r13.equals(r7)
            if (r13 != 0) goto L_0x003d
            goto L_0x0034
        L_0x003d:
            r8 = 6
            goto L_0x007e
        L_0x003f:
            java.lang.String r7 = "float"
            boolean r13 = r13.equals(r7)
            if (r13 != 0) goto L_0x0048
            goto L_0x0034
        L_0x0048:
            r8 = 5
            goto L_0x007e
        L_0x004a:
            java.lang.String r7 = "boolean"
            boolean r13 = r13.equals(r7)
            if (r13 != 0) goto L_0x0053
            goto L_0x0034
        L_0x0053:
            r8 = 4
            goto L_0x007e
        L_0x0055:
            java.lang.String r7 = "long"
            boolean r13 = r13.equals(r7)
            if (r13 != 0) goto L_0x007e
            goto L_0x0034
        L_0x005e:
            java.lang.String r7 = "int"
            boolean r13 = r13.equals(r7)
            if (r13 != 0) goto L_0x0067
            goto L_0x0034
        L_0x0067:
            r8 = r9
            goto L_0x007e
        L_0x0069:
            java.lang.String r7 = "string"
            boolean r13 = r13.equals(r7)
            if (r13 != 0) goto L_0x0072
            goto L_0x0034
        L_0x0072:
            r8 = r5
            goto L_0x007e
        L_0x0074:
            java.lang.String r7 = "double"
            boolean r13 = r13.equals(r7)
            if (r13 != 0) goto L_0x007d
            goto L_0x0034
        L_0x007d:
            r8 = r1
        L_0x007e:
            switch(r8) {
                case 0: goto L_0x008a;
                case 1: goto L_0x008a;
                case 2: goto L_0x008a;
                case 3: goto L_0x008a;
                case 4: goto L_0x008a;
                case 5: goto L_0x008a;
                case 6: goto L_0x0082;
                default: goto L_0x0081;
            }
        L_0x0081:
            goto L_0x00d3
        L_0x0082:
            com.oplus.tbluniformeditor.plugins.pool.meta.bean.PluginMeta$Parameter r13 = new com.oplus.tbluniformeditor.plugins.pool.meta.bean.PluginMeta$Parameter
            r13.<init>()
            r3 = r13
            r4 = r5
            goto L_0x00d3
        L_0x008a:
            java.lang.String r13 = "name"
            java.lang.String r13 = r0.getAttributeValue(r2, r13)
            java.lang.String r5 = r0.nextText()
            boolean r7 = r12.validString(r13)
            if (r7 == 0) goto L_0x00d3
            boolean r7 = r12.validString(r5)
            if (r7 == 0) goto L_0x00d3
            if (r4 != 0) goto L_0x00aa
            java.lang.String r5 = r5.trim()
            r12.parseMetaBaseInfo(r6, r13, r5, r14)
            goto L_0x00d3
        L_0x00aa:
            boolean r7 = r14.getDynamic()
            if (r7 != 0) goto L_0x00d3
            java.lang.String r5 = r5.trim()
            r12.parseMetaParameter(r6, r13, r5, r3)
            goto L_0x00d3
        L_0x00b8:
            if (r8 != r13) goto L_0x00d3
            java.lang.String r13 = r6.trim()
            boolean r13 = r13.equalsIgnoreCase(r7)
            if (r13 == 0) goto L_0x00d3
            boolean r13 = r14.getDynamic()
            if (r13 != 0) goto L_0x00d3
            boolean r13 = r12.checkParam(r3)
            if (r13 == 0) goto L_0x00d3
            r14.addParameter(r3)
        L_0x00d3:
            int r13 = r0.next()
            goto L_0x0014
        L_0x00d9:
            boolean r12 = r12.postProcessMeta(r14)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.pool.meta.profile.PluginConfig.parseConfig(java.io.InputStream, com.oplus.tbluniformeditor.plugins.pool.meta.bean.PluginMeta):boolean");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: java.util.ArrayList<T> */
    /* JADX WARN: Multi-variable type inference failed */
    private <T> ArrayList<T> parseDiscreteValue(@NonNull String str, @NonNull String str2) {
        StringTokenizer stringTokenizer = new StringTokenizer(str2, ",");
        ArrayList<T> arrayList = (ArrayList<T>) new ArrayList();
        while (stringTokenizer.hasMoreTokens()) {
            arrayList.add(parseValue(str, stringTokenizer.nextToken().trim()));
        }
        return arrayList;
    }

    private void parseMetaBaseInfo(String str, String str2, String str3, PluginMeta pluginMeta) {
        str2.getClass();
        char c = 65535;
        switch (str2.hashCode()) {
            case -1724546052:
                if (str2.equals("description")) {
                    c = 0;
                    break;
                }
                break;
            case -1618432855:
                if (str2.equals(XML_ATTR_IDENTIFIER)) {
                    c = 1;
                    break;
                }
                break;
            case -1151511383:
                if (str2.equals(XML_ATTR_DYNAMIC_IDENTIFIER)) {
                    c = 2;
                    break;
                }
                break;
            case -701989106:
                if (str2.equals(XML_ATTR_HDR_SCHEME)) {
                    c = 3;
                    break;
                }
                break;
            case 3373707:
                if (str2.equals("name")) {
                    c = 4;
                    break;
                }
                break;
            case 236217222:
                if (str2.equals(XML_ATTR_HDR_SUPPORT)) {
                    c = 5;
                    break;
                }
                break;
            case 351608024:
                if (str2.equals("version")) {
                    c = 6;
                    break;
                }
                break;
            case 1028554796:
                if (str2.equals(XML_ATTR_CREATOR)) {
                    c = 7;
                    break;
                }
                break;
            case 1163982257:
                if (str2.equals(XML_ATTR_HDR_EDIT_SCHEME)) {
                    c = '\b';
                    break;
                }
                break;
            case 1522889671:
                if (str2.equals("copyright")) {
                    c = '\t';
                    break;
                }
                break;
            case 2124767295:
                if (str2.equals(XML_ATTR_DYNAMIC)) {
                    c = '\n';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                pluginMeta.setDescription(str3);
                return;
            case 1:
                pluginMeta.setIdentifier(str3);
                return;
            case 2:
                pluginMeta.setDynamicIdentifier(str3);
                return;
            case 3:
                pluginMeta.setHDRScheme(parseDiscreteValue(str, str3));
                return;
            case 4:
                pluginMeta.setName(str3);
                return;
            case 5:
                pluginMeta.setSupportHDR(Boolean.parseBoolean(str3));
                return;
            case 6:
                pluginMeta.setVersion(Long.parseLong(str3));
                return;
            case 7:
                pluginMeta.setCreator(str3);
                return;
            case '\b':
                pluginMeta.setHDREditSchemes(parseDiscreteValue(str, str3));
                return;
            case '\t':
                pluginMeta.setCopyright(str3);
                return;
            case '\n':
                pluginMeta.setDynamic(Boolean.parseBoolean(str3));
                return;
            default:
                return;
        }
    }

    private void parseMetaParameter(String str, String str2, String str3, PluginMeta.Parameter<?> parameter) {
        str2.getClass();
        char c = 65535;
        switch (str2.hashCode()) {
            case -1724546052:
                if (str2.equals("description")) {
                    c = 0;
                    break;
                }
                break;
            case -1618432855:
                if (str2.equals(XML_ATTR_IDENTIFIER)) {
                    c = 1;
                    break;
                }
                break;
            case -1289032093:
                if (str2.equals("extras")) {
                    c = 2;
                    break;
                }
                break;
            case -136737389:
                if (str2.equals(XML_ATTR_DISCRETE_ARRAY)) {
                    c = 3;
                    break;
                }
                break;
            case 107876:
                if (str2.equals(XML_ATTR_MAX)) {
                    c = 4;
                    break;
                }
                break;
            case 108114:
                if (str2.equals(XML_ATTR_MIN)) {
                    c = 5;
                    break;
                }
                break;
            case 3575610:
                if (str2.equals("type")) {
                    c = 6;
                    break;
                }
                break;
            case 273258233:
                if (str2.equals(XML_ATTR_DISCRETE)) {
                    c = 7;
                    break;
                }
                break;
            case 1544803905:
                if (str2.equals("default")) {
                    c = '\b';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                parameter.setDescription(str3);
                return;
            case 1:
                parameter.setIdentifier(str3);
                return;
            case 2:
                parameter.setExtras(str3);
                return;
            case 3:
                parameter.setDiscreteValues(parseDiscreteValue(str, str3));
                return;
            case 4:
                parameter.setMax(parseValue(str, str3));
                return;
            case 5:
                parameter.setMin(parseValue(str, str3));
                return;
            case 6:
                parameter.setType(str3);
                return;
            case 7:
                parameter.setDiscrete(Boolean.parseBoolean(str3));
                return;
            case '\b':
                parameter.setDefault(parseValue(str, str3));
                return;
            default:
                return;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.String */
    /* JADX WARN: Multi-variable type inference failed */
    private <T> T parseValue(@NonNull String str, @NonNull String str2) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1325958191:
                if (str.equals(XML_TAG_DOUBLE)) {
                    c = 0;
                    break;
                }
                break;
            case -891985903:
                if (str.equals("string")) {
                    c = 1;
                    break;
                }
                break;
            case 104431:
                if (str.equals("int")) {
                    c = 2;
                    break;
                }
                break;
            case 3327612:
                if (str.equals(XML_TAG_LONG)) {
                    c = 3;
                    break;
                }
                break;
            case 64711720:
                if (str.equals("boolean")) {
                    c = 4;
                    break;
                }
                break;
            case 97526364:
                if (str.equals("float")) {
                    c = 5;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return (T) Double.valueOf(Double.parseDouble(str2));
            case 1:
                return str2;
            case 2:
                return (T) Integer.valueOf(Integer.parseInt(str2));
            case 3:
                return (T) Long.valueOf(Long.parseLong(str2));
            case 4:
                return (T) Boolean.valueOf(Boolean.parseBoolean(str2));
            case 5:
                return (T) Float.valueOf(Float.parseFloat(str2));
            default:
                return null;
        }
    }

    private boolean postProcessMeta(PluginMeta pluginMeta) {
        if (!checkMeta(pluginMeta)) {
            cj0.m(TAG, "meta check failed!!", null);
            return false;
        } else if (!pluginMeta.getDynamic()) {
            return true;
        } else {
            List<IPluginMetaDelegate.Parameter<?>> loadDynamicParameter = loadDynamicParameter(pluginMeta);
            if (loadDynamicParameter == null || loadDynamicParameter.isEmpty()) {
                String str = TAG;
                cj0.m(str, "dynamic parameter get failed for plugin: " + pluginMeta.getName(), null);
                return false;
            }
            for (IPluginMetaDelegate.Parameter<?> parameter : loadDynamicParameter) {
                if (checkParam(parameter)) {
                    pluginMeta.addParameter(parameter);
                }
            }
            return true;
        }
    }

    private boolean validString(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str.trim())) {
            return false;
        }
        return true;
    }

    @NonNull
    public PluginMeta getMeta() {
        PluginMeta pluginMeta;
        synchronized (this.mLock) {
            pluginMeta = this.mMeta;
        }
        return pluginMeta;
    }

    @WorkerThread
    public boolean load() {
        return loadLocked(false);
    }

    @WorkerThread
    public boolean load(boolean z) {
        return loadLocked(z);
    }
}
