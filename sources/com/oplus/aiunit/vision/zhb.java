package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.aiunit.vision.j45;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LabelDictionary.java */
/* loaded from: classes8.dex */
public final class zhb {

    /* renamed from: a  reason: collision with root package name */
    public static final ArrayList f13002a = new ArrayList();
    public static final HashMap b = new HashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final ConcurrentHashMap e = new ConcurrentHashMap();
    public static final ConcurrentHashMap f = new ConcurrentHashMap();
    public static boolean g = false;
    public static boolean h = false;
    public static int i = -1;
    public static final int j = -1;
    public static int k = -1;
    public static final t87 l = new t87();
    public static boolean m = false;

    /* compiled from: LabelDictionary.java */
    /* loaded from: classes8.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f13003a = -1;
        public int b = -1;
        public String c = null;
    }

    public static void a(int i2, String str, String str2, boolean z, boolean z2, boolean z3) {
        HashMap hashMap;
        ConcurrentHashMap concurrentHashMap;
        HashMap<Integer, List<String>> hashMap2;
        if (!z3) {
            l.getClass();
            Intrinsics.checkNotNullParameter(str, "label");
            if (z2) {
                hashMap2 = t87.c;
            } else {
                hashMap2 = t87.b;
            }
            List<String> list = hashMap2.get(Integer.valueOf(i2));
            if (list == null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                hashMap2.put(Integer.valueOf(i2), arrayList);
            } else if (z) {
                list.remove(str);
                list.add(0, str);
            } else if (!list.contains(str)) {
                list.add(str);
            }
        } else {
            if (z2) {
                hashMap = d;
            } else {
                hashMap = c;
            }
            List list2 = (List) hashMap.get(Integer.valueOf(i2));
            if (list2 == null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(str);
                hashMap.put(Integer.valueOf(i2), arrayList2);
            } else if (z) {
                list2.remove(str);
                list2.add(0, str);
            } else if (!list2.contains(str)) {
                list2.add(str);
            }
            if (z) {
                if (z2) {
                    concurrentHashMap = f;
                } else {
                    concurrentHashMap = e;
                }
                concurrentHashMap.put(Integer.valueOf(i2), str2);
            }
        }
    }

    public static void b(ArrayList arrayList) {
        ArrayList arrayList2 = f13002a;
        arrayList2.clear();
        if (arrayList == null) {
            kg8.e("LabelDictionary", "addRejectLabels, rejectLabels is null!", null);
            return;
        }
        qi8.d("LabelDictionary.addRejectLabels");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a aVar = new a();
            aVar.c = (String) it.next();
            arrayList2.add(aVar);
        }
        qi8.g();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 9, insn: 0x007a: MOVE  (r6 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:31:0x007a
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    public static java.lang.Object c(
/*
[137] Method generation error in method: com.oplus.aiunit.vision.zhb.c(java.util.HashMap):java.lang.Object, file: classes8.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r13v0 ??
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

    public static int d(String str) {
        ConcurrentHashMap concurrentHashMap;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (h) {
            concurrentHashMap = f;
        } else {
            concurrentHashMap = e;
        }
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            if (str.equalsIgnoreCase((String) entry.getValue())) {
                return ((Integer) entry.getKey()).intValue();
            }
        }
        return -1;
    }

    public static String e(int i2) {
        List list = (List) b.get(Integer.valueOf(i2));
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (String) list.get(0);
    }

    public static int f() {
        ConcurrentHashMap concurrentHashMap;
        int i2 = k;
        if (i2 != -1) {
            return i2;
        }
        if (h) {
            concurrentHashMap = f;
        } else {
            concurrentHashMap = e;
        }
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            if ("截图".equalsIgnoreCase((String) entry.getValue())) {
                int intValue = ((Integer) entry.getKey()).intValue();
                k = intValue;
                return intValue;
            }
        }
        return -1;
    }

    public static int g() {
        ConcurrentHashMap concurrentHashMap;
        if (h) {
            concurrentHashMap = f;
        } else {
            concurrentHashMap = e;
        }
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            if ("幻灯片".equalsIgnoreCase((String) entry.getValue())) {
                return ((Integer) entry.getKey()).intValue();
            }
        }
        return -1;
    }

    public static boolean h() {
        l.getClass();
        d3c.a(new StringBuilder("isDictionaryUnLoaded, curLoadStatus = "), t87.d, "EnglishLabelDictionary", null);
        if (t87.d == 0) {
            return true;
        }
        return false;
    }

    public static boolean i(int i2, String str, boolean z) {
        int i3;
        Iterator it = f13002a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (z) {
                i3 = aVar.f13003a;
            } else {
                i3 = aVar.b;
            }
            if (i3 == i2) {
                return true;
            }
            String str2 = aVar.c;
            if (!TextUtils.isEmpty(str2) && str2.equalsIgnoreCase(str)) {
                if (z) {
                    aVar.f13003a = i2;
                } else {
                    aVar.b = i2;
                }
                return true;
            }
        }
        return false;
    }

    public static void j(boolean z) {
        if (z != h) {
            k = -1;
        }
        h = z;
        nl.f("pickDictionary, isUseCloudDictionary is ", z, "LabelDictionary", null);
        HashMap hashMap = b;
        hashMap.clear();
        if (z) {
            hashMap.putAll((Map) c(d));
        } else {
            hashMap.putAll((Map) c(c));
        }
        g = true;
        fh2.b.a(new j45.a());
    }

    public static void k(boolean z) {
        l.getClass();
        kg8.e("EnglishLabelDictionary", "pickDictionary, isUseCloudDictionary is " + z, null);
        HashMap<Integer, List<String>> hashMap = t87.f10248a;
        hashMap.clear();
        if (z) {
            Object a2 = t87.a(t87.c);
            Intrinsics.checkNotNull(a2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Int, kotlin.collections.MutableList<kotlin.String>>");
            hashMap.putAll((Map) a2);
        } else {
            Object a3 = t87.a(t87.b);
            Intrinsics.checkNotNull(a3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Int, kotlin.collections.MutableList<kotlin.String>>");
            hashMap.putAll((Map) a3);
        }
        t87.d = 2;
    }
}
