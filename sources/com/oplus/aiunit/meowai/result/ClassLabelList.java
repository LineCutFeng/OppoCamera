package com.oplus.aiunit.meowai.result;

import com.baidu.mapauto.auth.net.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005R2\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0006j\b\u0012\u0004\u0012\u00020\u0003`\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\u0004\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/meowai/result/ClassLabelList;", "", "", "Lcom/oplus/aiunit/meowai/result/ClassLabelInfo;", "getInfoList", "()Ljava/util/List;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", a.b, "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "setInfoList", "(Ljava/util/ArrayList;)V", "infoList", "<init>", "()V", "Companion", "Detector_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes7.dex */
public final class ClassLabelList {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public ArrayList f1719a = new ArrayList();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/meowai/result/ClassLabelList$Companion;", "", "", "jsonString", "Lcom/oplus/aiunit/meowai/result/ClassLabelList;", "fromJson", "(Ljava/lang/String;)Lcom/oplus/aiunit/meowai/result/ClassLabelList;", "Detector_release"}, k = 1, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nClassLabelList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassLabelList.kt\ncom/oplus/aiunit/meowai/result/ClassLabelList$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,38:1\n1#2:39\n*E\n"})
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ClassLabelList fromJson(String str) {
            JSONObject jSONObject;
            JSONArray jSONArray;
            ClassLabelList classLabelList = new ClassLabelList();
            if (str != null) {
                try {
                    jSONObject = new JSONObject(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                jSONObject = null;
            }
            if (jSONObject != null) {
                jSONArray = jSONObject.optJSONArray("infoList");
            } else {
                jSONArray = null;
            }
            if (jSONArray == null) {
                return classLabelList;
            }
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                ClassLabelInfo fromJson = ClassLabelInfo.Companion.fromJson(jSONArray.getString(i));
                if (fromJson != null) {
                    classLabelList.getInfoList().add(fromJson);
                }
            }
            return classLabelList;
        }
    }

    public final ArrayList<ClassLabelInfo> getInfoList() {
        return this.f1719a;
    }

    public final void setInfoList(ArrayList<ClassLabelInfo> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.f1719a = arrayList;
    }

    /* renamed from: getInfoList  reason: collision with other method in class */
    public final List<ClassLabelInfo> m45getInfoList() {
        return this.f1719a;
    }
}
