package com.oplus.aiunit.vision;

import android.util.Pair;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import com.oplus.tblplayer.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.Typography;

/* compiled from: UrlBuilder.kt */
/* loaded from: classes6.dex */
public final class e8n {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList<Pair<String, String>> f3585a = new ArrayList<>();
    public final String b;

    /* compiled from: UrlBuilder.kt */
    /* loaded from: classes6.dex */
    public static final class a<T> implements Comparator<Pair<String, String>> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f3586a = new a();

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(Pair<String, String> pair, Pair<String, String> pair2) {
            Pair<String, String> pair3 = pair;
            Pair<String, String> pair4 = pair2;
            Intrinsics.checkNotNull(pair3);
            Intrinsics.checkNotNull(pair4);
            String str = (String) pair4.first;
            Intrinsics.checkNotNullExpressionValue(str, "right");
            return ((String) pair3.first).compareTo(str);
        }
    }

    public e8n(String str) {
        Intrinsics.checkNotNullParameter(str, "mUrl");
        this.b = str;
    }

    public final String a() {
        ArrayList<Pair<String, String>> arrayList = this.f3585a;
        boolean isEmpty = arrayList.isEmpty();
        String str = this.b;
        if (isEmpty) {
            return str;
        }
        Collections.sort(arrayList, a.f3586a);
        StringBuilder sb = new StringBuilder();
        try {
            Iterator<Pair<String, String>> it = arrayList.iterator();
            while (it.hasNext()) {
                Pair<String, String> next = it.next();
                if (sb.length() > 0) {
                    sb.append(BuildHeader.CONNECT_CHAR);
                }
                Object obj = next.second;
                if (obj == null || ((String) obj).length() <= 0) {
                    sb.append((String) next.first);
                    sb.append("=");
                } else {
                    sb.append((String) next.first);
                    sb.append("=");
                    sb.append(URLEncoder.encode((String) next.second, "UTF-8"));
                }
            }
            String sb2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(sb2, "builder.toString()");
            if (!(StringsKt__StringsKt.contains$default(str, Constants.STRING_VALUE_UNSET, false, 2, (Object) null))) {
                return mu4.b(str, '?', sb2);
            }
            if (StringsKt__StringsJVMKt.endsWith$default(str, BuildHeader.CONNECT_CHAR, false, 2, null)) {
                return eq.a(str, sb2);
            }
            return mu4.b(str, Typography.amp, sb2);
        } catch (UnsupportedEncodingException e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }
}
