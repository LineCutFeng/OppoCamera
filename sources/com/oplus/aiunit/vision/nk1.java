package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.i4a;
import com.oplus.aiunit.vision.nz1;
import com.oplus.aiunit.vision.x2b;
import com.oplus.backup.sdk.component.plugin.AbstractPlugin;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BaseAIBRComponent.kt */
@SourceDebugExtension({"SMAP\nBaseAIBRComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseAIBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/ai/BaseAIBRComponent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,574:1\n1#2:575\n12474#3,2:576\n12474#3,2:578\n13309#3,2:582\n37#4,2:580\n1855#5,2:584\n*S KotlinDebug\n*F\n+ 1 BaseAIBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/ai/BaseAIBRComponent\n*L\n332#1:576,2\n333#1:578,2\n483#1:582,2\n480#1:580,2\n498#1:584,2\n*E\n"})
/* loaded from: classes9.dex */
public abstract class nk1 implements i4a {

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, Boolean> f7624a;
    public volatile boolean b;

    /* compiled from: BaseAIBRComponent.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<List<? extends pk1>, List<? extends pk1>> {
        final /* synthetic */ nk1 $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(nk1 nk1) {
            super(1);
            this.$this_runCatching = nk1;
        }

        public final List<pk1> invoke(List<? extends pk1> list) {
            Intrinsics.checkNotNullParameter(list, "batchFile");
            String n = this.$this_runCatching.n();
            kg8.b(n, 3, "batchFile size = " + list.size());
            this.$this_runCatching.v(list);
            return CollectionsKt.emptyList();
        }
    }

    /* compiled from: BaseAIBRComponent.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "syncToLocalDB error";
        }
    }

    public nk1(Map<String, Boolean> map) {
        Intrinsics.checkNotNullParameter(map, "existFileMap");
        this.f7624a = map;
    }

    public static String f(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "mainKey");
        return " SELECT  DISTINCT " + str + " FROM " + i;
    }

    public static void w(AbstractPlugin abstractPlugin, ArrayList arrayList, String str) {
        JsonArray jsonArray;
        try {
            jsonArray = ydb.f12510a.toJsonTree(arrayList).getAsJsonArray();
        } catch (IllegalStateException e) {
            kg8.o("JsonUtil", "toJsonArray", e);
            jsonArray = null;
        }
        FileDescriptor fileDescriptor = abstractPlugin.getFileDescriptor(str);
        if (jsonArray != null) {
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(fileDescriptor));
                JsonWriter jsonWriter = new JsonWriter(bufferedWriter);
                try {
                    jsonWriter.beginArray();
                    for (JsonElement jsonElement : jsonArray.asList()) {
                        ydb.i(jsonWriter, jsonElement);
                    }
                    jsonWriter.endArray();
                    jsonWriter.close();
                    bufferedWriter.close();
                } catch (Throwable th) {
                    try {
                        jsonWriter.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e2) {
                kg8.m("JsonUtil", 3, e2, new vdb(0));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.i4a
    public String a(Context context, AbstractPlugin abstractPlugin, String str) {
        Object obj;
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "rootPath");
        Intrinsics.checkNotNullParameter(abstractPlugin, "plugin");
        String str2 = str + g();
        ArrayList arrayList = new ArrayList();
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = m();
        aVar.f = l();
        aVar.g = null;
        aVar.h = new e93();
        gfi gfi = new gfi(aVar);
        try {
            Result.Companion companion = Result.Companion;
            Cursor cursor = (Cursor) j35.b.d(gfi);
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                while (cursor3.moveToNext()) {
                    pk1 i = i(cursor3);
                    if (i != null) {
                        arrayList.add(i);
                    }
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.G(3, n(), "getAllBaseAIBRDataList " + g() + " exception = " + r1);
        }
        h(context);
        ra3.b(arrayList, new StringBuilder("backupToFile "), n(), null);
        v8n v8n = v8n.f11143a;
        String n = n();
        Integer valueOf = Integer.valueOf(arrayList.size());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ai_data_count", valueOf);
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        v8n.C(0, n, jSONObject2, true);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        String str3 = null;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            pk1 pk1 = (pk1) arrayList.get(i3);
            if (!Intrinsics.areEqual(pk1.f8536a, str3) && arrayList2.size() >= 10000) {
                w(abstractPlugin, arrayList2, str2 + "json_" + i2);
                i2++;
                arrayList2.clear();
            }
            arrayList2.add(pk1);
            if (i3 == arrayList.size() - 1) {
                w(abstractPlugin, arrayList2, str2 + "json_" + i2);
                i2++;
                arrayList2.clear();
            }
            str3 = pk1.f8536a;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("component_version", 1);
        jSONObject3.put("database_version", 16003003);
        jSONObject3.put("fileCount", i2);
        kg8.b(n(), 3, "backupToFile config: " + jSONObject3);
        if (ehc.o(abstractPlugin.getFileDescriptor(str2 + "config"), jSONObject3.toString())) {
            return "success";
        }
        return "io_exception";
    }

    @Override // com.oplus.aiunit.vision.i4a
    public String b(Context context, AbstractPlugin abstractPlugin, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "rootPath");
        Intrinsics.checkNotNullParameter(abstractPlugin, "plugin");
        if (!q()) {
            kg8.H(n(), 3, new ok1(this));
            return "string_parser_exception";
        }
        StringBuilder a2 = wdo.a(str);
        a2.append(g());
        String sb = a2.toString();
        String g = g();
        h(context);
        String j = ehc.j(abstractPlugin.getFileDescriptor(sb + "config"));
        w8k.a("restore configStr: ", j, n(), 3);
        int i = 0;
        try {
            JSONObject jSONObject = new JSONObject(j);
            Integer j2 = j(jSONObject, "component_version", 0);
            Integer j3 = j(jSONObject, "database_version", 0);
            Integer j4 = j(jSONObject, "fileCount", 0);
            kg8.b(n(), 3, "restore version info " + j2 + ' ' + j3 + " 1 16003003 " + j4);
            if (j4 != null) {
                j4.intValue();
                String str2 = "backupRestore" + g;
                String a3 = eq.a(sb, "config");
                File file = new File(context.getExternalFilesDir(str2), "config");
                e(abstractPlugin.getFileDescriptor(a3), file);
                kg8.b(n(), 3, "restore copyFile " + a3 + ' ' + file);
                int intValue = j4.intValue();
                while (i < intValue) {
                    e(abstractPlugin.getFileDescriptor(sb + "json_" + i), new File(context.getExternalFilesDir(str2), bic.a("json_", i)));
                    i++;
                }
            }
            i = 1;
        } catch (Exception e) {
            kg8.G(3, n(), "restore exception " + e.getMessage());
        }
        if (i != 0) {
            return "success";
        }
        return "string_parser_exception";
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final aj1 c(AbstractPlugin abstractPlugin, String str) {
        return i4a.a.b(str, abstractPlugin);
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final aj1 d() {
        return i4a.a.a();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: java.io.FileInputStream */
    /* JADX WARN: Multi-variable type inference failed */
    public final void e(FileDescriptor fileDescriptor, File file) {
        IOException e;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            FileInputStream fileInputStream = new FileInputStream(fileDescriptor);
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = fileInputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, read);
                    }
                    yfa.a(fileInputStream);
                } catch (IOException e2) {
                    e = e2;
                    fileOutputStream2 = fileOutputStream;
                    fileOutputStream = fileOutputStream2;
                    fileOutputStream2 = fileInputStream;
                    try {
                        kg8.G(3, n(), "copyFile write " + e.getMessage());
                        yfa.a(fileOutputStream2);
                        yfa.a(fileOutputStream);
                    } catch (Throwable th) {
                        th = th;
                        yfa.a(fileOutputStream2);
                        yfa.a(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream2 = fileOutputStream;
                    fileOutputStream = fileOutputStream2;
                    fileOutputStream2 = fileInputStream;
                    yfa.a(fileOutputStream2);
                    yfa.a(fileOutputStream);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e4) {
            e = e4;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
        yfa.a(fileOutputStream);
    }

    public abstract String g();

    public abstract void h(Context context);

    public abstract pk1 i(Cursor cursor);

    public final Integer j(JSONObject jSONObject, String str, Integer num) {
        try {
            return Integer.valueOf(jSONObject.getInt(str));
        } catch (JSONException e) {
            String n = this.n();
            kg8.l(n, 3, "getJsNullableInt " + str + ' ' + e.getMessage(), null);
            return num;
        }
    }

    public abstract String k();

    public abstract String l();

    public abstract int m();

    public abstract String n();

    public void o(String str, HashSet<String> hashSet) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "jsonStr");
        Intrinsics.checkNotNullParameter(hashSet, "existSet");
        LinkedHashMap t = t(str, hashSet);
        kg8.b(n(), 3, "insertToLocalDBByJSONArray " + g() + " array size = " + t.size());
        long currentTimeMillis = System.currentTimeMillis();
        String[] strArr = (String[]) t.keySet().toArray(new String[0]);
        ArrayList arrayList = new ArrayList();
        kg8.b(n(), 3, "existFileMap size = " + this.f7624a.size());
        for (String str2 : strArr) {
            if (this.f7624a.containsKey(str2)) {
                arrayList.add(str2);
            } else if (j5i.a(str2)) {
                arrayList.add(str2);
                this.f7624a.put(str2, Boolean.TRUE);
            }
        }
        if (this.b || arrayList.isEmpty()) {
            kg8.b(n(), 3, "isCanceled = " + this.b + " isEmpty = " + arrayList.isEmpty());
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.addAll((Collection) t.getOrDefault((String) it.next(), new ArrayList()));
        }
        kg8.b(n(), 3, "infoList size = " + arrayList2.size());
        if (arrayList2.size() > 0) {
            try {
                Result.Companion companion = Result.Companion;
                a aVar = new a(this);
                Intrinsics.checkNotNullParameter(arrayList2, "list");
                Intrinsics.checkNotNullParameter(aVar, "onBatch");
                obj = Result.m99constructorimpl(new lz1(arrayList2, 1000, aVar).a());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r12 = Result.m102exceptionOrNullimpl(obj);
            if (r12 != null) {
                kg8.m(n(), 3, r12, b.INSTANCE);
            }
        }
        arrayList.clear();
        kg8.b(n(), 3, "insertToLocalDBByJSONArray " + g() + ' ' + t.size() + ' ' + (System.currentTimeMillis() - currentTimeMillis));
        v8n v8n = v8n.f11143a;
        String n = n();
        Integer valueOf = Integer.valueOf(t.size());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ai_data_count", valueOf);
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        v8n.C(1, n, jSONObject2, true);
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final void onCancel() {
        this.b = true;
    }

    public boolean p() {
        return false;
    }

    public boolean q() {
        return true;
    }

    public boolean r(pk1 pk1, Set<String> set) {
        Intrinsics.checkNotNullParameter(pk1, "baseAIBRData");
        Intrinsics.checkNotNullParameter(set, "existSet");
        String str = pk1.f8536a;
        if (!TextUtils.isEmpty(str) && !CollectionsKt.contains(set, str)) {
            File file = new File(str);
            if (file.exists()) {
                Long b2 = pk1.b();
                long length = file.length();
                if (b2 != null && b2.longValue() == length) {
                    return true;
                }
            }
        }
        return false;
    }

    public abstract void s();

    public abstract LinkedHashMap t(String str, HashSet hashSet);

    public void u(Context context, String str) {
        Object obj;
        BufferedReader bufferedReader;
        IOException e;
        Integer j;
        Gson gson;
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "rootPath");
        String str2 = str + g();
        int m = m();
        String k = k();
        HashSet hashSet = new HashSet();
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = m;
        aVar.f = f(m, k);
        BufferedReader bufferedReader2 = null;
        aVar.g = null;
        aVar.h = new e93();
        gfi gfi = new gfi(aVar);
        try {
            Result.Companion companion = Result.Companion;
            Cursor cursor = (Cursor) j35.b.d(gfi);
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                while (cursor3.moveToNext()) {
                    hashSet.add(cursor3.getString(cursor3.getColumnIndex(k)));
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.G(3, n(), "getAllBRFaceInfoList, Exception = " + r1);
        }
        h(context);
        File file = new File(str2 + "config");
        StringBuffer stringBuffer = new StringBuffer();
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    stringBuffer.append(readLine);
                } catch (IOException e2) {
                    e = e2;
                    try {
                        kg8.G(3, n(), "readFileContent, error: " + e);
                        yfa.a(bufferedReader);
                        String stringBuffer2 = stringBuffer.toString();
                        String n = n();
                        StringBuilder sb = new StringBuilder("restoreDelay ");
                        sb.append(g());
                        sb.append(" existList.size: ");
                        sb.append(hashSet.size());
                        sb.append(", configStr: ");
                        t58.c(sb, stringBuffer2, n, 3);
                        JSONObject jSONObject = new JSONObject(stringBuffer2);
                        j = j(jSONObject, "component_version", 0);
                        Integer j2 = j(jSONObject, "database_version", 0);
                        Integer j3 = j(jSONObject, "fileCount", 0);
                        kg8.b(n(), 3, "restoreDelay " + g() + " version info " + j + ' ' + j2 + " 1 16003003 " + j3);
                        if (j == null) {
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader2 = bufferedReader;
                        bufferedReader = bufferedReader2;
                        yfa.a(bufferedReader);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    yfa.a(bufferedReader);
                    throw th;
                }
            }
        } catch (IOException e3) {
            bufferedReader = null;
            e = e3;
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = bufferedReader2;
            yfa.a(bufferedReader);
            throw th;
        }
        yfa.a(bufferedReader);
        String stringBuffer2 = stringBuffer.toString();
        String n = n();
        StringBuilder sb = new StringBuilder("restoreDelay ");
        sb.append(g());
        sb.append(" existList.size: ");
        sb.append(hashSet.size());
        sb.append(", configStr: ");
        t58.c(sb, stringBuffer2, n, 3);
        try {
            JSONObject jSONObject = new JSONObject(stringBuffer2);
            j = j(jSONObject, "component_version", 0);
            Integer j2 = j(jSONObject, "database_version", 0);
            Integer j3 = j(jSONObject, "fileCount", 0);
            kg8.b(n(), 3, "restoreDelay " + g() + " version info " + j + ' ' + j2 + " 1 16003003 " + j3);
            if (!(j == null || j.intValue() > 1 || j3 == null)) {
                int intValue = j3.intValue();
                for (int i = 0; i < intValue; i++) {
                    if (!this.b) {
                        String str3 = str2 + "json_" + i;
                        mk1 mk1 = new Function(intValue, this, hashSet) { // from class: com.oplus.aiunit.vision.mk1

                            /* renamed from: a  reason: collision with root package name */
                            public final /* synthetic */ nk1 f7209a;
                            public final /* synthetic */ HashSet b;

                            {
                                this.f7209a = r2;
                                this.b = r3;
                            }

                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                Object obj3;
                                String str4 = (String) obj2;
                                nk1 nk1 = this.f7209a;
                                Intrinsics.checkNotNullParameter(nk1, "this$0");
                                HashSet<String> hashSet2 = this.b;
                                Intrinsics.checkNotNullParameter(hashSet2, "$existSet");
                                try {
                                    Result.Companion companion3 = Result.Companion;
                                    Intrinsics.checkNotNull(str4);
                                    nk1.o(str4, hashSet2);
                                    obj3 = Result.m99constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th5) {
                                    Result.Companion companion4 = Result.Companion;
                                    obj3 = Result.m99constructorimpl(ResultKt.createFailure(th5));
                                }
                                Throwable r3 = Result.m102exceptionOrNullimpl(obj3);
                                if (r3 != null) {
                                    String n2 = nk1.n();
                                    kg8.G(3, n2, "restoreDelay insertToLocalDBByJSONArray " + nk1.g() + " exception " + r3);
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        Gson gson2 = ydb.f12510a;
                        File file2 = new File(str3);
                        if (!file2.exists()) {
                            kg8.H("JsonUtil", 3, new wdb(0));
                        } else {
                            try {
                                FileReader fileReader = new FileReader(file2);
                                JsonReader jsonReader = new JsonReader(fileReader);
                                jsonReader.beginArray();
                                ArrayList arrayList = new ArrayList();
                                while (true) {
                                    boolean hasNext = jsonReader.hasNext();
                                    gson = ydb.f12510a;
                                    if (!hasNext) {
                                        break;
                                    }
                                    arrayList.add(ydb.g(jsonReader));
                                    if (arrayList.size() >= 1000) {
                                        mk1.apply(gson.toJson(arrayList));
                                        arrayList.clear();
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    mk1.apply(gson.toJson(arrayList));
                                }
                                jsonReader.endArray();
                                jsonReader.close();
                                fileReader.close();
                            } catch (IOException e4) {
                                kg8.m("JsonUtil", 3, e4, new xdb());
                            }
                        }
                        new File(str3).delete();
                    }
                }
            }
        } catch (Exception e5) {
            kg8.G(3, n(), "restoreDelay " + g() + " exception " + e5.getMessage());
        }
    }

    public oz1[] v(List<? extends pk1> list) {
        Integer num;
        ArrayList a2 = k90.a(list, "list");
        for (pk1 pk1 : list) {
            ContentValues a3 = pk1.a();
            x2b.a aVar = new x2b.a();
            aVar.e.put("no-notify", "1");
            aVar.f6623a = 0;
            aVar.b = m();
            aVar.f = new gxm(a3, 1);
            x2b x2b = new x2b(aVar);
            Intrinsics.checkNotNull(x2b);
            a2.add(x2b);
        }
        nz1.a aVar2 = new nz1.a();
        aVar2.f6623a = 0;
        aVar2.b(a2);
        oz1[] a4 = new nz1(aVar2).a();
        s();
        String n = n();
        StringBuilder sb = new StringBuilder("insertToLocalDB brFolder =  ");
        sb.append(g());
        sb.append(" results = ");
        if (a4 != null) {
            num = Integer.valueOf(a4.length);
        } else {
            num = null;
        }
        sb.append(num);
        kg8.b(n, 3, sb.toString());
        Intrinsics.checkNotNull(a4);
        return a4;
    }
}
