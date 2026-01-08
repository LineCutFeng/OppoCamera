package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.google.gson.GsonBuilder;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AiFilterManager.kt */
@SourceDebugExtension({"SMAP\nAiFilterManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiFilterManager.kt\ncom/oplus/gallery/pictureeditorpage/app/aifilter/controller/AiFilterManagerKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,958:1\n1855#2,2:959\n1855#2,2:961\n1855#2,2:965\n13309#3,2:963\n1#4:967\n*S KotlinDebug\n*F\n+ 1 AiFilterManager.kt\ncom/oplus/gallery/pictureeditorpage/app/aifilter/controller/AiFilterManagerKt\n*L\n714#1:959,2\n731#1:961,2\n874#1:965,2\n858#1:963,2\n*E\n"})
/* loaded from: classes10.dex */
public final class a30 {

    /* compiled from: AiFilterManager.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[deleteStyleDir] failed! file not exist!";
        }
    }

    /* compiled from: AiFilterManager.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "failed to delete file";
        }
    }

    /* compiled from: AiFilterManager.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Exception $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Exception exc) {
            super(0);
            this.$e = exc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[deleteStyleDir] exception:" + this.$e;
        }
    }

    /* compiled from: AiFilterManager.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[readAiFilterStyle] failed! bitmap or style invalid";
        }
    }

    /* compiled from: AiFilterManager.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Exception $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Exception exc) {
            super(0);
            this.$e = exc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[readAiFilterStyles] failed, e=" + this.$e;
        }
    }

    public static final String a(int i, String str) {
        StringBuilder a2 = wdo.a(str);
        a2.append(tt7.c);
        a2.append(i);
        return a2.toString();
    }

    public static final String b(int i, String str) {
        StringBuilder a2 = wdo.a(str);
        String str2 = tt7.c;
        a2.append(str2);
        a2.append(i);
        a2.append(str2);
        a2.append(TtmlNode.TAG_STYLE);
        return a2.toString();
    }

    public static final String c(List list) {
        try {
            JSONArray jSONArray = new JSONArray();
            synchronized (list) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(new GsonBuilder().disableHtmlEscaping().create().toJson((odb) it.next()));
                }
                Unit unit = Unit.INSTANCE;
            }
            return new JSONObject().put("filter", jSONArray).toString();
        } catch (Exception e2) {
            kg8.s("AiFilterManager", 3, null, new b30(e2), 4);
            return null;
        }
    }

    public static final ArrayList d(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("filter");
            Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                odb odb = (odb) ydb.c(jSONArray.get(i).toString(), odb.class);
                if (odb != null) {
                    arrayList.add(odb);
                }
            }
        } catch (Exception e2) {
            kg8.s("AiFilterManager", 3, null, new c30(e2), 4);
        }
        return arrayList;
    }

    public static final String e(String str) {
        Throwable th;
        FileReader fileReader;
        Exception e2;
        FileReader fileReader2 = null;
        String str2 = null;
        try {
            fileReader = new FileReader(new File(str));
            try {
                try {
                    str2 = TextStreamsKt.readText(fileReader);
                } catch (Exception e3) {
                    e2 = e3;
                    kg8.s("AiFilterManager", 3, null, new k30(e2), 4);
                    yfa.a(fileReader);
                    return str2;
                }
            } catch (Throwable th2) {
                th = th2;
                fileReader2 = fileReader;
                yfa.a(fileReader2);
                throw th;
            }
        } catch (Exception e4) {
            e2 = e4;
            fileReader = null;
        } catch (Throwable th3) {
            th = th3;
            yfa.a(fileReader2);
            throw th;
        }
        yfa.a(fileReader);
        return str2;
    }

    public static final void f(String str, String str2) {
        Exception e2;
        FileWriter fileWriter;
        FileWriter fileWriter2 = null;
        try {
            pv7.r(new tt7(str2).n());
            fileWriter = new FileWriter(new File(str2));
            try {
                fileWriter.write(str);
            } catch (Exception e3) {
                e2 = e3;
                try {
                    kg8.s("AiFilterManager", 3, null, new n30(e2), 4);
                    yfa.a(fileWriter);
                } catch (Throwable th) {
                    th = th;
                    fileWriter2 = fileWriter;
                    fileWriter = fileWriter2;
                    yfa.a(fileWriter);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                yfa.a(fileWriter);
                throw th;
            }
        } catch (Exception e4) {
            e2 = e4;
            fileWriter = null;
        } catch (Throwable th3) {
            th = th3;
            fileWriter = fileWriter2;
            yfa.a(fileWriter);
            throw th;
        }
        yfa.a(fileWriter);
    }

    public static final void g(String str) {
        tt7[] u;
        try {
            tt7 tt7 = new tt7(str);
            if (!tt7.e()) {
                kg8.H("AiFilterManager", 3, a.INSTANCE);
                return;
            }
            if (tt7.p() && (u = tt7.u()) != null) {
                Intrinsics.checkNotNull(u);
                for (tt7 tt72 : u) {
                    String f = tt72.f();
                    Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
                    g(f);
                }
            }
            if (!tt7.d()) {
                kg8.s("AiFilterManager", 3, null, b.INSTANCE, 4);
            }
        } catch (Exception e2) {
            kg8.s("AiFilterManager", 3, null, new c(e2), 4);
        }
    }

    public static final e10 h(int i, String str, String str2, String str3) {
        Bitmap decodeFile;
        cx7.a(str, "name", str2, "imagePath", str3, "stylePath");
        try {
            if (!new tt7(str2).e()) {
                kg8.s("AiFilterManager", 3, null, new f30(str2), 4);
            } else {
                try {
                    decodeFile = BitmapFactory.decodeFile(str2);
                } catch (Exception e2) {
                    kg8.s("AiFilterManager", 3, null, new g30(e2), 4);
                }
                tt7 tt7 = new tt7(str3);
                if (decodeFile == null && tt7.e()) {
                    return new e10(decodeFile, i, str);
                }
                kg8.s("AiFilterManager", 3, null, d.INSTANCE, 4);
                return null;
            }
            decodeFile = null;
            tt7 tt7 = new tt7(str3);
            if (decodeFile == null) {
            }
            kg8.s("AiFilterManager", 3, null, d.INSTANCE, 4);
            return null;
        } catch (Exception e3) {
            kg8.s("AiFilterManager", 3, null, new e(e3), 4);
            return null;
        }
    }

    public static final void i(String str, byte[] bArr) {
        Throwable th;
        RandomAccessFile randomAccessFile;
        Exception e2;
        try {
            randomAccessFile = new RandomAccessFile(new tt7(str).b, "rw");
            try {
                try {
                    FileChannel channel = randomAccessFile.getChannel();
                    channel.write(ByteBuffer.wrap(bArr));
                    channel.force(true);
                    yfa.c(channel, randomAccessFile);
                } catch (Exception e3) {
                    e2 = e3;
                    kg8.s("AiFilterManager", 3, null, new m30(e2), 4);
                    yfa.c(null, randomAccessFile);
                }
            } catch (Throwable th2) {
                th = th2;
                yfa.c(null, randomAccessFile);
                throw th;
            }
        } catch (Exception e4) {
            e2 = e4;
            randomAccessFile = null;
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = null;
            yfa.c(null, randomAccessFile);
            throw th;
        }
    }
}
