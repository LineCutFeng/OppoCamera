package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

@SourceDebugExtension({"SMAP\nWordEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WordEngine.kt\ncom/ai/slp/engine/WordEngine\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,138:1\n1855#2,2:139\n*S KotlinDebug\n*F\n+ 1 WordEngine.kt\ncom/ai/slp/engine/WordEngine\n*L\n36#1:139,2\n*E\n"})
/* loaded from: classes.dex */
public final class j5o {

    /* renamed from: a  reason: collision with root package name */
    public final a f5763a = new a();

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final b f5764a = new b();

        public final void a(String str) {
            Intrinsics.checkNotNullParameter(str, "word");
            int length = str.length();
            b bVar = this.f5764a;
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                b bVar2 = (b) bVar.f5765a.get(Character.valueOf(charAt));
                if (bVar2 == null) {
                    bVar2 = new b();
                    bVar.f5765a.put(Character.valueOf(charAt), bVar2);
                }
                bVar = bVar2;
            }
            bVar.b = true;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final HashMap f5765a = new HashMap();
        public boolean b;
    }

    public final String a(String str) {
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(str, "text");
        a aVar = this.f5763a;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        ArrayList arrayList = new ArrayList();
        b bVar = aVar.f5764a;
        if (!bVar.f5765a.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            b bVar2 = bVar;
            int i2 = 0;
            while (true) {
                if (i >= str.length()) {
                    break;
                }
                char charAt = str.charAt(i);
                if (bVar2 == bVar) {
                    i2 = i;
                }
                if (bVar2.f5765a.containsKey(Character.valueOf(charAt))) {
                    sb.append(charAt);
                    Object obj = bVar2.f5765a.get(Character.valueOf(charAt));
                    Intrinsics.checkNotNull(obj);
                    bVar2 = (b) obj;
                    if (bVar2.b) {
                        String sb2 = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
                        arrayList.add(sb2);
                        break;
                    }
                } else {
                    if (bVar2 != bVar) {
                        i = i2;
                    }
                    sb = new StringBuilder();
                    bVar2 = bVar;
                }
                i++;
            }
        }
        return (String) CollectionsKt.firstOrNull((List<? extends Object>) arrayList);
    }

    public final int b() {
        return this.f5763a.f5764a.f5765a.size();
    }

    public final boolean c(String str) {
        Intrinsics.checkNotNullParameter(str, "data");
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            for (String str2 : StringsKt__StringsKt.split$default(str, new String[]{"\n"}, false, 0, 6, (Object) null)) {
                this.f5763a.a(StringsKt__StringsJVMKt.replace$default(str2, "\r", "", false, 4, (Object) null));
            }
            return true;
        } catch (Throwable th) {
            mzb.b("WordEngine", th.getMessage());
            return false;
        }
    }

    public final boolean d(String str) {
        Intrinsics.checkNotNullParameter(str, "text");
        a aVar = this.f5763a;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(str, "word");
        int length = str.length();
        b bVar = aVar.f5764a;
        for (int i = 0; i < length; i++) {
            bVar = (b) bVar.f5765a.get(Character.valueOf(str.charAt(i)));
            if (bVar == null) {
                return false;
            }
        }
        return bVar.b;
    }
}
