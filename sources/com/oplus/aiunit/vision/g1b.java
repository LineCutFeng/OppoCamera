package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.util.file.Params;
import com.oplus.gallery.foundation.util.file.Section;
import java.io.File;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: IniFileParser.kt */
@SourceDebugExtension({"SMAP\nIniFileParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IniFileParser.kt\ncom/oplus/gallery/foundation/util/file/IniFileParser\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,295:1\n215#2,2:296\n766#3:298\n857#3,2:299\n766#3:301\n857#3,2:302\n1864#3,3:304\n*S KotlinDebug\n*F\n+ 1 IniFileParser.kt\ncom/oplus/gallery/foundation/util/file/IniFileParser\n*L\n73#1:296,2\n146#1:298\n146#1:299,2\n150#1:301\n150#1:302,2\n182#1:304,3\n*E\n"})
/* loaded from: classes9.dex */
public final class g1b {

    /* compiled from: IniFileParser.kt */
    @SourceDebugExtension({"SMAP\nIniFileParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IniFileParser.kt\ncom/oplus/gallery/foundation/util/file/IniFileParser$IniFileLoader\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,295:1\n215#2,2:296\n215#2:298\n215#2,2:299\n216#2:301\n*S KotlinDebug\n*F\n+ 1 IniFileParser.kt\ncom/oplus/gallery/foundation/util/file/IniFileParser$IniFileLoader\n*L\n252#1:296,2\n269#1:298\n271#1:299,2\n269#1:301\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Section f4373a = new Section();

        /* compiled from: IniFileParser.kt */
        /* renamed from: com.oplus.aiunit.vision.g1b$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0197a extends Lambda implements Function1<String, Unit> {
            final /* synthetic */ Ref.ObjectRef<String> $currentSectionKey;
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0197a(Ref.ObjectRef<String> objectRef, a aVar) {
                super(1);
                this.$currentSectionKey = objectRef;
                this.this$0 = aVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke(str);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Type inference failed for: r4v7, types: [T, java.lang.String] */
            public final void invoke(String str) {
                Intrinsics.checkNotNullParameter(str, "it");
                String obj = StringsKt.trim((CharSequence) str).toString();
                if (new Regex("\\[.*\\]").matches(obj)) {
                    Params params = new Params();
                    this.$currentSectionKey.element = StringsKt__StringsKt.removeSuffix(StringsKt.removePrefix(obj, (CharSequence) "["), (CharSequence) "]");
                    this.this$0.f4373a.put(this.$currentSectionKey.element, params);
                } else if (new Regex(".*=.*").matches(obj)) {
                    int i = StringsKt__StringsKt.indexOf$default((CharSequence) obj, "=", 0, false, 6, (Object) null);
                    String substring = obj.substring(0, i);
                    Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                    String obj2 = StringsKt.trim((CharSequence) substring).toString();
                    String substring2 = obj.substring(i + 1);
                    Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                    String obj3 = StringsKt.trim((CharSequence) substring2).toString();
                    Params params2 = (Params) this.this$0.f4373a.get((Object) this.$currentSectionKey.element);
                    if (params2 != null) {
                        params2.put(obj2, obj3);
                    }
                } else {
                    Params params3 = (Params) this.this$0.f4373a.get((Object) this.$currentSectionKey.element);
                    if (params3 != null) {
                        params3.put(obj, "");
                    }
                }
            }
        }

        public a(String str) {
            Object obj;
            Intrinsics.checkNotNullParameter(str, "filePath");
            File file = new File(str);
            if (file.exists()) {
                w8k.a("ini file path:", str, "IniFileParser", 3);
                try {
                    Result.Companion companion = Result.Companion;
                    FileReader fileReader = new FileReader(file);
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = "";
                    TextStreamsKt.forEachLine(fileReader, new C0197a(objectRef, this));
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Result.m105isFailureimpl(obj);
            }
        }
    }

    /* compiled from: IniFileParser.kt */
    /* loaded from: classes9.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final String f4374a;
        public final String b;

        public b(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "langCode");
            Intrinsics.checkNotNullParameter(str2, "text");
            this.f4374a = str;
            this.b = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f4374a, bVar.f4374a) && Intrinsics.areEqual(this.b, bVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f4374a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TextTranslateEntry(langCode=");
            sb.append(this.f4374a);
            sb.append(", text=");
            return q15.a(sb, this.b, ')');
        }
    }

    /* compiled from: IniFileParser.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Locale $locale;
        final /* synthetic */ String $textId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Locale locale) {
            super(0);
            this.$textId = str;
            this.$locale = locale;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "queryTextFromDb: textId=" + this.$textId + ", locale=" + this.$locale + ", locale not found, use default";
        }
    }

    public static HashMap a(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "filePath");
        a aVar = new a(str);
        kg8.c("IniFileParser", 3, new h1b(aVar));
        HashMap hashMap = new HashMap();
        Section section = aVar.f4373a;
        for (Map.Entry<String, Params> entry : section.entrySet()) {
            String key = entry.getKey();
            Intrinsics.checkNotNullParameter(key, "selectionKey");
            kg8.c("IniFileParser", 3, new h1b(aVar));
            Params params = (Params) section.get((Object) key);
            StringBuilder sb = new StringBuilder();
            if (params != null) {
                for (Map.Entry<String, String> entry2 : params.entrySet()) {
                    String key2 = entry2.getKey();
                    String value = entry2.getValue();
                    if (value == null || value.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        ydo.a(sb, key2, "=", value, "|");
                    } else {
                        sb.append(key2);
                        sb.append("|");
                    }
                }
            }
            String sb2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
            hashMap.put(key, StringsKt__StringsKt.removeSuffix(sb2, (CharSequence) "|"));
        }
        return hashMap;
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x020a A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x01e5 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String b(java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, kotlin.jvm.functions.Function1 r20) {
        /*
        // Method dump skipped, instructions count: 565
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.g1b.b(java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1):java.lang.String");
    }
}
